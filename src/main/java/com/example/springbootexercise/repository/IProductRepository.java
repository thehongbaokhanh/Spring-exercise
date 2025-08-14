package com.example.springbootexercise.repository;

import com.example.springbootexercise.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByName(String name);
    Iterable<Product> findByCategory(String category);
}
