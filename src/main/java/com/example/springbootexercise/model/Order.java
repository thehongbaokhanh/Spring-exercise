package com.example.springbootexercise.model;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    private String customerName;

    private Date orderDate;

    private String status;

    private Double totalAmount;

    @ElementCollection
    private List<String> products;
}

