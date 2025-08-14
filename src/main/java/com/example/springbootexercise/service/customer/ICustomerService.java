package com.example.springbootexercise.service.customer;

import com.example.springbootexercise.model.Customer;
import com.example.springbootexercise.service.IGenerateService;

import java.util.Optional;

public interface ICustomerService extends IGenerateService<Customer> {
    Iterable<Customer> findByName(String name);
    Optional<Customer> findByEmail(String email);
}
