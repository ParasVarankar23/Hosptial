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

public class AddPatientPanel extends JPanel {
    private final JPanel parentPanel;
    private final CardLayout cardLayout;
    private JTextField nameField, dobField, addressField, phoneField, emailField, cityField, genderField, bloodGroupField, ageField;

    public AddPatientPanel(JPanel parentPanel, CardLayout cardLayout) {
        this.parentPanel = parentPanel;
        this.cardLayout = cardLayout;
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new GridLayout(0, 2, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Create and add form fields
        nameField = addFormField("Name");
        dobField = addFormField("Date of Birth");
        addressField = addFormField("Address");
        phoneField = addFormField("Phone");
        emailField = addFormField("Email");
        cityField = addFormField("City");
        genderField = addFormField("Gender");
        bloodGroupField = addFormField("Blood Group");
        ageField = addFormField("Age");

        // Add buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton addButton = new JButton("Add Patient");
        styleButton(addButton);
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addPatient();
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

    private void addPatient() {
        String name = nameField.getText();
        String dob = dobField.getText();
        String address = addressField.getText();
        String phone = phoneField.getText();
        String email = emailField.getText();
        String city = cityField.getText();
        String gender = genderField.getText();
        String bloodGroup = bloodGroupField.getText();
        String age = ageField.getText();

        // Date format
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        java.sql.Date sqlDob = null;
        try {
            java.util.Date parsedDate = dateFormat.parse(dob);
            sqlDob = new java.sql.Date(parsedDate.getTime());
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "Invalid date format. Please use YYYY-MM-DD.", "Error", JOptionPane.ERROR_MESSAGE);
            return; // Exit the method if the date is invalid
        }

        String insertSQL = "INSERT INTO PATIENTS (NAME, Date_Of_Birth, ADDRESS, PHONE, EMAIL, CITY, GENDER, BLOOD_GROUP, AGE) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(insertSQL)) {

            preparedStatement.setString(1, name);
            preparedStatement.setDate(2, sqlDob);  // Set the correctly formatted date here
            preparedStatement.setString(3, address);
            preparedStatement.setString(4, phone);
            preparedStatement.setString(5, email);
            preparedStatement.setString(6, city);
            preparedStatement.setString(7, gender);
            preparedStatement.setString(8, bloodGroup);
            preparedStatement.setInt(9, Integer.parseInt(age));

            preparedStatement.executeUpdate();
            JOptionPane.showMessageDialog(this, "Patient added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error adding patient: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
