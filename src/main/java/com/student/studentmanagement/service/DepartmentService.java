package com.student.studentmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.student.studentmanagement.model.Department;
import com.student.studentmanagement.repository.DepartmentRepository;

@Service
public class DepartmentService {
    private final DepartmentRepository repository;

    public DepartmentService(DepartmentRepository repository) {
        this.repository = repository;
    }

    public List<Department> getAllDepartments() {
        return repository.findAll();
    }

    public Department saveDepartment(Department department) {
        return repository.save(department);
    }

    public Department getDepartmentById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteDepartment(Integer id) {
        repository.deleteById(id);
    }
}
