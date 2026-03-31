package com.sms.ui;

import javax.swing.*;
import java.awt.*;

public class DashboardUI extends JFrame {

    JButton addBtn, viewBtn, searchBtn, updateBtn, deleteBtn, exitBtn;

    public DashboardUI() {
        setTitle("Student Management Dashboard");
        setSize(600, 400);
        setLayout(new GridLayout(3, 2, 15, 15));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ✅ Create buttons
        addBtn = new JButton("Add Student");
        viewBtn = new JButton("View Students");
        searchBtn = new JButton("Search Student");
        updateBtn = new JButton("Update Student");
        deleteBtn = new JButton("Delete Student");
        exitBtn = new JButton("Exit");

        // ✅ Add buttons to frame
        add(addBtn);
        add(viewBtn);
        add(searchBtn);
        add(updateBtn);
        add(deleteBtn);
        add(exitBtn);

        // ✅ Button actions
        addBtn.addActionListener(e -> new MainUI());

        viewBtn.addActionListener(e -> new StudentTableUI());

        searchBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Search feature coming next"));

        updateBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Update feature coming next"));

        deleteBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Delete feature coming next"));

        exitBtn.addActionListener(e -> System.exit(0));

        setVisible(true);
    }
}