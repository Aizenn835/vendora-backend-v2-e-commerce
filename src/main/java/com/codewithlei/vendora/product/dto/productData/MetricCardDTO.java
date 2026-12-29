package com.codewithlei.vendora.product.dto.productData;


import java.util.List;

public record MetricCardDTO(
        long count,
        double percentageChange,
        List<Long> history
){}
