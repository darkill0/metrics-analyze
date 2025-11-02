package com.example.checking_metrics.metrics_analyze.service;

import com.example.checking_metrics.metrics_analyze.dto.OrderDto;
import com.example.checking_metrics.metrics_analyze.dto.PersonDto;
import com.example.checking_metrics.metrics_analyze.repository.OrderRepository;
import com.example.checking_metrics.metrics_analyze.util.OrderDtoConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    @Autowired
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<OrderDto> getAllOrders() {
        return orderRepository.findAll().stream().map(OrderDtoConverter::convertOrderDto).collect(Collectors.toList());


    }

    public List<OrderDto> getOrdersByCustomerName(String customerName) {
        return orderRepository.findOrderByCustomerName(customerName).stream().map(OrderDtoConverter::convertOrderDto).collect(Collectors.toList());
    }

    public List<PersonDto> getPersonNamesFromOrder()
    {
        return orderRepository.findAllSummaries().stream().map(OrderDtoConverter::convertPersonDtoFromOrderSummary).collect(Collectors.toList());

    }

}
