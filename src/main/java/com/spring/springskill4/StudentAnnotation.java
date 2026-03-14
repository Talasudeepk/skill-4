package com.spring.springskill4;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("studentAnnotation")
public class StudentAnnotation {

    @Value("103")
    private int studentId;

    @Value("Charlie")
    private String name;

    @Value("Artificial Intelligence")
    private String course;

    @Value("1")
    private int year;

    public int    getStudentId() { return studentId; }
    public String getName()      { return name; }
    public String getCourse()    { return course; }
    public int    getYear()      { return year; }

    @Override
    public String toString() {
        return "\nStudentAnnotation {"
             + "\n  Student ID = " + studentId
             + "\n  Name       = " + name
             + "\n  Course     = " + course
             + "\n  Year       = " + year
             + "\n}";
    }
}