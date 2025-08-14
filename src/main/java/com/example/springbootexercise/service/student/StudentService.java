package com.example.springbootexercise.service.student;

import com.example.springbootexercise.model.Student;
import com.example.springbootexercise.repository.IStudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService implements IStudentService {

    @Autowired
    private IStudentRepository studentRepository;

    @Override
    public Iterable<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    @Override
    public Student save(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public void delete(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    public Iterable<Student> findByLastName(String name) {
        return studentRepository.findByLastName(name);
    }

    @Override
    public Iterable<Student> findByClassName(String className) {
        return studentRepository.findByClassName(className);
    }
}
