package com.sms.ui;

import com.sms.dao.AttendanceDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AttendanceUI extends JFrame {

    private JTextField rollField;
    private JComboBox<String> statusBox;
    private JButton markButton, viewButton;

    public AttendanceUI() {
        setTitle("Attendance Management");
        setSize(500, 300);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ✅ Header
        JLabel title = new JLabel("ATTENDANCE MANAGEMENT", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        mainPanel.add(title, BorderLayout.NORTH);

        // ✅ Form Panel
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 15, 15));
        formPanel.setBorder(BorderFactory.createTitledBorder("Attendance Details"));

        formPanel.add(new JLabel("Roll No"));
        rollField = new JTextField();
        formPanel.add(rollField);

        formPanel.add(new JLabel("Status"));
        statusBox = new JComboBox<>(new String[]{"Present", "Absent"});
        formPanel.add(statusBox);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // ✅ Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 15, 15));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Operations"));

        markButton = new JButton("Mark Attendance");
        viewButton = new JButton("View Attendance");

        buttonPanel.add(markButton);
        buttonPanel.add(viewButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // ✅ Actions
        markButton.addActionListener(e -> markAttendance());
        viewButton.addActionListener(e -> new AttendanceTableUI());

        setVisible(true);
    }

    private void markAttendance() {
        String rollNo = rollField.getText().trim();
        String status = (String) statusBox.getSelectedItem();

        if (rollNo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Roll No");
            return;
        }

        AttendanceDAO dao = new AttendanceDAO();

        if (dao.markAttendance(rollNo, status)) {
            JOptionPane.showMessageDialog(this, "Attendance Marked Successfully");
            rollField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to Mark Attendance");
        }
    }
}