package com.student.studentmanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.student.studentmanagement.model.Student;
import com.student.studentmanagement.service.StudentService;
import jakarta.validation.Valid;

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

    @GetMapping("/JQPA")
    public List<Student> getAllStudentsJPQA() {
        return service.getAllStudentsJPQA();
    }

    @GetMapping("/name/{name}")
    public List<Student> getStudentByName(@PathVariable String name) {
        return service.getStudentByName(name);
    }

    // get by id
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        System.out.println("POST METHOD CALLED");
        return service.getStudentById(id);
    }

    @GetMapping("/testValidation")
    public String testValidation(@Valid Student student) {
        return "OK";
    }

    @GetMapping("/email/{email}")
    public List<Student> getStudentByEmail(@PathVariable String email) {
        return service.getStudentByEmail(email);
    }

    // Create
    /*
     * @PostMapping
     * public Student createStudent(@Valid @RequestBody Student student) {
     * return service.saveStudent(student);
     * }
     */

    @PostMapping
    public Student createStudent(@Valid @RequestBody Student student) {

        System.out.println("Name = '" + student.getName() + "'");

        return service.saveStudent(student);
    }

    // update
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Integer id,
            @Valid @RequestBody Student student) {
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

    @GetMapping("/department/{name}")
    public List<Student> getByDepartment(
            @PathVariable String name) {
        return service.getStudentByDepartment(name);
    }

    @GetMapping("/Search")
    public List<Student> getStudentByNameAndEmail(
            @RequestParam String name,
            @RequestParam String email) {
        return service.getStudentByNameAndEmail(name, email);
    }
}