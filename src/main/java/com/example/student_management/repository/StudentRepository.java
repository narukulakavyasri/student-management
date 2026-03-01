package com.example.student_management.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.student_management.model.Student;

public interface StudentRepository extends MongoRepository<Student, String> {
}