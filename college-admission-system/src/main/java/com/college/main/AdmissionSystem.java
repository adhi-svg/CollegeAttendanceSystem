package com.college.main;

import com.college.dao.*;
import com.college.model.*;

import java.util.Scanner;

public class AdmissionSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO studentDAO = new StudentDAO();
        CourseDAO courseDAO = new CourseDAO();
        ApplicationDAO applicationDAO = new ApplicationDAO();

        while (true) {

            System.out.println("\n=== College Admission System ===");
            System.out.println("1. Register Student");
            System.out.println("2. Add Course");
            System.out.println("3. Apply for Course");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    Student student = new Student(name, email, phone);
                    studentDAO.addStudent(student);

                    break;

                case 2:

                    sc.nextLine();

                    System.out.print("Course Name: ");
                    String cname = sc.nextLine();

                    System.out.print("Seats: ");
                    int seats = sc.nextInt();

                    Course course = new Course(cname, seats);
                    courseDAO.addCourse(course);

                    break;

                case 3:

                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();

                    System.out.print("Course ID: ");
                    int cid = sc.nextInt();

                    Application app = new Application(sid, cid, "Pending");
                    applicationDAO.applyCourse(app);

                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
}