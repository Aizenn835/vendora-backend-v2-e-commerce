package com.codewithlei.vendora.product.projection;

public interface ProductStatsProjection{
    Long getTotalProducts();
    Long getActiveProducts();
    Long getOutOfStock();
    Long getLowStock();
}
