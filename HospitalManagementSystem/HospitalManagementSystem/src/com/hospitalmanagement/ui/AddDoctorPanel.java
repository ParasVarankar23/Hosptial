package com.hospitalmanagement.ui;

import com.hospitalmanagement.database.DatabaseConnection;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.regex.Pattern;

public class AddDoctorPanel extends JPanel {
    private final JPanel parentPanel;
    private final CardLayout cardLayout;
    private JLabel label, l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12, l13, l14;
    private JTextField tf1, tf2, tf3, tf4, tf5, tf6, tf7, tf11, tf12, tf14;
    private JComboBox<String> genderComboBox, bloodGroupComboBox, specializationComboBox, cityComboBox;
    private JButton b1, b2;

    public AddDoctorPanel(JPanel parentPanel, CardLayout cardLayout) {
        this.parentPanel = parentPanel;
        this.cardLayout = cardLayout;
        initializeUI();
    }

    private void initializeUI() {
        // Set layout and padding
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 40, 20, 40));
        setBackground(new Color(240, 248, 255));  // Light background color

        // Header label
        label = new JLabel("Add Doctor Details", SwingConstants.CENTER);
        label.setFont(new Font("Serif", Font.BOLD, 24));
        label.setForeground(new Color(30, 60, 90));

        // Form labels and text fields
        l1 = new JLabel("Name:");
        l2 = new JLabel("Username:");
        l3 = new JLabel("Password:");
        l4 = new JLabel("Date of Birth:");
        l5 = new JLabel("Address:");
        l6 = new JLabel("Phone:");
        l7 = new JLabel("Email-Id:");
        l8 = new JLabel("City:");
        l9 = new JLabel("Gender:");
        l10 = new JLabel("Blood Group:");
        l11 = new JLabel("Joining Date:");
        l12 = new JLabel("Age:");
        l13 = new JLabel("Specialization:");
        l14 = new JLabel("Clinic Number:");

        // Text fields and combo boxes
        tf1 = new JTextField();
        tf2 = new JTextField();
        tf3 = new JTextField();
        tf4 = new JTextField(); // Date of Birth field
        tf5 = new JTextField();
        tf6 = new JTextField();
        tf7 = new JTextField();
        tf11 = new JTextField(); // Joining Date field
        tf12 = new JTextField(); // Age field
        tf14 = new JTextField();

        genderComboBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        bloodGroupComboBox = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"});
        specializationComboBox = new JComboBox<>(new String[]{"Cardiology", "Neurology", "Pediatrics", "Orthopedics", "Dermatology", "Radiology", "General Medicine"});
        cityComboBox = new JComboBox<>(new String[]{
                "Mumbai", "Pune", "Nagpur", "Nashik", "Aurangabad", "Solapur",
                "Amravati", "Kolhapur", "Thane", "Sangli", "Latur", "Jalgaon",
                "Dhule", "Nanded", "Satara", "Akola", "Ahmednagar", "Chandrapur",
                "Beed", "Ratnagiri"
        });

        // Customize buttons
        b1 = new JButton("Submit");
        b2 = new JButton("Cancel");
        b1.setBackground(new Color(60, 179, 113));  // Green background for submit
        b1.setForeground(Color.WHITE);
        b2.setBackground(new Color(220, 20, 60));  // Red background for cancel
        b2.setForeground(Color.WHITE);

        b2.addActionListener(e -> cardLayout.show(parentPanel, "Admin Panel"));
        b1.addActionListener(e -> collectData());

        // Form layout with GridBagLayout for better spacing
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(l1, gbc);
        gbc.gridx = 1; gbc.gridy = 0; formPanel.add(tf1, gbc);
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(l2, gbc);
        gbc.gridx = 1; gbc.gridy = 1; formPanel.add(tf2, gbc);
        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(l3, gbc);
        gbc.gridx = 1; gbc.gridy = 2; formPanel.add(tf3, gbc);
        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(l4, gbc);
        gbc.gridx = 1; gbc.gridy = 3; formPanel.add(tf4, gbc);
        gbc.gridx = 0; gbc.gridy = 4; formPanel.add(l5, gbc);
        gbc.gridx = 1; gbc.gridy = 4; formPanel.add(tf5, gbc);
        gbc.gridx = 0; gbc.gridy = 5; formPanel.add(l6, gbc);
        gbc.gridx = 1; gbc.gridy = 5; formPanel.add(tf6, gbc);
        gbc.gridx = 0; gbc.gridy = 6; formPanel.add(l7, gbc);
        gbc.gridx = 1; gbc.gridy = 6; formPanel.add(tf7, gbc);
        gbc.gridx = 0; gbc.gridy = 7; formPanel.add(l8, gbc);
        gbc.gridx = 1; gbc.gridy = 7; formPanel.add(cityComboBox, gbc);

        gbc.gridx = 0; gbc.gridy = 8; formPanel.add(l9, gbc);
        gbc.gridx = 1; gbc.gridy = 8; formPanel.add(genderComboBox, gbc);
        gbc.gridx = 0; gbc.gridy = 9; formPanel.add(l10, gbc);
        gbc.gridx = 1; gbc.gridy = 9; formPanel.add(bloodGroupComboBox, gbc);
        gbc.gridx = 0; gbc.gridy = 10; formPanel.add(l11, gbc);
        gbc.gridx = 1; gbc.gridy = 10; formPanel.add(tf11, gbc);
        gbc.gridx = 0; gbc.gridy = 11; formPanel.add(l12, gbc);
        gbc.gridx = 1; gbc.gridy = 11; formPanel.add(tf12, gbc);
        gbc.gridx = 0; gbc.gridy = 12; formPanel.add(l13, gbc);
        gbc.gridx = 1; gbc.gridy = 12; formPanel.add(specializationComboBox, gbc);
        gbc.gridx = 0; gbc.gridy = 13; formPanel.add(l14, gbc);
        gbc.gridx = 1; gbc.gridy = 13; formPanel.add(tf14, gbc);

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(b1);
        buttonPanel.add(b2);

        // Adding components to main panel
        add(label, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void collectData() {
        // Validate inputs
        if (tf1.getText().isEmpty() || tf2.getText().isEmpty() || tf3.getText().isEmpty() ||
            tf4.getText().isEmpty() || tf5.getText().isEmpty() || tf6.getText().isEmpty() ||
            tf7.getText().isEmpty() || tf11.getText().isEmpty() || tf12.getText().isEmpty() ||
            tf14.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        String name = tf1.getText();
        String username = tf2.getText();
        String password = tf3.getText();
        String dob = tf4.getText();
        String address = tf5.getText();
        String phone = tf6.getText();
        String email = tf7.getText();
        String city = (String) cityComboBox.getSelectedItem();
        String gender = (String) genderComboBox.getSelectedItem();
        String bloodGroup = (String) bloodGroupComboBox.getSelectedItem();
        String joiningDate = tf11.getText();
        String age = tf12.getText();
        String specialization = (String) specializationComboBox.getSelectedItem();
        String clinicNumber = tf14.getText();

        // Input validation
        if (!isValidEmail(email)) {
            JOptionPane.showMessageDialog(this, "Invalid email format.");
            return;
        }

        if (!isNumeric(phone)) {
            JOptionPane.showMessageDialog(this, "Phone number should be numeric.");
            return;
        }

        // Database insertion
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO doctors (name, username, password, dob, address, phone, email, city, gender, bloodGroup, joiningDate, age, specialization, clinicNumber) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")) {

            stmt.setString(1, name);
            stmt.setString(2, username);
            stmt.setString(3, password);
            stmt.setString(4, dob);
            stmt.setString(5, address);
            stmt.setString(6, phone);
            stmt.setString(7, email);
            stmt.setString(8, city);
            stmt.setString(9, gender);
            stmt.setString(10, bloodGroup);
            stmt.setString(11, joiningDate);
            stmt.setString(12, age);
            stmt.setString(13, specialization);
            stmt.setString(14, clinicNumber);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Doctor added successfully.");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add doctor.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        Pattern pattern = Pattern.compile(emailRegex);
        return pattern.matcher(email).matches();
    }

    private boolean isNumeric(String str) {
        return str.matches("\\d+");
    }

    private void clearFields() {
        tf1.setText("");
        tf2.setText("");
        tf3.setText("");
        tf4.setText("");
        tf5.setText("");
        tf6.setText("");
        tf7.setText("");
        tf11.setText("");
        tf12.setText("");
        tf14.setText("");
        genderComboBox.setSelectedIndex(0);
        bloodGroupComboBox.setSelectedIndex(0);
        specializationComboBox.setSelectedIndex(0);
        cityComboBox.setSelectedIndex(0);
    }
}
