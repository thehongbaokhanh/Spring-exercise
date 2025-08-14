package com.example.springbootexercise.service.employee;

import com.example.springbootexercise.model.Employee;
import com.example.springbootexercise.service.IGenerateService;

import java.util.Optional;

public interface IEmployeeService extends IGenerateService<Employee> {
    Optional<Employee> findByName(String name);
    Iterable<Employee> findByDepartment(String department);
}
