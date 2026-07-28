package com.student.studentmanagement.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.student.studentmanagement.model.Student;
import com.student.studentmanagement.repository.StudentRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Sends the request and gets the List of Students in order
    public List<Student> getAllStudents() {
        return repository.findAll(Sort.by("id"));
    }

    public List<Student> getAllStudentsJPQA() {
        return repository.getAllStudents();
    }

    // Sends the requesr and gets the List of Id (GET)
    public Student getStudentById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public List<Student> getStudentByName(String name) {
        return repository.getStudentByName(name);
    }

    public Student saveStudent(Student student) {

        return repository.save(student);
    }

    public List<Student> getStudentByDepartment(String department) {
        return repository.getStudentByDepartment(department);
    }

    public List<Student> getStudentByEmail(String email) {
        return repository.getStudentByEmail(email);
    }

    public List<Student> getStudentByNameAndEmail(String name, String email) {
        return repository.findByNameAndEmail(name, email);
    }

    public List<Student> getStudentByNameContaining(String keyword) {
        return repository.findByNameContaining(keyword);
    }

    public List<Student> getStudentByNameStartingWith(String prefix) {
        return repository.findByNameStartingWith(prefix);
    }

    public List<Student> getStudentByDepartmentDepartmentName(String Departmentname) {
        return repository.findByDepartmentDepartmentName(Departmentname);
    }

    public List<Student> getStudentByNameEndingWith(String suffix) {
        return repository.findByNameEndingWith(suffix);
    }

    public List<Student> getStudentByEmailContaining(String keyword) {
        return repository.findByEmailContaining(keyword);
    }

    public List<Student> getStudentByNameIgnoreCase(String name) {
        return repository.findByNameIgnoreCase(name);
    }

    public Page<Student> getStudents(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public List<Student> getStudentsSorted(String field) {
        return repository.findAll(Sort.by(field));
    }

    public List<Student> getStudentsSortedDesc(String field) {
        return repository.findAll(Sort.by(field).descending());
    }

    // if the request as asked it should provide the below details along with the id
    // (PUT)
    public Student updateStudent(Integer id, Student student) {

        Student existingStudent = repository.findById(id).orElse(null);

        if (existingStudent != null) {
            existingStudent.setName(student.getName());
            existingStudent.setDepartment(student.getDepartment());
            existingStudent.setEmail(student.getEmail());

            return repository.save(existingStudent);
        }

        return null;
    }

    // if the user asked to delete the row this request goes in and sends the result
    // (DELETE)
    public void deleteStudent(Integer id) {
        repository.deleteById(id);
    }
}