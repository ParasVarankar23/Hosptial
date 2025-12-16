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

    public class ViewDoctorPanel extends JPanel {
        private final JPanel parentPanel;
        private final CardLayout cardLayout;
        private JTable doctorTable;
        private DefaultTableModel tableModel;

        public ViewDoctorPanel(JPanel parentPanel, CardLayout cardLayout) {
            this.parentPanel = parentPanel;
            this.cardLayout = cardLayout;
            initializeUI();
            loadDoctorData();
        }

        private void initializeUI() {
            setLayout(new BorderLayout());

            // Define custom colors and fonts
            Color headerColor = new Color(30, 136, 229); // Primary blue
            Font headerFont = new Font("Segoe UI", Font.BOLD, 16);

            // Create table model with column names (added Password column)
            String[] columnNames = {
                "ID", "Name", "Username", "Password", "Date of Birth", "Address", "Phone", "Email", "City", "Gender", "Blood Group", "Joining Date", "Age", "Specialization", "Clinic Number"
            };
            tableModel = new DefaultTableModel(columnNames, 0);
            doctorTable = new JTable(tableModel);
            doctorTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            doctorTable.setRowHeight(30);

            // Create table header with custom color
            JTableHeader header = doctorTable.getTableHeader();
            header.setBackground(headerColor);
            header.setForeground(Color.WHITE);
            header.setFont(headerFont);

            // Adjust column widths and disable auto-resizing to allow scrolling
            doctorTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);  // Disable auto-resize
            adjustColumnWidths();

            // Add table to scroll pane with vertical and horizontal scrolling
            JScrollPane scrollPane = new JScrollPane(doctorTable, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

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
                    loadDoctorData();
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
            button.setBackground(new Color(30, 136, 229)); // Primary blue
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16)); // Padding
            button.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Hand cursor for hover effect
        }

        private void adjustColumnWidths() {
            // Set preferred widths for columns to ensure proper horizontal scrolling
            int[] preferredWidths = {50, 150, 150, 150, 100, 200, 100, 200, 100, 100, 100, 120, 50, 150, 120};
            for (int i = 0; i < preferredWidths.length; i++) {
                doctorTable.getColumnModel().getColumn(i).setPreferredWidth(preferredWidths[i]);
            }
        }

        // Show data in JOptionPane when "Show Data" button is clicked
        private void showSelectedRowData() {
            int selectedRow = doctorTable.getSelectedRow();
            if (selectedRow != -1) {
                // Get the data for the selected row
                StringBuilder rowData = new StringBuilder();
                String[] columnNames = {
                    "ID", "Name", "Username", "Password", "Date of Birth", "Address", "Phone", "Email", "City", "Gender", "Blood Group", "Joining Date", "Age", "Specialization", "Clinic Number"
                };
                for (int i = 0; i < columnNames.length; i++) {
                    rowData.append(columnNames[i]).append(": ").append(tableModel.getValueAt(selectedRow, i)).append("\n");
                }

                // Display the data in JOptionPane
                JOptionPane.showMessageDialog(this, rowData.toString(), "Doctor Details", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "No row selected", "Warning", JOptionPane.WARNING_MESSAGE);
            }
        }

        // Edit data for the selected row and column
        private void editSelectedRowData() {
            int selectedRow = doctorTable.getSelectedRow();
            int selectedColumn = doctorTable.getSelectedColumn();

            if (selectedRow != -1 && selectedColumn != -1) {
                // Check if the selected column is the ID column
                if (selectedColumn == 0) { // ID column index
                    JOptionPane.showMessageDialog(this, "ID cannot be changed.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Get the selected column name and value
                String columnName = tableModel.getColumnName(selectedColumn);
                Object currentValue = tableModel.getValueAt(selectedRow, selectedColumn);

                // Show a dialog to allow editing of the selected column's value
                String newValue = JOptionPane.showInputDialog(this, "Edit " + columnName + ":", currentValue);
                if (newValue != null && !newValue.isEmpty()) {
                    // Update the table and database
                    tableModel.setValueAt(newValue, selectedRow, selectedColumn);

                    // Safely parse the doctor ID
                    String idString = tableModel.getValueAt(selectedRow, 0).toString();
                    try {
                        int doctorId = Integer.parseInt(idString); // Convert String to Integer
                        updateDoctorInDatabase(doctorId, columnName, newValue);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(this, "Error parsing doctor ID: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "No row or column selected", "Warning", JOptionPane.WARNING_MESSAGE);
            }
        }



        private void updateDoctorInDatabase(int doctorId, String columnName, String newValue) {
            // Map column names to database field names if necessary
            String dbFieldName = mapColumnNameToDBField(columnName);

            String updateSQL = "UPDATE DOCTORS SET " + dbFieldName + " = ? WHERE ID = ?";
            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(updateSQL)) {

                preparedStatement.setString(1, newValue);
                preparedStatement.setInt(2, doctorId);
                preparedStatement.executeUpdate();

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error updating doctor: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private String mapColumnNameToDBField(String columnName) {
            // Map the table's column names to the corresponding database field names
            switch (columnName) {
                case "Name":
                    return "NAME";
                case "Username":
                    return "USERNAME";
                case "Password":
                    return "PASSWORD";
                case "Date of Birth":
                    return "DOB";
                case "Address":
                    return "ADDRESS";
                case "Phone":
                    return "PHONE";
                case "Email":
                    return "EMAIL";
                case "City":
                    return "CITY";
                case "Gender":
                    return "GENDER";
                case "Blood Group":
                    return "BLOODGROUP";
                case "Joining Date":
                    return "JOININGDATE";
                case "Age":
                    return "AGE";
                case "Specialization":
                    return "SPECIALIZATION";
                case "Clinic Number":
                    return "CLINICNUMBER";
                default:
                    return columnName; // Default is to use the same name if not mapped
            }
        }

        private void removeSelectedRow() {
            int selectedRow = doctorTable.getSelectedRow();
            if (selectedRow != -1) {
                String idString = tableModel.getValueAt(selectedRow, 0).toString();
                int doctorId = Integer.parseInt(idString);
                String deleteSQL = "DELETE FROM DOCTORS WHERE ID = ?";

                try (Connection connection = DatabaseConnection.getConnection();
                     PreparedStatement preparedStatement = connection.prepareStatement(deleteSQL)) {

                    preparedStatement.setInt(1, doctorId);
                    preparedStatement.executeUpdate();

                    // Remove the row from the table model
                    tableModel.removeRow(selectedRow);

                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error deleting doctor: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "No row selected", "Warning", JOptionPane.WARNING_MESSAGE);
            }
        }

        private void loadDoctorData() {
            tableModel.setRowCount(0); // Clear the table before loading data

            String query = "SELECT * FROM DOCTORS";
            try (Connection connection = DatabaseConnection.getConnection();
                 Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(query)) {

                while (resultSet.next()) {
                    Object[] rowData = {
                        resultSet.getInt("ID"),
                        resultSet.getString("NAME"),
                        resultSet.getString("USERNAME"),
                        resultSet.getString("PASSWORD"),
                        resultSet.getString("DOB"),
                        resultSet.getString("ADDRESS"),
                        resultSet.getString("PHONE"),
                        resultSet.getString("EMAIL"),
                        resultSet.getString("CITY"),
                        resultSet.getString("GENDER"),
                        resultSet.getString("BLOODGROUP"),
                        resultSet.getString("JOININGDATE"),
                        resultSet.getInt("AGE"),
                        resultSet.getString("SPECIALIZATION"),
                        resultSet.getString("CLINICNUMBER")
                    };
                    tableModel.addRow(rowData);
                }

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error loading doctor data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
