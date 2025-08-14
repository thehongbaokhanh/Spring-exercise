package com.example.springbootexercise.service.Order;

import com.example.springbootexercise.model.Order;
import com.example.springbootexercise.service.IGenerateService;

public interface IOrderService extends IGenerateService<Order> {
    Iterable<Order> findByCustomerName(String name);
}
