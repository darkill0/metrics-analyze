package com.example.checking_metrics.metrics_analyze.repository;

import com.example.checking_metrics.metrics_analyze.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
