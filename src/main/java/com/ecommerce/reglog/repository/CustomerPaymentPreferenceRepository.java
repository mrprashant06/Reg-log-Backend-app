package com.ecommerce.reglog.repository;

import com.ecommerce.reglog.entity.CustomerPaymentPreference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerPaymentPreferenceRepository extends JpaRepository<CustomerPaymentPreference, Long> {
    List<CustomerPaymentPreference> findByUserIdOrderByIsDefaultDescCreatedAtDesc(Long userId);

    Optional<CustomerPaymentPreference> findByIdAndUserId(Long id, Long userId);
}
