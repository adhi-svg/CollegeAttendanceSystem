package com.college.model;

public class Course {

    private int courseId;
    private String courseName;
    private int seats;

    public Course(String courseName, int seats) {
        this.courseName = courseName;
        this.seats = seats;
    }

    public String getCourseName() { return courseName; }
    public int getSeats() { return seats; }
}