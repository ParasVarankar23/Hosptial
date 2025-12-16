package com.hospitalmanagement.ui;

import com.hospitalmanagement.database.DatabaseConnection;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.sql.Date;

public class AddReceptionistPanel extends JPanel {
    private final JPanel parentPanel;
    private final CardLayout cardLayout;
    private JTextField fullNameField, employeeIdField, dobField, addressField, phoneField, emailField;
    private JTextField dateOfJoiningField, shiftTimingField, genderField;

    public AddReceptionistPanel(JPanel parentPanel, CardLayout cardLayout) {
        this.parentPanel = parentPanel;
        this.cardLayout = cardLayout;
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new GridLayout(0, 2, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Create and add form fields
        fullNameField = addFormField("Full Name");
        employeeIdField = addFormField("Employee ID");
        dobField = addFormField("Date of Birth (YYYY-MM-DD)");
        addressField = addFormField("Address");
        phoneField = addFormField("Phone Number");
        emailField = addFormField("Email");
        dateOfJoiningField = addFormField("Date of Joining (YYYY-MM-DD)");
        shiftTimingField = addFormField("Shift Timing");
        genderField = addFormField("Gender");

        // Add buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton addButton = new JButton("Add Receptionist");
        styleButton(addButton);
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addReceptionist();
            }
        });
        buttonPanel.add(addButton);

        JButton cancelButton = new JButton("Cancel");
        styleButton(cancelButton);
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(parentPanel, "Admin Panel");
            }
        });
        buttonPanel.add(cancelButton);

        add(buttonPanel);
    }

    private JTextField addFormField(String label) {
        JLabel jLabel = new JLabel(label + ": ");
        JTextField textField = new JTextField(20);
        add(jLabel);
        add(textField);
        return textField;
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(new Color(30, 136, 229));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void addReceptionist() {
        String fullName = fullNameField.getText();
        String employeeId = employeeIdField.getText();
        String dob = dobField.getText();
        String address = addressField.getText();
        String phone = phoneField.getText();
        String email = emailField.getText();
        String dateOfJoining = dateOfJoiningField.getText();
        String shiftTiming = shiftTimingField.getText();
        String gender = genderField.getText();

        // Date format
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        java.sql.Date sqlDob = null;
        java.sql.Date sqlDateOfJoining = null;
        try {
            java.util.Date parsedDob = dateFormat.parse(dob);
            sqlDob = new java.sql.Date(parsedDob.getTime());

            java.util.Date parsedDateOfJoining = dateFormat.parse(dateOfJoining);
            sqlDateOfJoining = new java.sql.Date(parsedDateOfJoining.getTime());
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "Invalid date format. Please use YYYY-MM-DD.", "Error", JOptionPane.ERROR_MESSAGE);
            return; // Exit the method if the date is invalid
        }

        String insertSQL = "INSERT INTO RECEPTIONISTS (FULL_NAME, EMPLOYEE_ID, DATE_OF_BIRTH, ADDRESS, PHONE, EMAIL, DATE_OF_JOINING, SHIFT_TIMING, GENDER) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(insertSQL)) {

            preparedStatement.setString(1, fullName);
            preparedStatement.setString(2, employeeId);
            preparedStatement.setDate(3, sqlDob);
            preparedStatement.setString(4, address);
            preparedStatement.setString(5, phone);
            preparedStatement.setString(6, email);
            preparedStatement.setDate(7, sqlDateOfJoining);
            preparedStatement.setString(8, shiftTiming);
            preparedStatement.setString(9, gender);

            preparedStatement.executeUpdate();
            JOptionPane.showMessageDialog(this, "Receptionist added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error adding receptionist: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
