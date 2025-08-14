package com.example.springbootexercise.service.student;

import com.example.springbootexercise.model.Student;
import com.example.springbootexercise.service.IGenerateService;

public interface IStudentService extends IGenerateService<Student> {
    Iterable<Student> findByLastName(String name);
    Iterable<Student> findByClassName(String className);
}
