package com.hospitalmanagement.ui;

import javax.swing.*;
import java.awt.*;

public class AdminProfilePanel extends JPanel {
    private JLabel titleLabel, idLabel, usernameLabel, nameLabel, ageLabel, phoneLabel;
    private JLabel cityLabel, emailLabel, genderLabel;
    private JTextField idField, usernameField, nameField, ageField, phoneField;
    private JTextField cityField, emailField, genderField;
    private JButton updateButton, cancelButton;

    public AdminProfilePanel() {
        titleLabel = new JLabel("Edit My Details", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));

        idLabel = new JLabel("My Id");
        usernameLabel = new JLabel("Username");
        nameLabel = new JLabel("Name");
        ageLabel = new JLabel("Age");
        phoneLabel = new JLabel("Phone Number");
        cityLabel = new JLabel("City");
        emailLabel = new JLabel("Email");
        genderLabel = new JLabel("Gender");

        idField = new JTextField();
        usernameField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();
        phoneField = new JTextField();
        cityField = new JTextField();
        emailField = new JTextField();
        genderField = new JTextField();

        updateButton = new JButton("Update");
        cancelButton = new JButton("Cancel");

        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.add(idLabel); formPanel.add(idField);
        formPanel.add(usernameLabel); formPanel.add(usernameField);
        formPanel.add(nameLabel); formPanel.add(nameField);
        formPanel.add(ageLabel); formPanel.add(ageField);
        formPanel.add(phoneLabel); formPanel.add(phoneField);
        formPanel.add(cityLabel); formPanel.add(cityField);
        formPanel.add(emailLabel); formPanel.add(emailField);
        formPanel.add(genderLabel); formPanel.add(genderField);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(updateButton);
        buttonPanel.add(cancelButton);

        add(titleLabel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
