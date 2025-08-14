package com.example.springbootexercise.controller;

import com.example.springbootexercise.model.Classroom;
import com.example.springbootexercise.model.Student;
import com.example.springbootexercise.service.classroom.IClassroomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/classroom")
public class ClassroomController {
    @Autowired
    IClassroomService classroomService;

    @GetMapping("")
    public ResponseEntity<Iterable<Classroom>> findAll() {
        List<Classroom> classroom = (List<Classroom>) classroomService.findAll();
        if (classroom.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(classroom, HttpStatus.OK);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Classroom> findById(@PathVariable Long id) {
        Classroom classroom = classroomService.findById(id).orElse(null);
        if (classroom == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(classroom, HttpStatus.OK);
        }
    }

    @GetMapping("/teacherName/{teacherName}")
    public ResponseEntity<Iterable<Classroom>> findByTeacherName(@PathVariable String teacherName) {
        List<Classroom> classroom = (List<Classroom>) classroomService.findByTeacherName(teacherName);
        if (classroom.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(classroom, HttpStatus.OK);
        }
    }

    @GetMapping("/className/{className}")
    public ResponseEntity<Iterable<Classroom>> findByClassName(@PathVariable String className) {
        List<Classroom> classroom = (List<Classroom>) classroomService.findByClassName(className);
        if (classroom.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(classroom, HttpStatus.OK);
        }
    }

    @PostMapping("/create")
    public ResponseEntity<Classroom> save(@RequestBody Classroom classroom) {
        return new ResponseEntity<>(classroomService.save(classroom), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Classroom> update(@PathVariable Long id, @RequestBody Classroom classroom) {
        Optional<Classroom> classroomOptional = classroomService.findById(id);
        if (!classroomOptional.isPresent()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        classroom.setClassId(classroomOptional.get().getClassId());
        return new ResponseEntity<>(classroomService.save(classroom), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Classroom> delete(@PathVariable Long id) {
        classroomService.delete(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
