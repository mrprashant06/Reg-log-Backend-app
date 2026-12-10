package com.ecommerce.reglog;

import com.ecommerce.reglog.dto.request.AddressRequest;
import com.ecommerce.reglog.dto.response.AddressResponse;
import com.ecommerce.reglog.entity.Address;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.enums.AddressType;
import com.ecommerce.reglog.exception.BadRequestException;
import com.ecommerce.reglog.exception.GeocodingUnavailableException;
import com.ecommerce.reglog.exception.ResourceNotFoundException;
import com.ecommerce.reglog.repository.AddressRepository;
import com.ecommerce.reglog.repository.UserRepository;
import com.ecommerce.reglog.service.impl.AddressServiceImpl;
import com.ecommerce.reglog.service.impl.GeocodingService;
import com.ecommerce.reglog.service.impl.PincodeLookupService;
import com.ecommerce.reglog.util.ValidationUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AddressValidationTest {

    private HttpServer mockIndiaPostServer;
    private int serverPort;
    private AtomicInteger apiStatusCode;
    private AtomicReference<String> apiBody;

    @BeforeEach
    void setUp() throws Exception {
        apiStatusCode = new AtomicInteger(200);
        apiBody = new AtomicReference<>("""
                [{"Message":"Number of pincode(s) found :1","Status":"Success","PostOffice":[{"Name":"Indiranagar","Block":"Bengaluru","District":"Bengaluru Urban","Division":"Bangalore East","State":"Karnataka"}]}]
                """);

        mockIndiaPostServer = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        mockIndiaPostServer.createContext("/", exchange -> {
            byte[] bytes = apiBody.get().getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(apiStatusCode.get(), bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        });
        mockIndiaPostServer.start();
        serverPort = mockIndiaPostServer.getAddress().getPort();
    }

    @AfterEach
    void tearDown() {
        if (mockIndiaPostServer != null) {
            mockIndiaPostServer.stop(0);
        }
    }

    @Test
    @DisplayName("Indian mobile normalization enforces strictly 10 digits with +91 country code and 6-digit pincode")
    void validationUtilsNormalizesMobileAndPincodeStrictly() {
        assertEquals("+919876543210", ValidationUtils.normalizeIndianMobile("9876543210"));
        assertEquals("+919876543210", ValidationUtils.normalizeIndianMobile("+91 98765-43210"));
        assertEquals("+919876543210", ValidationUtils.normalizeIndianMobile("09876543210"));

        assertNull(ValidationUtils.normalizeIndianMobile("987654321"));
        assertNull(ValidationUtils.normalizeIndianMobile("98765432101"));
        assertNull(ValidationUtils.normalizeIndianMobile("abc1234567"));

        assertTrue(ValidationUtils.isValidIndianPincode("560038"));
        assertTrue(ValidationUtils.isValidIndianPincode("110001"));
        assertFalse(ValidationUtils.isValidIndianPincode("86532"));
        assertFalse(ValidationUtils.isValidIndianPincode("5600381"));
        assertFalse(ValidationUtils.isValidIndianPincode("060038"));
        assertFalse(ValidationUtils.isValidIndianPincode("gfhj"));
    }

    @Test
    @DisplayName("AddressServiceImpl stores normalized +91 mobile and rejects invalid mobile or pincode")
    void addressServiceEnforcesMobileAndPincodeOnSaveAndUpdate() {
        AddressRepository addressRepo = mock(AddressRepository.class);
        UserRepository userRepo = mock(UserRepository.class);

        User user = new User();
        user.setId(7L);
        user.setFullName("Prashant Choudhary");
        user.setPhone("9876543210");

        when(userRepo.findById(7L)).thenReturn(Optional.of(user));
        when(addressRepo.findByUserId(7L)).thenReturn(Collections.emptyList());
        when(addressRepo.save(any(Address.class))).thenAnswer(inv -> {
            Address a = inv.getArgument(0);
            a.setId(99L);
            return a;
        });

        AddressServiceImpl service = new AddressServiceImpl(addressRepo, userRepo);

        AddressRequest validReq = new AddressRequest();
        validReq.setFullName("Prashant Choudhary");
        validReq.setMobileNumber("7485065606");
        validReq.setStreetAddress("Indiranagar 100ft Rd");
        validReq.setApartmentSuite("Flat 402");
        validReq.setCity("Bengaluru");
        validReq.setState("Karnataka");
        validReq.setPostalCode("560038");

        AddressResponse saved = service.addAddress(7L, validReq);
        assertEquals("+917485065606", saved.getMobileNumber());
        assertEquals("560038", saved.getPostalCode());

        AddressRequest badMobile = new AddressRequest();
        badMobile.setStreetAddress("MG Road");
        badMobile.setCity("Bengaluru");
        badMobile.setState("Karnataka");
        badMobile.setPostalCode("560038");
        badMobile.setMobileNumber("12345");
        assertThrows(BadRequestException.class, () -> service.addAddress(7L, badMobile));

        AddressRequest badPin = new AddressRequest();
        badPin.setStreetAddress("MG Road");
        badPin.setCity("Bengaluru");
        badPin.setState("Karnataka");
        badPin.setMobileNumber("9876543210");
        badPin.setPostalCode("56003");
        assertThrows(BadRequestException.class, () -> service.addAddress(7L, badPin));
    }

    @Test
    @DisplayName("PincodeLookupService resolves City and State from India Post JSON and handles invalid/offline codes cleanly")
    void pincodeLookupServiceResolvesAndFallsBackCleanly() {
        PincodeLookupService service = new PincodeLookupService(new ObjectMapper());
        ReflectionTestUtils.setField(service, "apiBaseUrl", "http://127.0.0.1:" + serverPort + "/pincode/");

        Map<String, Object> result = service.lookupPincode("560038");
        assertEquals("560038", result.get("pincode"));
        assertEquals("Bengaluru", result.get("city"));
        assertEquals("Karnataka", result.get("state"));
        assertEquals("INDIAPOST", result.get("source"));

        // Invalid length rejected before remote call
        assertThrows(BadRequestException.class, () -> service.lookupPincode("5600"));

        // Unknown pincode response throws 404
        apiBody.set("[{\"Message\":\"No records found\",\"Status\":\"Error\",\"PostOffice\":null}]");
        assertThrows(ResourceNotFoundException.class, () -> service.lookupPincode("999999"));

        // Network failure falls back cleanly for major regional prefixes
        ReflectionTestUtils.setField(service, "apiBaseUrl", "http://127.0.0.1:1/unreachable/");
        Map<String, Object> offlineFallback = service.lookupPincode("110001");
        assertEquals("New Delhi", offlineFallback.get("city"));
        assertEquals("Delhi", offlineFallback.get("state"));
        assertEquals("OFFLINE_CACHE", offlineFallback.get("source"));
    }

    @Test
    @DisplayName("WORK address type, buildingName, and map coordinates persist cleanly and reject invalid coordinates")
    void workAddressTypeAndCoordinatesValidateAndPersist() throws Exception {
        AddressRepository addressRepo = mock(AddressRepository.class);
        UserRepository userRepo = mock(UserRepository.class);

        User user = new User();
        user.setId(11L);
        user.setFullName("Aarav Mehta");
        user.setPhone("9876543210");

        when(userRepo.findById(11L)).thenReturn(Optional.of(user));
        when(addressRepo.findByUserId(11L)).thenReturn(Collections.emptyList());
        when(addressRepo.save(any(Address.class))).thenAnswer(inv -> {
            Address a = inv.getArgument(0);
            a.setId(105L);
            return a;
        });

        AddressServiceImpl service = new AddressServiceImpl(addressRepo, userRepo);
        ObjectMapper mapper = new ObjectMapper();
        AddressRequest req = mapper.readValue("""
                {
                  "fullName": "Aarav Mehta",
                  "mobileNumber": "9876543210",
                  "addressType": "WORK",
                  "apartmentSuite": "Suite 5B",
                  "buildingName": "Prestige Cyber Towers",
                  "streetAddress": "100 Feet Road, Indiranagar",
                  "city": "Bengaluru",
                  "state": "Karnataka",
                  "postalCode": "560038",
                  "country": "India",
                  "latitude": 12.9716,
                  "longitude": 77.5946
                }
                """, AddressRequest.class);

        AddressResponse saved = service.addAddress(11L, req);
        assertEquals(AddressType.WORK, saved.getAddressType());
        assertEquals("Prestige Cyber Towers", saved.getBuildingName());
        assertEquals(12.9716, saved.getLatitude());
        assertEquals(77.5946, saved.getLongitude());

        AddressRequest badLat = new AddressRequest();
        badLat.setStreetAddress("100 Feet Road");
        badLat.setCity("Bengaluru");
        badLat.setState("Karnataka");
        badLat.setPostalCode("560038");
        badLat.setMobileNumber("9876543210");
        badLat.setLatitude(120.0);
        badLat.setLongitude(77.5);
        assertThrows(BadRequestException.class, () -> service.addAddress(11L, badLat));
    }

    @Test
    @DisplayName("GeocodingService parses OSM Nominatim without fabricating missing fields and fails gracefully when offline")
    void geocodingServiceParsesWithoutFabrication() {
        apiBody.set("""
                {
                  "lat": "12.978369",
                  "lon": "77.640836",
                  "display_name": "100 Feet Road, Indiranagar, Bengaluru, Karnataka, 560038, India",
                  "address": {
                    "road": "100 Feet Road",
                    "suburb": "Indiranagar",
                    "city": "Bengaluru",
                    "state": "Karnataka",
                    "postcode": "560038",
                    "country": "India"
                  }
                }
                """);
        GeocodingService geo = new GeocodingService(new ObjectMapper());
        ReflectionTestUtils.setField(geo, "baseUrl", "http://127.0.0.1:" + serverPort);

        Map<String, Object> rev = geo.reverseGeocode(12.978369, 77.640836);
        assertEquals("100 Feet Road, Indiranagar", rev.get("streetAddress"));
        assertEquals("Bengaluru", rev.get("city"));
        assertEquals("Karnataka", rev.get("state"));
        assertEquals("560038", rev.get("postalCode"));
        assertEquals("", rev.get("houseNumber"));
        assertEquals("", rev.get("buildingName"));

        assertThrows(BadRequestException.class, () -> geo.reverseGeocode(95.0, 77.0));

        ReflectionTestUtils.setField(geo, "baseUrl", "http://127.0.0.1:1");
        assertThrows(GeocodingUnavailableException.class, () -> geo.reverseGeocode(12.97, 77.59));
    }
}
