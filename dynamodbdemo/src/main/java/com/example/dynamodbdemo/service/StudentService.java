package com.example.dynamodbdemo.service;


import com.example.dynamodbdemo.models.Student;
import com.example.dynamodbdemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void create(Student student) {
        repository.save(student);
    }

    public Optional<Student> get(String studentId, String courseId) {
        return repository.findById(studentId, courseId);
    }

    public List<Student> getAll() {
        return repository.findAll();
    }

    public List<Student> getByCourse(String courseId) {
        return repository.findByCourseId(courseId);
    }

    public void update(String studentId, String courseId, Student updated) {
        updated.setStudentId(studentId);
        updated.setCourseId(courseId);
        repository.save(updated);
    }

    public void delete(String studentId, String courseId) {
        repository.delete(studentId, courseId);
    }
}
