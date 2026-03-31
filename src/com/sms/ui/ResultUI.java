package com.sms.ui;

import com.sms.dao.ResultDAO;

import javax.swing.*;
import java.awt.*;

public class ResultUI extends JFrame {

    JTextField rollField, subjectField, marksField;
    JButton saveButton;

    public ResultUI() {
        setTitle("Result & Grade Generator");
        setSize(450, 250);
        setLayout(new GridLayout(4, 2, 10, 10));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new JLabel("Roll No"));
        rollField = new JTextField();
        add(rollField);

        add(new JLabel("Subject"));
        subjectField = new JTextField();
        add(subjectField);

        add(new JLabel("Marks"));
        marksField = new JTextField();
        add(marksField);

        saveButton = new JButton("Save Result");
        add(saveButton);

        saveButton.addActionListener(e -> saveResult());

        setVisible(true);
    }

    private void saveResult() {
        try {
            String rollNo = rollField.getText();
            String subject = subjectField.getText();
            double marks = Double.parseDouble(marksField.getText());

            ResultDAO dao = new ResultDAO();

            if (dao.addResult(rollNo, subject, marks)) {
                JOptionPane.showMessageDialog(this, "Result Saved with Grade");
                rollField.setText("");
                subjectField.setText("");
                marksField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Failed");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Marks");
        }
    }
}
