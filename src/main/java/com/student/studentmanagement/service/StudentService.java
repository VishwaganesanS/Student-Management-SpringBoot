package com.student.studentmanagement.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.student.studentmanagement.model.Student;
import com.student.studentmanagement.repository.StudentRepository;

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