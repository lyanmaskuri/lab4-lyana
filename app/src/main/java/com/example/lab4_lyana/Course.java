package com.example.lab4_lyana;

public class Course {

    String courseId;
    String courseName;

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public Course(String courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }

    public Course(){

    }
}
