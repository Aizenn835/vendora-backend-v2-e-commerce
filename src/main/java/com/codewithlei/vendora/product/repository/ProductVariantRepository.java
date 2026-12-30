package com.codewithlei.vendora.product.repository;

import com.codewithlei.vendora.product.entity.ProductEntity;
import com.codewithlei.vendora.product.entity.ProductVariantEntity;
import com.codewithlei.vendora.product.projection.ProductStatsProjection;
import com.codewithlei.vendora.seller.SellerProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductVariantRepository extends JpaRepository<ProductVariantEntity , Long> {
    Optional<ProductVariantEntity> findByIdAndProduct(Long id , ProductEntity product);

    Integer countByProduct(ProductEntity product);

    @Query(value = """
        SELECT
            COUNT(DISTINCT p.product) AS totalProducts,
            SUM(CASE WHEN p.stock = 0 THEN 1 ELSE 0 END) AS outOfStock,
            SUM(CASE WHEN p.stock > 0 AND p.stock <= :threshold THEN 1 ELSE 0 END) AS lowStock
        FROM ProductVariantEntity p WHERE p.product.sellerProfile = :seller
    """)
    ProductStatsProjection getCurrentInventoryStocks(@Param("threshold") int threshold , @Param("seller")SellerProfileEntity seller);
}
