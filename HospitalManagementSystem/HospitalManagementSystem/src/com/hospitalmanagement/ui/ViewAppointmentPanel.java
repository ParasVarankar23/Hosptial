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

public class ViewAppointmentPanel extends JPanel {
    private final JPanel parentPanel;
    private final CardLayout cardLayout;
    private JTable appointmentTable;
    private DefaultTableModel tableModel;

    public ViewAppointmentPanel(JPanel parentPanel, CardLayout cardLayout) {
        this.parentPanel = parentPanel;
        this.cardLayout = cardLayout;
        initializeUI();
        loadAppointmentData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());

        // Define custom colors and fonts
        Color headerColor = new Color(30, 136, 229); // Primary blue
        Font headerFont = new Font("Segoe UI", Font.BOLD, 16);

        // Create table model with appointment-specific column names
        String[] columnNames = {
            "Patient ID", "Doctor ID", "Date", "Time", "Description"
        };
        tableModel = new DefaultTableModel(columnNames, 0);
        appointmentTable = new JTable(tableModel);
        appointmentTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        appointmentTable.setRowHeight(30);

        // Create table header with custom color
        JTableHeader header = appointmentTable.getTableHeader();
        header.setBackground(headerColor);
        header.setForeground(Color.WHITE);
        header.setFont(headerFont);

        // Adjust column widths and disable auto-resizing to allow scrolling
        appointmentTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);  // Disable auto-resize
        adjustColumnWidths();

        // Add table to scroll pane with vertical and horizontal scrolling
        JScrollPane scrollPane = new JScrollPane(appointmentTable, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        // Add components to panel
        add(scrollPane, BorderLayout.CENTER);

        // Add buttons for "Remove Selected", "Cancel", and "Refresh"
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT)); // Right-align the buttons

        JButton removeButton = new JButton("Remove Selected");
        removeButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        removeButton.setBackground(new Color(30, 136, 229));
        removeButton.setForeground(Color.WHITE);
        removeButton.setFocusPainted(false);
        removeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeSelectedRow();
            }
        });
        buttonPanel.add(removeButton);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        refreshButton.setBackground(new Color(30, 136, 229));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadAppointmentData();
            }
        });
        buttonPanel.add(refreshButton);

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        cancelButton.setBackground(new Color(30, 136, 229));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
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
        for (int i = 0; i < appointmentTable.getColumnCount(); i++) {
            appointmentTable.getColumnModel().getColumn(i).setPreferredWidth(150);
        }
    }

    private void loadAppointmentData() {
        String query = "SELECT * FROM APPOINTMENTS";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            tableModel.setRowCount(0); // Clear existing data

            while (resultSet.next()) {
                String patientId = resultSet.getString("PATIENT_ID");
                String doctorId = resultSet.getString("DOCTOR_ID");
                String date = resultSet.getString("DATE");
                String time = resultSet.getString("TIME");
                String description = resultSet.getString("DESCRIPTION");

                tableModel.addRow(new Object[]{patientId, doctorId, date, time, description});
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading appointment data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removeSelectedRow() {
        int selectedRow = appointmentTable.getSelectedRow();
        if (selectedRow >= 0) {
            int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to remove this appointment?", "Confirm Remove", JOptionPane.YES_NO_OPTION);
            if (confirmation == JOptionPane.YES_OPTION) {
                String patientId = (String) appointmentTable.getValueAt(selectedRow, 0);
                String doctorId = (String) appointmentTable.getValueAt(selectedRow, 1);
                String date = (String) appointmentTable.getValueAt(selectedRow, 2);
                String time = (String) appointmentTable.getValueAt(selectedRow, 3);

                String deleteSQL = "DELETE FROM APPOINTMENTS WHERE PATIENT_ID = ? AND DOCTOR_ID = ? AND DATE = ? AND TIME = ?";

                try (Connection connection = DatabaseConnection.getConnection();
                     PreparedStatement preparedStatement = connection.prepareStatement(deleteSQL)) {

                    preparedStatement.setString(1, patientId);
                    preparedStatement.setString(2, doctorId);
                    preparedStatement.setString(3, date);
                    preparedStatement.setString(4, time);
                    preparedStatement.executeUpdate();

                    // Refresh table data
                    loadAppointmentData();

                    JOptionPane.showMessageDialog(this, "Appointment removed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error removing appointment: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "No row selected", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
