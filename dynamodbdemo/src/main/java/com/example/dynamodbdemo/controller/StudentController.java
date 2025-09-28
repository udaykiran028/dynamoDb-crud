package com.example.dynamodbdemo.controller;


import com.example.dynamodbdemo.models.Student;
import com.example.dynamodbdemo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student student) {
        service.create(student);
        return new ResponseEntity<>(student, HttpStatus.CREATED);
    }

    @GetMapping("/{studentId}/{courseId}")
    public ResponseEntity<Student> get(@PathVariable String studentId, @PathVariable String courseId) {
        return service.get(studentId, courseId)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    @GetMapping
    public List<Student> getAll() {
        return service.getAll();
    }

    @GetMapping("/course/{courseId}")
    public List<Student> getByCourse(@PathVariable String courseId) {
        return service.getByCourse(courseId);
    }

    @PutMapping("/{studentId}/{courseId}")
    public ResponseEntity<Student> update(@PathVariable String studentId,
                                          @PathVariable String courseId,
                                          @RequestBody Student updated) {
        // optional: verify exists
        if (service.get(studentId, courseId).isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found");
        }
        service.update(studentId, courseId, updated);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{studentId}/{courseId}")
    public ResponseEntity<Void> delete(@PathVariable String studentId, @PathVariable String courseId) {
        service.delete(studentId, courseId);
        return ResponseEntity.noContent().build();
    }
}
