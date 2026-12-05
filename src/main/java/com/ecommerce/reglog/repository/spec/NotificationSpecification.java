package com.ecommerce.reglog.repository.spec;

import com.ecommerce.reglog.entity.Notification;
import com.ecommerce.reglog.enums.NotificationChannel;
import com.ecommerce.reglog.enums.NotificationStatus;
import com.ecommerce.reglog.enums.NotificationType;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

/**
 * Dynamic filter specification for Admin notification audit queries.
 */
public final class NotificationSpecification {

    private NotificationSpecification() {}

    public static Specification<Notification> filter(
            NotificationType notificationType,
            NotificationChannel channel,
            NotificationStatus status,
            String query) {
        return (root, cq, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (notificationType != null) {
                predicates.add(cb.equal(root.get("notificationType"), notificationType));
            }
            if (channel != null) {
                predicates.add(cb.equal(root.get("channel"), channel));
            }
            if (status != null) {
                predicates.add(cb.equal(root.get("messageStatus"), status));
            }
            if (query != null && !query.trim().isEmpty()) {
                String pattern = "%" + query.trim().toLowerCase() + "%";
                Join<Object, Object> orderJoin = root.join("order", JoinType.LEFT);
                Join<Object, Object> customerJoin = root.join("customer", JoinType.LEFT);
                predicates.add(cb.or(
                        cb.like(cb.lower(orderJoin.get("orderNumber")), pattern),
                        cb.like(cb.lower(customerJoin.get("fullName")), pattern),
                        cb.like(cb.lower(root.get("recipient")), pattern),
                        cb.like(cb.lower(root.get("eventKey")), pattern)
                ));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
