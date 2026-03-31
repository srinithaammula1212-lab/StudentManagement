package com.sms.dao;

import com.sms.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AttendanceDAO {

    public boolean markAttendance(String rollNo, String status) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO attendance(roll_no, attendance_date, status) VALUES (?, CURDATE(), ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, rollNo);
            ps.setString(2, status);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}