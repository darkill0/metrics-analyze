package com.example.checking_metrics.metrics_analyze.controllers;

import com.example.checking_metrics.metrics_analyze.dto.ProductDto;
import com.example.checking_metrics.metrics_analyze.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {


    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products/all")
    public ResponseEntity<List<ProductDto>> getAllProducts()
    {
       return new ResponseEntity<List<ProductDto>>(productService.getAllProducts(), HttpStatus.OK);

    }
}
