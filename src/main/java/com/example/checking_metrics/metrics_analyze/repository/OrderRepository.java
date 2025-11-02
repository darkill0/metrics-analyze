package com.example.checking_metrics.metrics_analyze.repository;

import com.example.checking_metrics.metrics_analyze.entity.Order;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    @Query("SELECT o from Order o JOIN FETCH o.customer where o.customer.name=:name" )
    List<Order> findOrderByCustomerName(String name);

    // Использование @Value для проекции результата запроса в интерфейс DTO
    interface OrderSummary {
        @Value("#{target.customer.name}")
        String getCustomerName();

        @Value("#{target.products.size()}")
        int getProductCount();

        @Value("#{target.orderDate}")
        java.time.LocalDateTime getOrderDate();
    }

    @Query("SELECT o FROM Order o JOIN FETCH o.products")
    List<OrderSummary> findAllSummaries();

}
