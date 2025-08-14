package com.example.springbootexercise.repository;

import com.example.springbootexercise.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IEmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByName(String name);
    Iterable<Employee> findByDepartment(String department);
}
