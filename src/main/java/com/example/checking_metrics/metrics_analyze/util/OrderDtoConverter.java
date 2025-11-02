package com.example.checking_metrics.metrics_analyze.util;

import com.example.checking_metrics.metrics_analyze.dto.OrderDto;
import com.example.checking_metrics.metrics_analyze.dto.PersonDto;
import com.example.checking_metrics.metrics_analyze.entity.Order;
import com.example.checking_metrics.metrics_analyze.repository.OrderRepository;

public class OrderDtoConverter {

    public static OrderDto convertOrderDto(Order order) {
        return OrderDto.builder().id(order.getId())
                .orderDate(order.getOrderDate())
                .products(order.getProducts())
                .customer(order.getCustomer())
                .build();
    }

    public static PersonDto convertPersonDtoFromOrderSummary(OrderRepository.OrderSummary orderSummary) {
        return PersonDto.builder().name(orderSummary.getCustomerName()).build();
    }


}
