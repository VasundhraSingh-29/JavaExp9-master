package com.example.di;

public class StudentDI {
    private final Course course;

    public StudentDI(Course course) {
        this.course = course;
    }

    public String display() {
        return "Student is studying: " + course.getCourseName();
    }
}
