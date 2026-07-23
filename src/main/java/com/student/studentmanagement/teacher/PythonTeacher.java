package com.student.studentmanagement.teacher;

import org.springframework.stereotype.Component;

@Component
public class PythonTeacher implements Teacher {

    @Override
    public String teach() {
        return "Teaching Python";
    }

}