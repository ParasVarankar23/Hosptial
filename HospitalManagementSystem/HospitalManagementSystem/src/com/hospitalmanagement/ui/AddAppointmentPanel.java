package com.hospitalmanagement.ui;

import com.hospitalmanagement.database.DatabaseConnection;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class AddAppointmentPanel extends JPanel {
    private final JPanel parentPanel;
    private final CardLayout cardLayout;
    private JComboBox<String> patientDropdown;
    private JComboBox<String> doctorDropdown;
    private JTextField dateField;
    private JTextField timeField;
    private JTextField descriptionField;
    private ArrayList<String> patientIds;
    private ArrayList<String> doctorIds;

    public AddAppointmentPanel(JPanel parentPanel, CardLayout cardLayout) {
        this.parentPanel = parentPanel;
        this.cardLayout = cardLayout;
        initializeUI();
        loadPatientData();
        loadDoctorData();
    }

    private void initializeUI() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Padding around components

        // Define custom colors and fonts
        Color primaryColor = new Color(30, 136, 229); // Primary blue
        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);

        // Patient Label
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel patientLabel = new JLabel("Patient:");
        patientLabel.setFont(labelFont);
        add(patientLabel, gbc);

        // Patient Dropdown
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        patientDropdown = new JComboBox<>();
        add(patientDropdown, gbc);

        // Doctor Label
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel doctorLabel = new JLabel("Doctor:");
        doctorLabel.setFont(labelFont);
        add(doctorLabel, gbc);

        // Doctor Dropdown
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        doctorDropdown = new JComboBox<>();
        add(doctorDropdown, gbc);

        // Date Label
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        dateLabel.setFont(labelFont);
        add(dateLabel, gbc);

        // Date Field
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.WEST;
        dateField = new JTextField(15);
        add(dateField, gbc);

        // Time Label
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel timeLabel = new JLabel("Time (HH:MM):");
        timeLabel.setFont(labelFont);
        add(timeLabel, gbc);

        // Time Field
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.WEST;
        timeField = new JTextField(15);
        add(timeField, gbc);

        // Description Label
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel descriptionLabel = new JLabel("Description:");
        descriptionLabel.setFont(labelFont);
        add(descriptionLabel, gbc);

        // Description Field
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.WEST;
        descriptionField = new JTextField(15);
        add(descriptionField, gbc);

        // Add Button
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton addButton = new JButton("Add Appointment");
        addButton.setFont(labelFont);
        addButton.setBackground(primaryColor);
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addAppointment();
            }
        });
        add(addButton, gbc);

        // Cancel Button
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setFont(labelFont);
        cancelButton.setBackground(primaryColor);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(parentPanel, "Admin Panel");
            }
        });
        add(cancelButton, gbc);

        // Refresh Button
        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setFont(labelFont);
        refreshButton.setBackground(primaryColor);
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadPatientData();
                loadDoctorData();
            }
        });
        add(refreshButton, gbc);
    }

    private void loadPatientData() {
        String query = "SELECT ID, NAME FROM PATIENTS";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            patientIds = new ArrayList<>();
            patientDropdown.removeAllItems();
            while (resultSet.next()) {
                String id = resultSet.getString("ID");
                String name = resultSet.getString("NAME");
                patientIds.add(id);
                patientDropdown.addItem(id + " - " + name);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading patient data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadDoctorData() {
        String query = "SELECT ID, NAME FROM DOCTORS";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            doctorIds = new ArrayList<>();
            doctorDropdown.removeAllItems();
            while (resultSet.next()) {
                String id = resultSet.getString("ID");
                String name = resultSet.getString("NAME");
                doctorIds.add(id);
                doctorDropdown.addItem(id + " - " + name);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading doctor data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addAppointment() {
        String selectedPatient = (String) patientDropdown.getSelectedItem();
        String selectedDoctor = (String) doctorDropdown.getSelectedItem();
        String patientId = selectedPatient != null ? patientIds.get(patientDropdown.getSelectedIndex()) : null;
        String doctorId = selectedDoctor != null ? doctorIds.get(doctorDropdown.getSelectedIndex()) : null;
        String date = dateField.getText();
        String time = timeField.getText();
        String description = descriptionField.getText();

        String insertSQL = "INSERT INTO APPOINTMENTS (PATIENT_ID, DOCTOR_ID, DATE, TIME, DESCRIPTION) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(insertSQL)) {

            preparedStatement.setString(1, patientId);
            preparedStatement.setString(2, doctorId);
            preparedStatement.setString(3, date);
            preparedStatement.setString(4, time);
            preparedStatement.setString(5, description);
            preparedStatement.executeUpdate();

            JOptionPane.showMessageDialog(this, "Appointment added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

            // Clear fields
            patientDropdown.setSelectedIndex(-1);
            doctorDropdown.setSelectedIndex(-1);
            dateField.setText("");
            timeField.setText("");
            descriptionField.setText("");

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error adding appointment: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
