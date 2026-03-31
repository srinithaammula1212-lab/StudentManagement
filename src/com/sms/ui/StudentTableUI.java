package com.sms.ui;

import com.sms.db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.ResultSet;

public class StudentTableUI extends JFrame {

    JTable table;
    DefaultTableModel model;

    public StudentTableUI() {
        setTitle("View Students");
        setSize(600, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        model = new DefaultTableModel(
                new String[]{"ID", "Name", "Roll No", "Department", "Marks"}, 0
        );

        table = new JTable(model);
        add(new JScrollPane(table));

        loadStudents();
        setVisible(true);
    }

    private void loadStudents() {
        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM students");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("roll_no"),
                        rs.getString("department"),
                        rs.getDouble("marks")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}