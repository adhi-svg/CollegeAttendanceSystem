package com.college.dao;

import com.college.model.Course;
import com.college.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CourseDAO {

    public void addCourse(Course course) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO courses(course_name,seats) VALUES(?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, course.getCourseName());
            ps.setInt(2, course.getSeats());

            ps.executeUpdate();

            System.out.println("Course Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}