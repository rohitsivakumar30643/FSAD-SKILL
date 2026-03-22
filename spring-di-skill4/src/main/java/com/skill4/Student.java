package com.skill4;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;

@Component("studentAnnotation")
public class Student {
    @Value("102") private int studentId;
    @Value("Jane Doe") private String name;
    @Value("Data Science") private String course;
    @Value("2026") private String year;

    // 1. No-arg constructor (Required for @Component / Annotation scanning)
    public Student() {}

    // 2. All-arg constructor (Required for XML <constructor-arg>)
    public Student(int studentId, String name, String course, String year) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Student [ID=" + studentId + ", Name=" + name + ", Course=" + course + ", Year=" + year + "]";
    }
}