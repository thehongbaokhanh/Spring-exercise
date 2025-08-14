package com.example.springbootexercise.repository;

import com.example.springbootexercise.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ICustomerRepository extends JpaRepository<Customer, Long> {
    Iterable<Customer> findByFullName(String name);
    Optional<Customer> findByEmail(String email);
}
