package com.example.springbootexercise.service.classroom;

import com.example.springbootexercise.model.Classroom;
import com.example.springbootexercise.repository.IClassroomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClassroomService implements IClassroomService {

    @Autowired
    private IClassroomRepository classroomRepository;

    @Override
    public Iterable<Classroom> findAll() {
        return classroomRepository.findAll();
    }

    @Override
    public Optional<Classroom> findById(Long id) {
        return classroomRepository.findById(id);
    }

    @Override
    public Classroom save(Classroom classroom) {
        return classroomRepository.save(classroom);
    }

    @Override
    public void delete(Long id) {
        classroomRepository.deleteById(id);
    }

    @Override
    public Iterable<Classroom> findByClassName(String className) {
        return classroomRepository.findByClassName(className);
    }

    @Override
    public Iterable<Classroom> findByTeacherName(String teacherName) {
        return classroomRepository.findByTeacherName(teacherName);
    }
}
