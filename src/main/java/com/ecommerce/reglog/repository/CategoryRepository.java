package com.ecommerce.reglog.repository;

import com.ecommerce.reglog.entity.Category;
import com.ecommerce.reglog.enums.Gender;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findBySlug(String slug);
    List<Category> findByIsActiveTrueOrderByDisplayOrderAsc();
    List<Category> findByGenderAndIsActiveTrueOrderByDisplayOrderAsc(Gender gender);
    List<Category> findByGenderOrderByDisplayOrderAsc(Gender gender);
    boolean existsBySlug(String slug);
    boolean existsByName(String name);
    boolean existsByNameAndGender(String name, Gender gender);
}
