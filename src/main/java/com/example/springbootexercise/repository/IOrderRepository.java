package com.example.springbootexercise.repository;

import com.example.springbootexercise.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IOrderRepository extends JpaRepository<Order, Long> {
    Iterable<Order> findByCustomerName(String name);
}
