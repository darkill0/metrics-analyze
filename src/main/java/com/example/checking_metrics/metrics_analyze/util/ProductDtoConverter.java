package com.example.checking_metrics.metrics_analyze.util;

import com.example.checking_metrics.metrics_analyze.dto.ProductDto;
import com.example.checking_metrics.metrics_analyze.entity.Product;

public class ProductDtoConverter {

    public static ProductDto convertProductDto(Product product) {
        return ProductDto.builder().id(product.getId()).name(product.getName())
                .price(product.getPrice())
                .orders(product.getOrders())
                .build();
    }
}
