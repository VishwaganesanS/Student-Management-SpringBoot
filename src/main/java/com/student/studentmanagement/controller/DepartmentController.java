package com.student.studentmanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.student.studentmanagement.model.Department;
import com.student.studentmanagement.service.DepartmentService;

@RestController
@RequestMapping("/Department")
public class DepartmentController {
    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Department> getAll() {
        return service.getAllDepartments();
    }

    @PostMapping
    public Department create(@RequestBody Department department) {
        return service.saveDepartment(department);
    }

    @GetMapping("/Id")
    public Department getById(@PathVariable Integer Id) {
        return service.getDepartmentById(Id);
    }

    @DeleteMapping("/Id")
    public String delete(@PathVariable Integer Id) {
        service.deleteDepartment(Id);
        return "Department deleted";
    }
}