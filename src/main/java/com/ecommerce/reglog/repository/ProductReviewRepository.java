package com.ecommerce.reglog.repository;

import com.ecommerce.reglog.entity.ProductReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductReviewRepository extends JpaRepository<ProductReview, Long> {
    List<ProductReview> findByProductIdOrderByCreatedAtDesc(Long productId);

    List<ProductReview> findByUserIdOrderByCreatedAtDesc(Long userId);

    Optional<ProductReview> findByUserIdAndProductId(Long userId, Long productId);

    Optional<ProductReview> findByIdAndUserId(Long id, Long userId);

    @Query("SELECT AVG(r.rating) FROM ProductReview r WHERE r.product.id = :productId")
    Double calculateAverageRatingByProductId(@Param("productId") Long productId);

    long countByProductId(Long productId);
}
