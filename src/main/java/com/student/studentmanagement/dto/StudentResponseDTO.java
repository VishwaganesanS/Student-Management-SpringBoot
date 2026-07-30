package com.student.studentmanagement.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentResponseDTO {

    private Integer id;

    private String name;

    private String email;

    private String departmentName;

    private String cardNumber;

    private List<String> courseNames;
}