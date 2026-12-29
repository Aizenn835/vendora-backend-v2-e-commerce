package com.codewithlei.vendora.product.dto.productData;

public interface ProductStatsProjection{
    Long getTotalProducts();
    Long getActiveProducts();
    Long getOutOfStock();
    Long getLowStock();
}
