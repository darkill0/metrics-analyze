package com.example.checking_metrics.metrics_analyze.dto;

import com.example.checking_metrics.metrics_analyze.entity.Order;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class PersonDto {


    @JsonProperty
    private Long id;
    @JsonProperty
    private String name;
    @JsonProperty
    private String email;
    @JsonProperty
    private List<Order> orders;
}
