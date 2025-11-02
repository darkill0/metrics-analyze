package com.example.checking_metrics.metrics_analyze.service;

import com.example.checking_metrics.metrics_analyze.dto.ProductDto;
import com.example.checking_metrics.metrics_analyze.repository.ProductRepository;
import com.example.checking_metrics.metrics_analyze.util.ProductDtoConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductDto> getAllProducts() {
        return productRepository.findAll().stream().map(ProductDtoConverter::convertProductDto).collect(Collectors.toList());
    }
}
