package com.example.springbootexercise.repository;

import com.example.springbootexercise.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IStudentRepository extends JpaRepository<Student, Long> {
    Iterable<Student> findByLastName(String name);
    Iterable<Student> findByClassName(String className);
}
