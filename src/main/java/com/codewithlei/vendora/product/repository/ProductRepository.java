package com.codewithlei.vendora.product.repository;

import com.codewithlei.vendora.product.dto.productData.ProductStatsProjection;
import com.codewithlei.vendora.product.entity.ProductEntity;
import com.codewithlei.vendora.seller.SellerProfileEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    Page<ProductEntity> findBySellerProfile(SellerProfileEntity sellerProfile ,
                                            Pageable pageable);
    Optional<ProductEntity> findBySellerProfileAndId(SellerProfileEntity sellerProfile, Long id);

    Boolean existsByProductNameAndSellerProfile(String productName, SellerProfileEntity sellerProfile);

//    @Query("""
//        SELECT
//            COUNT(*) AS totalProducts,
//            SUM(CASE WHEN p.isActive = true THEN 1 ELSE 0 END) AS activeProducts,
//            SUM(CASE WHEN P.)
//        FROM ProductEntity p
//    """)
//    ProductStatsProjection productStats()

}
