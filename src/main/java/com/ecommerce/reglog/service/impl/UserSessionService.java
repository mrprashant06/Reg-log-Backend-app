package com.ecommerce.reglog.service.impl;

import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.entity.UserSession;
import com.ecommerce.reglog.exception.BadRequestException;
import com.ecommerce.reglog.exception.ResourceNotFoundException;
import com.ecommerce.reglog.repository.UserRepository;
import com.ecommerce.reglog.repository.UserSessionRepository;
import com.ecommerce.reglog.security.JwtTokenProvider;
import com.ecommerce.reglog.security.UserPrincipal;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class UserSessionService {

    private final UserSessionRepository sessionRepository;
    private final UserRepository userRepository;
    private final JwtTokenProvider tokenProvider;
    private final CustomerNotificationService customerNotificationService;

    public UserSessionService(UserSessionRepository sessionRepository,
                              UserRepository userRepository,
                              JwtTokenProvider tokenProvider,
                              CustomerNotificationService customerNotificationService) {
        this.sessionRepository = sessionRepository;
        this.userRepository = userRepository;
        this.tokenProvider = tokenProvider;
        this.customerNotificationService = customerNotificationService;
    }

    @Transactional
    public String createSession(User user, HttpServletRequest request) {
        String sid = UUID.randomUUID().toString();
        UserSession session = new UserSession();
        session.setUser(user);
        session.setSessionId(sid);
        session.setTokenVersionSnapshot(user.getTokenVersion() != null ? user.getTokenVersion() : 0);
        session.setDeviceInfo(resolveDeviceLabel(request));
        session.setIpAddress(resolveClientIp(request));
        session.setActive(true);
        session.setCreatedAt(Instant.now());
        session.setLastActiveAt(Instant.now());
        sessionRepository.save(session);
        return sid;
    }

    @Transactional
    public void deactivateSessionBySid(String sid) {
        if (!StringUtils.hasText(sid)) return;
        sessionRepository.findBySessionId(sid).ifPresent(session -> {
            session.setActive(false);
            session.setRevokedAt(Instant.now());
            sessionRepository.save(session);
        });
    }

    @Transactional
    public List<Map<String, Object>> getActiveAndRecentSessions(Long userId, String currentSid, HttpServletRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        if (StringUtils.hasText(currentSid)) {
            sessionRepository.findBySessionId(currentSid).ifPresent(existing -> {
                existing.setLastActiveAt(Instant.now());
                sessionRepository.save(existing);
            });
        }

        List<UserSession> rows = sessionRepository.findByUserIdOrderByLastActiveAtDesc(userId);
        return rows.stream()
                .limit(12)
                .map(s -> {
                    Map<String, Object> m = new LinkedHashMap<>();
                    m.put("id", s.getId());
                    m.put("sessionId", s.getSessionId());
                    m.put("deviceInfo", s.getDeviceInfo() != null ? s.getDeviceInfo() : "Web Browser Session");
                    m.put("ipAddress", maskIp(s.getIpAddress()));
                    m.put("active", s.getActive());
                    m.put("isCurrent", StringUtils.hasText(currentSid) && currentSid.equals(s.getSessionId()));
                    m.put("createdAt", s.getCreatedAt());
                    m.put("lastActiveAt", s.getLastActiveAt());
                    m.put("revokedAt", s.getRevokedAt());
                    return m;
                })
                .toList();
    }

    @Transactional
    public void revokeSession(Long userId, Long sessionRowId, String currentSid) {
        UserSession session = sessionRepository.findByIdAndUserId(sessionRowId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Session", "id", sessionRowId));

        if (StringUtils.hasText(currentSid) && currentSid.equals(session.getSessionId())) {
            throw new BadRequestException("Use Sign Out to end your current session.");
        }

        session.setActive(false);
        session.setRevokedAt(Instant.now());
        sessionRepository.save(session);
    }

    @Transactional
    public Map<String, Object> logoutOtherSessions(Long userId, String currentSid, HttpServletRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        int nextVersion = (user.getTokenVersion() != null ? user.getTokenVersion() : 0) + 1;
        user.setTokenVersion(nextVersion);
        User savedUser = userRepository.save(user);

        String keptSid = StringUtils.hasText(currentSid) ? currentSid : createSession(savedUser, request);
        int closedCount = sessionRepository.deactivateOtherSessions(userId, keptSid, Instant.now());

        if (StringUtils.hasText(keptSid)) {
            sessionRepository.findBySessionId(keptSid).ifPresent(cur -> {
                cur.setActive(true);
                cur.setTokenVersionSnapshot(nextVersion);
                cur.setLastActiveAt(Instant.now());
                sessionRepository.save(cur);
            });
        }

        UserPrincipal principal = UserPrincipal.create(savedUser);
        String freshToken = tokenProvider.generateTokenFromUserPrincipal(principal, keptSid);

        customerNotificationService.recordNotification(
                savedUser,
                CustomerNotificationService.CAT_ACCOUNT_SECURITY,
                "Other Sessions Signed Out",
                "All other active devices and browser sessions were signed out from your account.",
                "IN_APP",
                "SEC_LOGOUT_OTHERS_" + nextVersion + "_" + userId,
                null,
                "/account/security"
        );

        Map<String, Object> res = new LinkedHashMap<>();
        res.put("revokedSessions", closedCount);
        res.put("token", freshToken);
        res.put("accessToken", freshToken);
        res.put("message", "Signed out from all other sessions cleanly.");
        return res;
    }

    private String resolveDeviceLabel(HttpServletRequest request) {
        if (request == null) return "Web Browser";
        String ua = request.getHeader("User-Agent");
        if (!StringUtils.hasText(ua)) return "Web Browser";
        String os = ua.contains("Windows") ? "Windows"
                : ua.contains("iPhone") ? "iPhone (iOS)"
                : ua.contains("Android") ? "Android"
                : ua.contains("Mac OS") ? "macOS"
                : ua.contains("Linux") ? "Linux"
                : "Device";
        String browser = ua.contains("Edg") ? "Edge"
                : ua.contains("Chrome") ? "Chrome"
                : ua.contains("Safari") && !ua.contains("Chrome") ? "Safari"
                : ua.contains("Firefox") ? "Firefox"
                : "Browser";
        return browser + " on " + os;
    }

    private String resolveClientIp(HttpServletRequest request) {
        if (request == null) return "127.0.0.1";
        String forwarded = request.getHeader("X-Forwarded-For");
        if (StringUtils.hasText(forwarded)) {
            return forwarded.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }

    private String maskIp(String ip) {
        if (!StringUtils.hasText(ip)) return "Local";
        if ("0:0:0:0:0:0:0:1".equals(ip) || "::1".equals(ip) || "127.0.0.1".equals(ip)) {
            return "127.0.0.1 (Local)";
        }
        String[] parts = ip.split("\\.");
        if (parts.length == 4) {
            return parts[0] + "." + parts[1] + ".***." + parts[3];
        }
        return ip;
    }
}
