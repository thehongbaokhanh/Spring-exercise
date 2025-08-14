package com.example.springbootexercise.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name = "employees")
@Data
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;
    private String name;
    private Date dob;
    private String position;
    private String department;
    private double salary;
    private String email;
    private String phone;
}
