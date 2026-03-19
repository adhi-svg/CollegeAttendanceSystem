package com.college.dao;

import com.college.model.Student;
import com.college.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentDAO {

    public void addStudent(Student student) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO students(name,email,phone) VALUES(?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPhone());

            ps.executeUpdate();

            System.out.println("Student Registered Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}