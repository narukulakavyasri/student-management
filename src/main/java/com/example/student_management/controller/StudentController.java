package com.example.student_management.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.student_management.model.Student;
import com.example.student_management.repository.StudentRepository;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return repository.save(student);
    }

    // READ
    @GetMapping
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable String id, @RequestBody Student student) {
        student.setId(id);
        return repository.save(student);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable String id) {
        repository.deleteById(id);
    }
}