package com.hospitalmanagement.ui;

import com.hospitalmanagement.database.DatabaseConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewReceptionistPanel extends JPanel {
    private final JPanel parentPanel;
    private final CardLayout cardLayout;
    private JTable receptionistTable;
    private DefaultTableModel tableModel;

    // Fields for editing receptionist details
    private JTextField fullNameField;
    private JTextField employeeIdField;
    private JTextField dobField;
    private JTextField addressField;
    private JTextField phoneField;
    private JTextField emailField;
    private JTextField dateOfJoiningField;
    private JTextField shiftTimingField;
    private JTextField genderField;

    public ViewReceptionistPanel(JPanel parentPanel, CardLayout cardLayout) {
        this.parentPanel = parentPanel;
        this.cardLayout = cardLayout;
        initializeUI();
        loadReceptionistData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());

        // Define custom colors and fonts
        Color headerColor = new Color(30, 136, 229); // Primary blue
        Font headerFont = new Font("Segoe UI", Font.BOLD, 16);

        // Create table model with receptionist-specific column names
        String[] columnNames = {
            "Full Name", "Employee ID", "Date of Birth", "Address", "Phone", "Email", "Date of Joining", "Shift Timing", "Gender"
        };
        tableModel = new DefaultTableModel(columnNames, 0);
        receptionistTable = new JTable(tableModel);
        receptionistTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        receptionistTable.setRowHeight(30);

        // Create table header with custom color
        JTableHeader header = receptionistTable.getTableHeader();
        header.setBackground(headerColor);
        header.setForeground(Color.WHITE);
        header.setFont(headerFont);

        // Adjust column widths and disable auto-resizing to allow scrolling
        receptionistTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);  // Disable auto-resize
        adjustColumnWidths();

        // Add table to scroll pane with vertical and horizontal scrolling
        JScrollPane scrollPane = new JScrollPane(receptionistTable, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        // Add components to panel
        add(scrollPane, BorderLayout.CENTER);

        // Add buttons for "Show Data", "Remove Selected", "Cancel", "Edit", and "Refresh"
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT)); // Right-align the buttons

        JButton showDataButton = new JButton("Show Data");
        styleButton(showDataButton);
        showDataButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showSelectedRowData();
            }
        });
        buttonPanel.add(showDataButton);

        JButton editButton = new JButton("Edit");
        styleButton(editButton);
        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editSelectedRowData();
            }
        });
        buttonPanel.add(editButton);

        JButton removeButton = new JButton("Remove Selected");
        styleButton(removeButton);
        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeSelectedRow();
            }
        });
        buttonPanel.add(removeButton);

        JButton refreshButton = new JButton("Refresh");
        styleButton(refreshButton);
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadReceptionistData();
            }
        });
        buttonPanel.add(refreshButton);

        JButton cancelButton = new JButton("Cancel");
        styleButton(cancelButton);
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(parentPanel, "Admin Panel");
            }
        });
        buttonPanel.add(cancelButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void styleButton(JButton button) {
        // Custom styling for the button
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(new Color(30, 136, 229));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void adjustColumnWidths() {
        // Adjust the column widths as needed
        for (int i = 0; i < receptionistTable.getColumnModel().getColumnCount(); i++) {
            receptionistTable.getColumnModel().getColumn(i).setPreferredWidth(150);
        }
    }

    private void loadReceptionistData() {
        String query = "SELECT FULL_NAME, EMPLOYEE_ID, DATE_OF_BIRTH, ADDRESS, PHONE, EMAIL, DATE_OF_JOINING, SHIFT_TIMING, GENDER FROM RECEPTIONISTS";
        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            tableModel.setRowCount(0); // Clear existing data

            while (resultSet.next()) {
                Object[] row = new Object[9];
                for (int i = 1; i <= 9; i++) {
                    row[i - 1] = resultSet.getObject(i);
                }
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading receptionist data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showSelectedRowData() {
        int selectedRow = receptionistTable.getSelectedRow();
        if (selectedRow >= 0) {
            String name = receptionistTable.getValueAt(selectedRow, 0).toString();
            String empId = receptionistTable.getValueAt(selectedRow, 1).toString();
            JOptionPane.showMessageDialog(this, "Name: " + name + "\nEmployee ID: " + empId, "Receptionist Details", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No row selected", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editSelectedRowData() {
        int selectedRow = receptionistTable.getSelectedRow();
        if (selectedRow >= 0) {
            // Create a panel for editing
            JPanel editPanel = new JPanel(new GridLayout(10, 2));
            fullNameField = new JTextField(receptionistTable.getValueAt(selectedRow, 0).toString());
            employeeIdField = new JTextField(receptionistTable.getValueAt(selectedRow, 1).toString());
            employeeIdField.setEditable(false); // Employee ID should not be editable
            dobField = new JTextField(receptionistTable.getValueAt(selectedRow, 2).toString());
            addressField = new JTextField(receptionistTable.getValueAt(selectedRow, 3).toString());
            phoneField = new JTextField(receptionistTable.getValueAt(selectedRow, 4).toString());
            emailField = new JTextField(receptionistTable.getValueAt(selectedRow, 5).toString());
            dateOfJoiningField = new JTextField(receptionistTable.getValueAt(selectedRow, 6).toString());
            shiftTimingField = new JTextField(receptionistTable.getValueAt(selectedRow, 7).toString());
            genderField = new JTextField(receptionistTable.getValueAt(selectedRow, 8).toString());

            // Add components to the panel
            editPanel.add(new JLabel("Full Name:"));
            editPanel.add(fullNameField);
            editPanel.add(new JLabel("Employee ID:"));
            editPanel.add(employeeIdField);
            editPanel.add(new JLabel("Date of Birth:"));
            editPanel.add(dobField);
            editPanel.add(new JLabel("Address:"));
            editPanel.add(addressField);
            editPanel.add(new JLabel("Phone:"));
            editPanel.add(phoneField);
            editPanel.add(new JLabel("Email:"));
            editPanel.add(emailField);
            editPanel.add(new JLabel("Date of Joining:"));
            editPanel.add(dateOfJoiningField);
            editPanel.add(new JLabel("Shift Timing:"));
            editPanel.add(shiftTimingField);
            editPanel.add(new JLabel("Gender:"));
            editPanel.add(genderField);

            int result = JOptionPane.showConfirmDialog(this, editPanel, "Edit Receptionist Details", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                // Update the receptionist details in the database
                String empId = employeeIdField.getText();
                String updateSQL = "UPDATE RECEPTIONISTS SET FULL_NAME = ?, DATE_OF_BIRTH = ?, ADDRESS = ?, PHONE = ?, EMAIL = ?, DATE_OF_JOINING = ?, SHIFT_TIMING = ?, GENDER = ? WHERE EMPLOYEE_ID = ?";
                try (Connection connection = DatabaseConnection.getConnection();
                     PreparedStatement preparedStatement = connection.prepareStatement(updateSQL)) {
                    preparedStatement.setString(1, fullNameField.getText());
                    preparedStatement.setString(2, dobField.getText());
                    preparedStatement.setString(3, addressField.getText());
                    preparedStatement.setString(4, phoneField.getText());
                    preparedStatement.setString(5, emailField.getText());
                    preparedStatement.setString(6, dateOfJoiningField.getText());
                    preparedStatement.setString(7, shiftTimingField.getText());
                    preparedStatement.setString(8, genderField.getText());
                    preparedStatement.setString(9, empId);
                    preparedStatement.executeUpdate();

                    // Refresh table data
                    loadReceptionistData();
                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error updating receptionist data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "No row selected", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removeSelectedRow() {
        int selectedRow = receptionistTable.getSelectedRow();
        if (selectedRow >= 0) {
            int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to remove this receptionist?", "Confirm Remove", JOptionPane.YES_NO_OPTION);
            if (confirmation == JOptionPane.YES_OPTION) {
                String empId = receptionistTable.getValueAt(selectedRow, 1).toString();
                String deleteSQL = "DELETE FROM RECEPTIONISTS WHERE EMPLOYEE_ID = ?";
                try (Connection connection = DatabaseConnection.getConnection();
                     PreparedStatement preparedStatement = connection.prepareStatement(deleteSQL)) {
                    preparedStatement.setString(1, empId);
                    preparedStatement.executeUpdate();

                    // Refresh table data
                    loadReceptionistData();
                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error removing receptionist data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "No row selected", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
