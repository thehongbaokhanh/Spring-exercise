package com.example.springbootexercise.service.product;

import com.example.springbootexercise.model.Product;
import com.example.springbootexercise.service.IGenerateService;

import java.util.Optional;

public interface IProductService extends IGenerateService<Product> {
    Iterable<Product> findByCategory(String category);
    Optional<Product> findByName(String name);
}
