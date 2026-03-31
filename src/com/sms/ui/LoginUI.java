package com.sms.ui;

import com.sms.dao.LoginDAO;

import javax.swing.*;
import java.awt.*;

public class LoginUI extends JFrame {

    JTextField userField;
    JPasswordField passField;
    JButton loginButton;

    public LoginUI() {
        setTitle("Login");
        setSize(400, 200);
        setLayout(new GridLayout(3, 2, 10, 10));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new JLabel("Username"));
        userField = new JTextField();
        add(userField);

        add(new JLabel("Password"));
        passField = new JPasswordField();
        add(passField);

        loginButton = new JButton("Login");
        add(loginButton);

        loginButton.addActionListener(e -> login());

        setVisible(true);
    }

    private void login() {
        String username = userField.getText();
        String password = new String(passField.getPassword());

        LoginDAO dao = new LoginDAO();

        if (dao.validateLogin(username, password)) {
            JOptionPane.showMessageDialog(this, "Login Successful");
            dispose();
            new MainUI();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Credentials");
        }
    }
}