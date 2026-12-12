package com.ecommerce.reglog.service.impl;

import com.ecommerce.reglog.dto.request.OrderCancelRequest;
import com.ecommerce.reglog.dto.request.OrderFilterRequest;
import com.ecommerce.reglog.dto.request.OrderReturnRequest;
import com.ecommerce.reglog.dto.response.OrderResponse;
import com.ecommerce.reglog.entity.OrderItem;
import com.ecommerce.reglog.entity.Product;
import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.enums.PaymentMethod;
import com.ecommerce.reglog.enums.PaymentStatus;
import com.ecommerce.reglog.exception.BadRequestException;
import com.ecommerce.reglog.exception.ResourceNotFoundException;
import com.ecommerce.reglog.repository.OrderRepository;
import com.ecommerce.reglog.repository.ProductRepository;
import com.ecommerce.reglog.repository.spec.OrderSpecification;
import com.ecommerce.reglog.service.OrderNotificationService;
import com.ecommerce.reglog.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderNotificationService orderNotificationService;

    public OrderServiceImpl(
            OrderRepository orderRepository,
            ProductRepository productRepository,
            OrderNotificationService orderNotificationService) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.orderNotificationService = orderNotificationService;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<OrderResponse> getUserOrders(Long userId, OrderFilterRequest request) {
        Sort sort = resolveSort(request.getSortBy());
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), sort);

        Specification<PurchaseOrder> spec = OrderSpecification.build(userId, request);
        return orderRepository.findAll(spec, pageable).map(OrderResponse::fromEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getOrderById(Long userId, Long orderId) {
        PurchaseOrder order = orderRepository.findByIdAndUserId(orderId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
        return OrderResponse.fromEntity(order);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getOrderByOrderNumber(Long userId, String orderNumber) {
        PurchaseOrder order = orderRepository.findByOrderNumberAndUserId(orderNumber, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "orderNumber", orderNumber));
        return OrderResponse.fromEntity(order);
    }

    @Override
    @Transactional
    public OrderResponse cancelOrder(Long userId, Long orderId, OrderCancelRequest request) {
        PurchaseOrder order = orderRepository.findByIdAndUserId(orderId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));

        if (order.getOrderStatus() == OrderStatus.CANCELLED) {
            throw new BadRequestException("Order is already cancelled");
        }

        if (order.getOrderStatus() == OrderStatus.SHIPPED ||
            order.getOrderStatus() == OrderStatus.OUT_FOR_DELIVERY ||
            order.getOrderStatus() == OrderStatus.DELIVERED) {
            throw new BadRequestException("Orders that have shipped or delivered cannot be cancelled. You can request a return after delivery.");
        }

        String cancelReason = (request != null && request.getReason() != null && !request.getReason().trim().isEmpty())
                ? request.getReason().trim()
                : "Customer requested cancellation";

        PurchaseOrder updated = performCancellation(order, cancelReason);
        return OrderResponse.fromEntity(updated);
    }

    @Override
    @Transactional
    public void adminCancelOrder(Long orderId, String reason) {
        PurchaseOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
        if (order.getOrderStatus() == OrderStatus.CANCELLED) {
            return;
        }
        String resolvedReason = (reason != null && !reason.trim().isEmpty())
                ? reason.trim()
                : "Cancelled by administrator";
        performCancellation(order, resolvedReason);
    }

    private PurchaseOrder performCancellation(PurchaseOrder order, String cancelReason) {
        Instant now = Instant.now();
        order.setOrderStatus(OrderStatus.CANCELLED);
        order.setCancellationReason(cancelReason);
        order.setCancelledAt(now);
        order.setUpdatedAt(now);

        if (order.getPaymentMethod() == PaymentMethod.COD) {
            order.setRefundStatus("NOT_APPLICABLE");
            order.setRefundAmount(null);
        } else if (order.getPaymentStatus() == PaymentStatus.REFUNDED) {
            order.setRefundStatus("COMPLETED");
            order.setRefundAmount(order.getTotalAmount());
        } else if (order.getPaymentStatus() == PaymentStatus.PAID || order.getPaymentStatus() == PaymentStatus.SUCCESS) {
            order.setRefundStatus("INITIATED");
            order.setRefundAmount(order.getTotalAmount());
        } else {
            order.setRefundStatus("NONE");
            order.setRefundAmount(BigDecimal.ZERO);
        }

        // Restore product stock
        if (order.getItems() != null) {
            for (OrderItem item : order.getItems()) {
                if (item.getProduct() != null) {
                    Product p = item.getProduct();
                    p.setAvailableStock(p.getAvailableStock() + item.getQuantity());
                    productRepository.save(p);
                }
            }
        }

        PurchaseOrder updated = orderRepository.save(order);
        orderNotificationService.triggerOrderCancellation(updated);
        return updated;
    }

    @Override
    @Transactional
    public OrderResponse requestReturn(Long userId, Long orderId, OrderReturnRequest request) {
        PurchaseOrder order = orderRepository.findByIdAndUserId(orderId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));

        if (order.getOrderStatus() != OrderStatus.DELIVERED) {
            throw new BadRequestException("Only delivered orders can be requested for return");
        }

        String retReason = (request != null && request.getReason() != null && !request.getReason().trim().isEmpty())
                ? request.getReason().trim()
                : "Customer requested return";

        order.setOrderStatus(OrderStatus.RETURNED);
        order.setReturnReason(retReason);
        order.setUpdatedAt(Instant.now());

        PurchaseOrder updated = orderRepository.save(order);
        return OrderResponse.fromEntity(updated);
    }

    @Override
    @Transactional
    public void deleteOrder(Long userId, Long orderId) {
        PurchaseOrder order;
        if (userId != null) {
            order = orderRepository.findByIdAndUserId(orderId, userId)
                    .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
        } else {
            order = orderRepository.findById(orderId)
                    .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
        }

        // Restore product stock if not already cancelled or returned
        if (order.getOrderStatus() != OrderStatus.CANCELLED && order.getOrderStatus() != OrderStatus.RETURNED) {
            if (order.getItems() != null) {
                for (OrderItem item : order.getItems()) {
                    if (item.getProduct() != null) {
                        Product p = item.getProduct();
                        p.setAvailableStock(p.getAvailableStock() + item.getQuantity());
                        productRepository.save(p);
                    }
                }
            }
        }

        orderRepository.delete(order);
    }

    @Override
    @Transactional
    public OrderResponse deleteOrderItem(Long userId, Long orderId, Long itemId) {
        PurchaseOrder order;
        if (userId != null) {
            order = orderRepository.findByIdAndUserId(orderId, userId)
                    .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
        } else {
            order = orderRepository.findById(orderId)
                    .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
        }

        if (order.getOrderStatus() == OrderStatus.SHIPPED ||
            order.getOrderStatus() == OrderStatus.OUT_FOR_DELIVERY ||
            order.getOrderStatus() == OrderStatus.DELIVERED) {
            throw new BadRequestException("Cannot remove items from an order that is already shipped or delivered.");
        }

        OrderItem targetItem = null;
        if (order.getItems() != null) {
            for (OrderItem item : order.getItems()) {
                if (item.getId() != null && item.getId().equals(itemId)) {
                    targetItem = item;
                    break;
                }
            }
        }

        if (targetItem == null) {
            throw new ResourceNotFoundException("OrderItem", "id", itemId);
        }

        // Restore product stock
        if (targetItem.getProduct() != null) {
            Product p = targetItem.getProduct();
            p.setAvailableStock(p.getAvailableStock() + targetItem.getQuantity());
            productRepository.save(p);
        }

        // Remove item from order list
        order.getItems().remove(targetItem);

        // If no items left, mark order as cancelled
        if (order.getItems().isEmpty()) {
            order.setOrderStatus(OrderStatus.CANCELLED);
            order.setCancellationReason("All items removed from order");
            order.setSubtotal(BigDecimal.ZERO);
            order.setTotalAmount(BigDecimal.ZERO);
        } else {
            // Recalculate totals
            BigDecimal newSubtotal = BigDecimal.ZERO;
            for (OrderItem remaining : order.getItems()) {
                newSubtotal = newSubtotal.add(remaining.getTotalPrice() != null ? remaining.getTotalPrice() : BigDecimal.ZERO);
            }
            order.setSubtotal(newSubtotal);
            BigDecimal discount = order.getDiscountAmount() != null ? order.getDiscountAmount() : BigDecimal.ZERO;
            BigDecimal delivery = order.getDeliveryCharge() != null ? order.getDeliveryCharge() : BigDecimal.ZERO;
            BigDecimal newTotal = newSubtotal.subtract(discount).add(delivery);
            order.setTotalAmount(newTotal.compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : newTotal);
        }

        order.setUpdatedAt(Instant.now());
        PurchaseOrder updated = orderRepository.save(order);
        return OrderResponse.fromEntity(updated);
    }

    @Override
    @Transactional
    public OrderResponse requestExchange(Long userId, Long orderId, OrderReturnRequest request) {
        PurchaseOrder order = orderRepository.findByIdAndUserId(orderId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));

        if (order.getOrderStatus() != OrderStatus.DELIVERED) {
            throw new BadRequestException("Only delivered orders can be requested for size/style exchange");
        }
        if (Boolean.TRUE.equals(order.getExchangeRequested())) {
            throw new BadRequestException("An exchange request has already been logged for this order");
        }

        String exReason = (request != null && request.getReason() != null && !request.getReason().trim().isEmpty())
                ? request.getReason().trim()
                : "Customer requested size/colour exchange";

        order.setExchangeRequested(true);
        order.setExchangeReason(exReason);
        order.setExchangeRequestedAt(Instant.now());
        order.setUpdatedAt(Instant.now());

        PurchaseOrder updated = orderRepository.save(order);
        return OrderResponse.fromEntity(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public String generateInvoiceHtml(Long userId, Long orderId) {
        PurchaseOrder order = orderRepository.findByIdAndUserId(orderId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));

        StringBuilder rows = new StringBuilder();
        if (order.getItems() != null) {
            for (OrderItem item : order.getItems()) {
                rows.append("<tr>")
                    .append("<td>").append(escapeHtml(item.getProductName())).append("<br/><small>")
                    .append(escapeHtml(item.getProductBrand())).append(" · Size: ")
                    .append(escapeHtml(item.getSelectedSize())).append(" · Colour: ")
                    .append(escapeHtml(item.getSelectedColor())).append("</small></td>")
                    .append("<td style=\"text-align:center\">").append(item.getQuantity()).append("</td>")
                    .append("<td style=\"text-align:right\">₹").append(item.getUnitPrice()).append("</td>")
                    .append("<td style=\"text-align:right\">₹").append(item.getTotalPrice()).append("</td>")
                    .append("</tr>");
            }
        }

        String dateStr = order.getCreatedAt() != null
                ? java.time.format.DateTimeFormatter.ofPattern("dd MMM yyyy")
                    .withZone(java.time.ZoneId.of("Asia/Kolkata"))
                    .format(order.getCreatedAt())
                : "—";

        StringBuilder addressLine = new StringBuilder();
        if (order.getShippingApartmentSuite() != null && !order.getShippingApartmentSuite().isBlank()) {
            addressLine.append(escapeHtml(order.getShippingApartmentSuite())).append(", ");
        }
        if (order.getShippingBuildingName() != null && !order.getShippingBuildingName().isBlank()) {
            addressLine.append(escapeHtml(order.getShippingBuildingName())).append(", ");
        }
        addressLine.append(escapeHtml(order.getShippingStreetAddress()));

        return "<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"UTF-8\"/>"
            + "<title>VASTRA Atelier Invoice - " + escapeHtml(order.getOrderNumber()) + "</title>"
            + "<style>body{font-family:Arial,Helvetica,sans-serif;color:#111;margin:0;padding:36px;background:#fff;}"
            + ".wrap{max-width:780px;margin:0 auto;border:1px solid #e5e1da;padding:36px;}"
            + ".hdr{display:flex;justify-content:space-between;align-items:flex-start;border-bottom:2px solid #111;padding-bottom:20px;margin-bottom:24px;}"
            + ".brand{font-size:24px;letter-spacing:0.25em;font-weight:700;}.sub{font-size:10px;letter-spacing:0.3em;color:#8a8a8a;margin-top:4px;}"
            + ".meta{text-align:right;font-size:12px;line-height:1.6;}.grid{display:flex;justify-content:space-between;gap:24px;margin-bottom:24px;font-size:12px;line-height:1.6;}"
            + "table{width:100%;border-collapse:collapse;margin-bottom:24px;font-size:13px;}"
            + "th{background:#111;color:#fff;text-align:left;padding:10px;font-size:11px;letter-spacing:0.08em;text-transform:uppercase;}"
            + "td{padding:12px 10px;border-bottom:1px solid #eee;vertical-align:top;}"
            + ".totals{width:280px;margin-left:auto;font-size:13px;}.totals div{display:flex;justify-content:space-between;padding:5px 0;}"
            + ".grand{border-top:2px solid #111;margin-top:6px;padding-top:10px!important;font-weight:700;font-size:15px;}"
            + ".foot{margin-top:32px;padding-top:16px;border-top:1px solid #e5e1da;font-size:11px;color:#707070;text-align:center;}"
            + "</style></head><body><div class=\"wrap\">"
            + "<div class=\"hdr\"><div><div class=\"brand\">VASTRA</div><div class=\"sub\">ATELIER · ELEVATE YOUR STYLE</div></div>"
            + "<div class=\"meta\"><strong>TAX INVOICE</strong><br/>Order: " + escapeHtml(order.getOrderNumber())
            + "<br/>Date: " + dateStr + "<br/>Status: " + escapeHtml(String.valueOf(order.getOrderStatus())) + "</div></div>"
            + "<div class=\"grid\"><div><strong>BILLED &amp; DELIVERED TO</strong><br/>"
            + escapeHtml(order.getShippingFullName()) + "<br/>" + addressLine + "<br/>"
            + escapeHtml(order.getShippingCity()) + ", " + escapeHtml(order.getShippingState()) + " - " + escapeHtml(order.getShippingPostalCode()) + "<br/>"
            + escapeHtml(order.getShippingCountry()) + "<br/>Tel: " + escapeHtml(order.getShippingMobileNumber()) + "</div>"
            + "<div><strong>PAYMENT INFORMATION</strong><br/>Method: " + escapeHtml(String.valueOf(order.getPaymentMethod()))
            + "<br/>Status: " + escapeHtml(String.valueOf(order.getPaymentStatus())) + "</div></div>"
            + "<table><thead><tr><th>Garment &amp; Specification</th><th style=\"text-align:center\">Qty</th>"
            + "<th style=\"text-align:right\">Unit Price</th><th style=\"text-align:right\">Line Total</th></tr></thead>"
            + "<tbody>" + rows + "</tbody></table>"
            + "<div class=\"totals\">"
            + "<div><span>Subtotal</span><span>₹" + order.getSubtotal() + "</span></div>"
            + "<div><span>Collection Savings</span><span>- ₹" + (order.getDiscountAmount() != null ? order.getDiscountAmount() : BigDecimal.ZERO) + "</span></div>"
            + "<div><span>Courier &amp; Handling</span><span>₹" + (order.getDeliveryCharge() != null ? order.getDeliveryCharge() : BigDecimal.ZERO) + "</span></div>"
            + "<div class=\"grand\"><span>Total Payable</span><span>₹" + order.getTotalAmount() + "</span></div>"
            + "</div>"
            + "<div class=\"foot\">Thank you for choosing VASTRA Atelier · concierge@vastra-atelier.com · This is a computer-generated invoice.</div>"
            + "</div></body></html>";
    }

    private String escapeHtml(String input) {
        if (input == null) return "";
        return input.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    private Sort resolveSort(String sortBy) {
        if (sortBy == null) return Sort.by(Sort.Direction.DESC, "createdAt");
        switch (sortBy.toLowerCase().trim()) {
            case "oldest":
                return Sort.by(Sort.Direction.ASC, "createdAt");
            case "price_high":
            case "price_desc":
                return Sort.by(Sort.Direction.DESC, "totalAmount");
            case "price_low":
            case "price_asc":
                return Sort.by(Sort.Direction.ASC, "totalAmount");
            case "newest":
            default:
                return Sort.by(Sort.Direction.DESC, "createdAt");
        }
    }
}
