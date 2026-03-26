package com.example.university.service;

import com.example.university.entity.Student;

public interface StudentService {
    Student getStudentById(Long id);
    Student saveStudent(Student student);
}