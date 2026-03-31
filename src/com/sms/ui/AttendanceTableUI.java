package com.sms.ui;

import com.sms.db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.ResultSet;

public class AttendanceTableUI extends JFrame {

    JTable table;
    DefaultTableModel model;

    public AttendanceTableUI() {
        setTitle("Attendance Records");
        setSize(600, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(
                new String[]{"ID", "Roll No", "Date", "Status"}, 0
        );

        table = new JTable(model);
        add(new JScrollPane(table));

        loadAttendance();
        setVisible(true);
    }

    private void loadAttendance() {
        try {
            Connection con = DBConnection.getConnection();

            ResultSet rs = con.createStatement()
                    .executeQuery("SELECT * FROM attendance");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("roll_no"),
                        rs.getDate("attendance_date"),
                        rs.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}