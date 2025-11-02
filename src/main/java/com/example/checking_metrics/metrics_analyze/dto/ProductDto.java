package com.example.checking_metrics.metrics_analyze.dto;

import com.example.checking_metrics.metrics_analyze.entity.Order;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToMany;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@Builder
public class ProductDto {
    @JsonProperty
    private Long id;
    @JsonProperty
    private String name;
    @JsonProperty
    private BigDecimal price;
    @JsonProperty
    private List<Order> orders;
}
