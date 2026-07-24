package com.student.studentmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

//Creating Table Students 
@Entity
@Table(name = "students")
public class Student {

    @Id
    // need not to insert id as @GeneratedValue takes care of it
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Name cannot be empty")
    @Size(min = 3, max = 30, message = "Characters should be between 3 to 30")

    // assigning column names
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Department should not be empty")
    @Column(nullable = false)
    private String department;

    @NotBlank(message = "Email should not be empty")
    @Email(message = "Please enter your valid email")
    @Column(nullable = false)
    private String email;

    public Student() {
    }

    public Student(Integer id, String name, String department, String email) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.email = email;
    }

    // Using Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
