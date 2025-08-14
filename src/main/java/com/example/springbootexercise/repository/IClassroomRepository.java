package com.example.springbootexercise.repository;

import com.example.springbootexercise.model.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IClassroomRepository extends JpaRepository<Classroom, Long> {
    Iterable<Classroom> findByClassName(String className);
    Iterable<Classroom> findByTeacherName(String teacherName);
}
