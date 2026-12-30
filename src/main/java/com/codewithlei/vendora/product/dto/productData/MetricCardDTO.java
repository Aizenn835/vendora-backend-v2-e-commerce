package com.codewithlei.vendora.product.dto.productData;


import java.util.List;

public record MetricCardDTO(
        long totalProducts,
        long outOfStock,
        long lowStock
){}
