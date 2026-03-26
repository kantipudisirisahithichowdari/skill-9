package com.example.university.controller;

import com.example.university.entity.Student;
import com.example.university.service.StudentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {
        try {
            Long studentId = Long.parseLong(id);
            return studentService.getStudentById(studentId);
        } catch (NumberFormatException e) {
            throw new com.example.university.exception.InvalidInputException("Invalid student ID format: " + id);
        }
    }

    
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }
}