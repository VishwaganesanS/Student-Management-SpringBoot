package com.student.studentmanagement.teacher;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class JavaTeacher implements Teacher {

    @Override
    public String teach() {
        return "Teaching Java";
    }

}