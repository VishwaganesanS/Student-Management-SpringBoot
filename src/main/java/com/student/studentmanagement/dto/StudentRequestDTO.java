package com.student.studentmanagement.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentRequestDTO {

    private String name;

    private String email;

    private Integer departmentId;

    private Integer idCardId;

    private List<Integer> courseIds;
}