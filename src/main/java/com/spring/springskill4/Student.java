package com.spring.springskill4;

public class Student {

    private int studentId;
    private String name;
    private String course;
    private int year;

    // Constructor Injection
    public Student(int studentId, String name, 
                   String course, int year) {
        this.studentId = studentId;
        this.name      = name;
        this.course    = course;
        this.year      = year;
    }

    // Default constructor for Setter Injection
    public Student() {}

    // Setters
    public void setStudentId(int studentId) { 
        this.studentId = studentId; 
    }
    public void setName(String name) { 
        this.name = name; 
    }
    public void setCourse(String course) { 
        this.course = course; 
    }
    public void setYear(int year) { 
        this.year = year; 
    }

    // Getters
    public int    getStudentId() { return studentId; }
    public String getName()      { return name; }
    public String getCourse()    { return course; }
    public int    getYear()      { return year; }

    @Override
    public String toString() {
        return "\nStudent {"
             + "\n  Student ID = " + studentId
             + "\n  Name       = " + name
             + "\n  Course     = " + course
             + "\n  Year       = " + year
             + "\n}";
    }
}