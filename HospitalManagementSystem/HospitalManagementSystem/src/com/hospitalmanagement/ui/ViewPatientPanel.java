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

public class ViewPatientPanel extends JPanel {
    private final JPanel parentPanel;
    private final CardLayout cardLayout;
    private JTable patientTable;
    private DefaultTableModel tableModel;

    public ViewPatientPanel(JPanel parentPanel, CardLayout cardLayout) {
        this.parentPanel = parentPanel;
        this.cardLayout = cardLayout;
        initializeUI();
        loadPatientData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());

        // Define custom colors and fonts
        Color headerColor = new Color(30, 136, 229); // Primary blue
        Font headerFont = new Font("Segoe UI", Font.BOLD, 16);

        // Create table model with patient-specific column names
        String[] columnNames = {
            "Name", "Date of Birth", "Address", "Phone", "Email", "City", "Gender", "Blood Group", "Age"
        };
        tableModel = new DefaultTableModel(columnNames, 0);
        patientTable = new JTable(tableModel);
        patientTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        patientTable.setRowHeight(30);

        // Create table header with custom color
        JTableHeader header = patientTable.getTableHeader();
        header.setBackground(headerColor);
        header.setForeground(Color.WHITE);
        header.setFont(headerFont);

        // Adjust column widths and disable auto-resizing to allow scrolling
        patientTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);  // Disable auto-resize
        adjustColumnWidths();

        // Add table to scroll pane with vertical and horizontal scrolling
        JScrollPane scrollPane = new JScrollPane(patientTable, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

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
                loadPatientData();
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
        for (int i = 0; i < patientTable.getColumnModel().getColumnCount(); i++) {
            patientTable.getColumnModel().getColumn(i).setPreferredWidth(150);
        }
    }

    private void loadPatientData() {
        String query = "SELECT Name, Date_of_Birth, Address, Phone, Email, City, Gender, Blood_Group, Age FROM PATIENTS";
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
            JOptionPane.showMessageDialog(this, "Error loading patient data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showSelectedRowData() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow >= 0) {
            String name = patientTable.getValueAt(selectedRow, 0).toString();
            String dob = patientTable.getValueAt(selectedRow, 1).toString();
            String phone = patientTable.getValueAt(selectedRow, 3).toString();
            JOptionPane.showMessageDialog(this, "Name: " + name + "\nDOB: " + dob + "\nPhone: " + phone, "Patient Details", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No row selected", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editSelectedRowData() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow >= 0) {
            String name = patientTable.getValueAt(selectedRow, 0).toString();
            // Open an edit panel or dialog to edit patient details
            JOptionPane.showMessageDialog(this, "Editing Patient: " + name, "Edit Patient", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No row selected", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removeSelectedRow() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow >= 0) {
            String name = patientTable.getValueAt(selectedRow, 0).toString();
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to remove patient: " + name + "?", "Confirm Removal", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String deleteSQL = "DELETE FROM PATIENTS WHERE Name = ?";
                try (Connection connection = DatabaseConnection.getConnection();
                     PreparedStatement preparedStatement = connection.prepareStatement(deleteSQL)) {

                    preparedStatement.setString(1, name);
                    preparedStatement.executeUpdate();
                    tableModel.removeRow(selectedRow);
                    JOptionPane.showMessageDialog(this, "Patient removed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error removing patient: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "No row selected", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
