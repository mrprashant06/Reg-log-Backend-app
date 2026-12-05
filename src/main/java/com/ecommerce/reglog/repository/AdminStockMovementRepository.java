package com.ecommerce.reglog.repository;

import com.ecommerce.reglog.entity.AdminStockMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminStockMovementRepository extends JpaRepository<AdminStockMovement, Long> {
    List<AdminStockMovement> findTop50ByOrderByCreatedAtDesc();
}
