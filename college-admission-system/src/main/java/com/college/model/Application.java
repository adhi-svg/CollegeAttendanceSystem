package com.college.model;

public class Application {

    private int studentId;
    private int courseId;
    private String status;

    public Application(int studentId, int courseId, String status) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.status = status;
    }

    public int getStudentId() { return studentId; }
    public int getCourseId() { return courseId; }
    public String getStatus() { return status; }
}