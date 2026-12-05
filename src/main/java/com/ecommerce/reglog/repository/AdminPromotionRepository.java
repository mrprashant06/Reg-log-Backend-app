package com.ecommerce.reglog.repository;

import com.ecommerce.reglog.entity.AdminPromotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminPromotionRepository extends JpaRepository<AdminPromotion, Long> {
    List<AdminPromotion> findAllByOrderByCreatedAtDesc();
    boolean existsByCodeIgnoreCase(String code);
}
