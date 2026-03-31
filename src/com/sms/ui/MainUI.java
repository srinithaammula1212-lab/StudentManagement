package com.sms.ui;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainUI extends JFrame {

    private JTextField nameField, rollField, deptField, marksField;
    private JButton addButton, viewButton, searchButton,
            deleteButton, updateButton, attendanceButton, resultButton;

    public MainUI() {
        setTitle("Student Management System Dashboard");
        setSize(950, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("STUDENT MANAGEMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        mainPanel.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 15, 15));
        formPanel.setBorder(BorderFactory.createTitledBorder("Student Details"));

        formPanel.add(new JLabel("Name"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Roll No"));
        rollField = new JTextField();
        formPanel.add(rollField);

        formPanel.add(new JLabel("Department"));
        deptField = new JTextField();
        formPanel.add(deptField);

        formPanel.add(new JLabel("Marks"));
        marksField = new JTextField();
        formPanel.add(marksField);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(3, 3, 15, 15));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Operations"));

        addButton = new JButton("Add Student");
        viewButton = new JButton("View Students");
        searchButton = new JButton("Search");
        deleteButton = new JButton("Delete");
        updateButton = new JButton("Update Marks");
        attendanceButton = new JButton("Attendance");
        resultButton = new JButton("Result Module");

        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(attendanceButton);
        buttonPanel.add(resultButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);

        addButton.addActionListener(e -> addStudent());
        viewButton.addActionListener(e -> new StudentTableUI());
        searchButton.addActionListener(e -> searchStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        updateButton.addActionListener(e -> updateMarks());
        attendanceButton.addActionListener(e -> new AttendanceUI());
        resultButton.addActionListener(e -> new ResultUI());

        setVisible(true);
    }

    private void addStudent() {
        try {
            Student student = new Student(
                    nameField.getText(),
                    rollField.getText(),
                    deptField.getText(),
                    Double.parseDouble(marksField.getText())
            );

            StudentDAO dao = new StudentDAO();

            if (dao.addStudent(student)) {
                JOptionPane.showMessageDialog(this, "Student Added Successfully");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to Add Student");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Data");
        }
    }

    private void searchStudent() {
        String rollNo = rollField.getText().trim();

        if (rollNo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Roll No");
            return;
        }

        StudentDAO dao = new StudentDAO();
        Student student = dao.searchStudent(rollNo);

        if (student != null) {
            nameField.setText(student.getName());
            deptField.setText(student.getDepartment());
            marksField.setText(String.valueOf(student.getMarks()));
            JOptionPane.showMessageDialog(this, "Student Found");
        } else {
            JOptionPane.showMessageDialog(this, "Student Not Found");
        }
    }

    private void updateMarks() {
        try {
            String rollNo = rollField.getText().trim();

            if (rollNo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter Roll No");
                return;
            }

            double marks = Double.parseDouble(marksField.getText());

            StudentDAO dao = new StudentDAO();

            if (dao.updateMarks(rollNo, marks)) {
                JOptionPane.showMessageDialog(this, "Marks Updated Successfully");
            } else {
                JOptionPane.showMessageDialog(this, "Student Not Found");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enter valid marks");
        }
    }

    private void deleteStudent() {
        String rollNo = rollField.getText().trim();

        if (rollNo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Roll No");
            return;
        }

        StudentDAO dao = new StudentDAO();

        if (dao.deleteStudent(rollNo)) {
            JOptionPane.showMessageDialog(this, "Student Deleted Successfully");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Student Not Found");
        }
    }

    private void clearFields() {
        nameField.setText("");
        rollField.setText("");
        deptField.setText("");
        marksField.setText("");
    }
}