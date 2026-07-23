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

    public List<Student> getAllStudents() {
        return repository.findAll(Sort.by("id"));
    }

    public Student getStudentById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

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

    public void deleteStudent(Integer id) {
        repository.deleteById(id);
    }
}
