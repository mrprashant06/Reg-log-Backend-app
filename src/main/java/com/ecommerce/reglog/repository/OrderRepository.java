package com.ecommerce.reglog.repository;

import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.enums.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<PurchaseOrder, Long>, JpaSpecificationExecutor<PurchaseOrder> {

    Page<PurchaseOrder> findByUserId(Long userId, Pageable pageable);

    List<PurchaseOrder> findByUserIdOrderByCreatedAtDesc(Long userId);

    List<PurchaseOrder> findTop8ByUserIdOrderByCreatedAtDesc(Long userId);

    List<PurchaseOrder> findTop8ByUserIdAndOrderNumberContainingIgnoreCaseOrderByCreatedAtDesc(Long userId, String orderNumberQuery);

    Page<PurchaseOrder> findByOrderStatus(OrderStatus orderStatus, Pageable pageable);

    Optional<PurchaseOrder> findByIdAndUserId(Long id, Long userId);

    Optional<PurchaseOrder> findByOrderNumber(String orderNumber);

    Optional<PurchaseOrder> findByOrderNumberAndUserId(String orderNumber, Long userId);

    @Query("SELECT CASE WHEN COUNT(oi) > 0 THEN true ELSE false END " +
           "FROM PurchaseOrder o JOIN o.items oi " +
           "WHERE o.user.id = :userId AND o.orderStatus = :status AND oi.product.id = :productId")
    boolean existsByUserIdAndOrderStatusAndProductId(
            @Param("userId") Long userId,
            @Param("status") OrderStatus status,
            @Param("productId") Long productId);
}
