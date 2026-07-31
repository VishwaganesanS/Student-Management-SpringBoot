package com.student.studentmanagement.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import com.student.studentmanagement.model.Student;
import com.student.studentmanagement.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService service;

    @Test
    void testGetStudentById() {

        Student student = new Student();
        student.setId(1);
        student.setName("Vishwa");
        student.setEmail("vishwa@gmail.com");

        when(repository.findById(1))
                .thenReturn(Optional.of(student));

        Student result = service.getStudentById(1);

        assertEquals("Vishwa", result.getName());
        assertEquals("vishwa@gmail.com", result.getEmail());

    }

}