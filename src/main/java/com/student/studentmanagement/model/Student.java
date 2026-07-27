package com.student.studentmanagement.model;

import jakarta.annotation.sql.DataSourceDefinition;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//Creating Table Students 
@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor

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

    @NotBlank(message = "Email should not be empty")
    @Email(message = "Please enter your valid email")
    @Column(nullable = false)
    private String email;

    @NotNull(message = "Department is required")
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    /*
     * public Student() {
     * }
     * 
     * public Student(Integer id, String name, String department, String email) {
     * this.id = id;
     * this.name = name;
     * this.department = department;
     * this.email = email;
     * }
     * 
     * // Using Getters and Setters
     * public Integer getId() {
     * return id;
     * }
     * 
     * public void setId(Integer id) {
     * this.id = id;
     * }
     * 
     * public String getName() {
     * return name;
     * }
     * 
     * public void setName(String name) {
     * this.name = name;
     * }
     * 
     * public String getDepartment() {
     * return department;
     * }
     * 
     * public void setDepartment(String department) {
     * this.department = department;
     * }
     * 
     * public void setEmail(String email) {
     * this.email = email;
     * }
     * 
     * public String getEmail() {
     * return email;
     * }
     */
}
