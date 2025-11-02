package com.example.checking_metrics.metrics_analyze.dto;

import com.example.checking_metrics.metrics_analyze.entity.Person;
import com.example.checking_metrics.metrics_analyze.entity.Product;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@Builder
public class OrderDto {


    @JsonProperty
    private Long id;
    @JsonProperty
    private Person customer;
    @JsonProperty
    private List<Product> products;
    @JsonProperty
    private LocalDateTime orderDate;
}
