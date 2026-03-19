package com.college.dao;

import com.college.model.Application;
import com.college.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ApplicationDAO {

    public void applyCourse(Application app) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO applications(student_id,course_id,status) VALUES(?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, app.getStudentId());
            ps.setInt(2, app.getCourseId());
            ps.setString(3, app.getStatus());

            ps.executeUpdate();

            System.out.println("Application Submitted");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}