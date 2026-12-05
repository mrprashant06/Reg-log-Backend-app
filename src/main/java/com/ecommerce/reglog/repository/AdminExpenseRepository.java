package com.ecommerce.reglog.repository;

import com.ecommerce.reglog.entity.AdminExpense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminExpenseRepository extends JpaRepository<AdminExpense, Long> {
    List<AdminExpense> findAllByOrderByExpenseDateDescCreatedAtDesc();
}
