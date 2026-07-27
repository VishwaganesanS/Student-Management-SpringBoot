package com.student.studentmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.student.studentmanagement.model.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {

}