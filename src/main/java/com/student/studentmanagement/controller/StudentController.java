package com.student.studentmanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.student.studentmanagement.model.Student;
import com.student.studentmanagement.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // get all
    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    // get by id
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        return service.getStudentById(id);
    }

    // Create
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return service.saveStudent(student);
    }

    // update
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Integer id,
            @RequestBody Student student) {
        return service.updateStudent(id, student);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        service.deleteStudent(id);
        return "Student Deleted Successfully";
    }

    @GetMapping("/hello")
    public String hello() {
        System.out.println("HELLO ENDPOINT HIT");
        return "Hello";
    }
}