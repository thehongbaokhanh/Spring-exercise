package com.example.springbootexercise.service.classroom;

import com.example.springbootexercise.model.Classroom;
import com.example.springbootexercise.service.IGenerateService;

public interface IClassroomService extends IGenerateService<Classroom> {
    Iterable<Classroom> findByClassName(String className);
    Iterable<Classroom> findByTeacherName(String teacherName);

}
