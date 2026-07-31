package com.student.studentmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

import javax.print.DocFlavor.STRING;

import org.springframework.data.repository.query.Param;

import com.student.studentmanagement.model.Student;

//Reads all the input and proceeds with Database (postgresql)
@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

        @Query("SELECT s FROM Student s")
        List<Student> getAllStudents();

        @Query("Select s FROM Student s WHERE s.name = :name")
        List<Student> getStudentByName(@Param("name") String name);

        @Query("Select s FROM Student s WHERE s.email = :email")
        List<Student> getStudentByEmail(@Param("email") String email);

        @Query("""
                        Select s FROM Student s
                        WHERE s.department.departmentName = :department
                        """)
        List<Student> getStudentByDepartment(@Param("department") String department);

        @Query("""
                        Select s FROM Student s WHERE s.name = :name AND s.email = :email
                        """)
        List<Student> getStudentByName(@Param("name") String name, @Param("email") String email);

        @Query("""
                        Select s FROM Student s ORDER BY s.name ASC
                        """)
        List<Student> getStudentSorted();

        @Query("""
                        Select COUNT(s) FROM Student s
                        """)
        Long countStudents();

        @Query(value = "Select * FROM students WHERE name = :name", nativeQuery = true)
        List<Student> getStudentByNameNative(@Param("name") String name);

        List<Student> findByEmail(String email);

        List<Student> findByNameAndEmail(String name, String email);

        List<Student> findByDepartmentDepartmentName(String Departmentname);

        List<Student> findByNameContaining(String keyword);

        List<Student> findByNameStartingWith(String prefix);

        List<Student> findByNameEndingWith(String suffix);

        List<Student> findByEmailContaining(String keyowrd);

        List<Student> findByNameIgnoreCase(String name);
}