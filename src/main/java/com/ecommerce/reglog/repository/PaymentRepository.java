package com.ecommerce.reglog.repository;

import com.ecommerce.reglog.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByTransactionId(String transactionId);
    Optional<Payment> findByPayuMihpayid(String payuMihpayid);
    Optional<Payment> findByRazorpayOrderId(String razorpayOrderId);
    Optional<Payment> findByOrderId(Long orderId);
    List<Payment> findAllByOrderByCreatedAtDesc();
    List<Payment> findTop15ByUserIdOrderByCreatedAtDesc(Long userId);
}
