package com.student.studentmanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.student.studentmanagement.model.Student;
import com.student.studentmanagement.service.StudentService;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.student.studentmanagement.dto.StudentRequestDTO;
import com.student.studentmanagement.dto.StudentResponseDTO;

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
    public StudentResponseDTO createStudent(@RequestBody StudentRequestDTO dto) {
        return service.saveStudent(dto);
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

    @GetMapping("/Search")
    public List<Student> getStudentByNameAndEmail(
            @RequestParam String name,
            @RequestParam String email) {
        return service.getStudentByNameAndEmail(name, email);
    }

    @GetMapping("/name/contains/{keyword}")
    public List<Student> getStudentByNameContaining(
            @PathVariable String keyword) {
        return service.getStudentByNameContaining(keyword);
    }

    @GetMapping("/name/starting/{prefix}")
    public List<Student> getStudentByNameStartingWith(
            @PathVariable String prefix) {
        return service.getStudentByNameStartingWith(prefix);
    }

    @GetMapping("/department/{department}")
    public List<Student> getStudentByDepartmentDepartmentName(
            @PathVariable String department) {
        return service.getStudentByDepartmentDepartmentName(department);
    }

    @GetMapping("/name/ending/{suffix}")
    public List<Student> getStudentByNameEndingWith(
            @PathVariable String suffix) {
        return service.getStudentByNameEndingWith(suffix);
    }

    @GetMapping("/email/contains/{keyword}")
    public List<Student> getStudentByEmailContaining(
            @PathVariable String keyword) {
        return service.getStudentByEmailContaining(keyword);
    }

    @GetMapping("/name/ignorecase/{name}")
    public List<Student> getStudentByNameIgnoreCase(
            @PathVariable String name) {
        return service.getStudentByNameIgnoreCase(name);
    }

    @GetMapping("/page")
    public Page<Student> getStudents(Pageable pageable) {
        return service.getStudents(pageable);
    }

    @GetMapping("/sort/{field}")
    public List<Student> getStudentsSorted(
            @PathVariable String field) {
        return service.getStudentsSorted(field);
    }

    @GetMapping("/sortdesc/{field}")
    public List<Student> getStudentsSortedDesc(
            @PathVariable String field) {
        return service.getStudentsSortedDesc(field);
    }
}