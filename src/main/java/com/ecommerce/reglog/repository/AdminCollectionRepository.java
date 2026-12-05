package com.ecommerce.reglog.repository;

import com.ecommerce.reglog.entity.AdminCollection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminCollectionRepository extends JpaRepository<AdminCollection, Long> {
    List<AdminCollection> findAllByOrderByCreatedAtDesc();
}
