package com.student.studentmanagement.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.student.studentmanagement.dto.StudentRequestDTO;
import com.student.studentmanagement.dto.StudentResponseDTO;
import com.student.studentmanagement.model.Student;
import com.student.studentmanagement.repository.DepartmentRepository;
import com.student.studentmanagement.repository.StudentRepository;

import org.springframework.transaction.annotation.Transactional;

import com.student.studentmanagement.repository.CourseRepository;
import com.student.studentmanagement.repository.IDCardRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.student.studentmanagement.model.Department;
import com.student.studentmanagement.model.IDCard;
import com.student.studentmanagement.model.Course;

import org.modelmapper.ModelMapper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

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

    @Transactional
    public StudentResponseDTO saveStudent(StudentRequestDTO dto) {
        Student student = new Student();
        // Basic Fields
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());

        // Department
        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow();
        student.setDepartment(department);

        // IDCard
        IDCard idCard = idCardRepository.findById(dto.getIdCardId())
                .orElseThrow();
        student.setIdCard(idCard);

        // Course
        List<Course> courses = courseRepository.findAllById(dto.getCourseIds());
        student.setCourses(courses);

        Student savedStudent = repository.save(student);

        StudentResponseDTO response = modelMapper.map(savedStudent, StudentResponseDTO.class);

        response.setDepartmentName(savedStudent.getDepartment().getDepartmentName());

        response.setCardNumber(savedStudent.getIdCard().getCardNumber());

        response.setCourseNames(savedStudent.getCourses().stream().map(Course::getCourseName).toList());
        return response;

    }

    /*
     * StudentResponseDTO response = new StudentResponseDTO();
     * response.setId(savedStudent.getId());
     * response.setName(savedStudent.getName());
     * response.setEmail(savedStudent.getEmail());
     * response.setDepartmentName(savedStudent.getDepartment().getDepartmentName());
     * response.setCardNumber(savedStudent.getIdCard().getCardNumber());
     * response.setCourseNames(
     * savedStudent.getCourses().stream().map(Course::getCourseName).toList());
     * return response;
     * 
     * 
     * StudentResponseDTO response = modelMapper.map(savedStudent,
     * StudentResponseDTO.class);
     * return response;
     * 
     * }
     */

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

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private IDCardRepository idCardRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private ModelMapper modelMapper;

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