package com.sms.dao;

import com.sms.db.DBConnection;
import com.sms.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    public boolean addStudent(Student student) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students(name, roll_no, department, marks) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, student.getName());
            ps.setString(2, student.getRollNo());
            ps.setString(3, student.getDepartment());
            ps.setDouble(4, student.getMarks());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Student searchStudent(String rollNo) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students WHERE roll_no = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, rollNo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Student(
                        rs.getString("name"),
                        rs.getString("roll_no"),
                        rs.getString("department"),
                        rs.getDouble("marks")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean updateMarks(String rollNo, double marks) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE students SET marks = ? WHERE roll_no = ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, marks);
            ps.setString(2, rollNo);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteStudent(String rollNo) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM students WHERE roll_no = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, rollNo);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}