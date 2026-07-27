package com.student.studentmanagement.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

// Used to read the properties from application.properties file and take into the class variables
@Component
@ConfigurationProperties(prefix = "student")
public class StudentProperties {

    private String name;
    private int age;
    private String city;
    private String department;

    // Using getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

}

/*
 * package com.student.studentmanagement.component;
 * 
 * import org.springframework.beans.factory.annotation.Value;
 * import org.springframework.stereotype.Component;
 * 
 * @Component
 * public class MessageComponent {
 * 
 * @Value("${company.name}")
 * private String companyName;
 * 
 * @Value("${company.location}")
 * private String location;
 * 
 * public String getMessage() {
 * 
 * return "Welcome to "
 * + companyName
 * + " (" + location + ")";
 * 
 * }
 * 
 * }
 */