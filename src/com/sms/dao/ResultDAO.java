package com.sms.dao;

import com.sms.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ResultDAO {

    public boolean addResult(String rollNo, String subject, double marks) {
        try {
            Connection con = DBConnection.getConnection();

            String grade;
            if (marks >= 90) grade = "A+";
            else if (marks >= 75) grade = "A";
            else if (marks >= 60) grade = "B";
            else if (marks >= 40) grade = "C";
            else grade = "F";

            String query = "INSERT INTO results(roll_no, subject, marks, grade) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, rollNo);
            ps.setString(2, subject);
            ps.setDouble(3, marks);
            ps.setString(4, grade);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
