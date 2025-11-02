package com.example.checking_metrics.metrics_analyze.controllers;

import com.example.checking_metrics.metrics_analyze.dto.OrderDto;
import com.example.checking_metrics.metrics_analyze.dto.PersonDto;
import com.example.checking_metrics.metrics_analyze.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class OrderController {


    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/orders/all")
    public ResponseEntity<List<OrderDto>> getAllOrders() {
        return new ResponseEntity<>(orderService.getAllOrders(), HttpStatus.OK);
    }

    @GetMapping("/orders/{name}")
    public ResponseEntity<List<OrderDto>> getOrdersByNameCustomer(@PathVariable String name) {
        return new ResponseEntity<>(orderService.getOrdersByCustomerName(name), HttpStatus.OK);
    }

    @GetMapping("/orders/customers")
    public ResponseEntity<List<PersonDto>> getCustomers() {
        return new ResponseEntity<>(orderService.getPersonNamesFromOrder(), HttpStatus.OK);
    }
}
