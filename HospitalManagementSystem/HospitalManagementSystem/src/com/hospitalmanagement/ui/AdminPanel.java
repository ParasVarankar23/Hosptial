package com.hospitalmanagement.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class AdminPanel extends JPanel {
    private final JPanel parentPanel;
    private final CardLayout cardLayout;

    private JMenuBar menuBar;
    private JMenu doctorMenu, patientMenu, receptionistMenu, appointmentMenu, profileMenu, exitMenu;
    private JMenuItem addDoctorMenuItem, viewDoctorMenuItem;
    private JMenuItem addPatientMenuItem, viewPatientMenuItem;
    private JMenuItem addReceptionistMenuItem, viewReceptionistMenuItem;
    private JMenuItem addAppointmentMenuItem, viewAppointmentMenuItem;
    private JMenuItem myProfileMenuItem, changePasswordMenuItem, exitMenuItem;

    public AdminPanel(JPanel parentPanel, CardLayout cardLayout) {
        this.parentPanel = parentPanel;
        this.cardLayout = cardLayout;
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());

        // Define custom colors and fonts
        Color primaryColor = new Color(30, 136, 229);  // Primary blue
        Color secondaryColor = new Color(255, 255, 255);  // White
        Color hoverColor = new Color(66, 165, 245);  // Light blue for hover
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 16);

        // Set background color
        setBackground(secondaryColor);

        // Create the menu bar
        menuBar = new JMenuBar();
        menuBar.setBackground(primaryColor);
        menuBar.setForeground(Color.WHITE);
        menuBar.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));

        // Add menus to the menu bar
        menuBar.add(createMenu("Doctor", "Add Doctor", "View Doctor"));
        menuBar.add(createMenu("Patients", "Add Patient", "View Patient"));
        menuBar.add(createMenu("Receptionist", "Add Receptionist", "View Receptionist"));
        menuBar.add(createMenu("Appointment", "Add Appointment", "View Appointment"));
        menuBar.add(createProfileMenu());
        menuBar.add(createExitMenu());

        // Add the menu bar to the top of the panel
        add(menuBar, BorderLayout.NORTH);

        // Create the button panel with GridBagLayout
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setBackground(secondaryColor);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);  // Padding around buttons
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0;  // No horizontal stretching
        gbc.anchor = GridBagConstraints.CENTER; // Center the buttons

        // Button size
        Dimension buttonSize = new Dimension(300, 60);  // Larger size for better visibility

        // Create and add buttons to the panel
        gbc.gridx = 0;
        gbc.gridy = 0;
        buttonPanel.add(createStyledButton("Add Doctor", "Add Doctor Panel", buttonSize, primaryColor, hoverColor, buttonFont), gbc);

        gbc.gridy = 1;
        buttonPanel.add(createStyledButton("View Doctor", "View Doctor Panel", buttonSize, primaryColor, hoverColor, buttonFont), gbc);

        gbc.gridy = 2;
        buttonPanel.add(createStyledButton("Add Patient", "Add Patient Panel", buttonSize, primaryColor, hoverColor, buttonFont), gbc);

        gbc.gridy = 3;
        buttonPanel.add(createStyledButton("View Patient", "View Patient Panel", buttonSize, primaryColor, hoverColor, buttonFont), gbc);

        gbc.gridy = 4;
        buttonPanel.add(createStyledButton("Add Receptionist", "Add Receptionist Panel", buttonSize, primaryColor, hoverColor, buttonFont), gbc);

        gbc.gridy = 5;
        buttonPanel.add(createStyledButton("View Receptionist", "View Receptionist Panel", buttonSize, primaryColor, hoverColor, buttonFont), gbc);
        
        gbc.gridy = 6;
        buttonPanel.add(createStyledButton("Add Appointment", "Add Appointment Panel", buttonSize, primaryColor, hoverColor, buttonFont), gbc);
        
        gbc.gridy = 7;
        buttonPanel.add(createStyledButton("View Appointment", "View Appointment Panel", buttonSize, primaryColor, hoverColor, buttonFont), gbc);

        // Add the button panel to the center of the screen
        add(buttonPanel, BorderLayout.CENTER);
    }

    // Method to create a JMenu with items
    private JMenu createMenu(String title, String... items) {
        JMenu menu = new JMenu(title);
        menu.setForeground(Color.WHITE);
        menu.setFont(new Font("Segoe UI", Font.BOLD, 14));
        for (String item : items) {
            JMenuItem menuItem = createMenuItem(item, item + " Panel");
            menuItem.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            menu.add(menuItem);
        }
        return menu;
    }

    // Method to create the profile menu
    private JMenu createProfileMenu() {
        JMenu profileMenu = new JMenu("Hi, Admin (Paras)");
        profileMenu.setForeground(Color.WHITE);
        profileMenu.setFont(new Font("Segoe UI", Font.BOLD, 14));
        myProfileMenuItem = createMenuItem("My Profile", "My Profile Panel");
        changePasswordMenuItem = createMenuItem("Change Password", "Change Password Panel");
        myProfileMenuItem.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        changePasswordMenuItem.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        profileMenu.add(myProfileMenuItem);
        profileMenu.add(changePasswordMenuItem);
        return profileMenu;
    }

    // Method to create the exit menu
    private JMenu createExitMenu() {
        JMenu exitMenu = new JMenu("Exit");
        exitMenu.setForeground(Color.WHITE);
        exitMenu.setFont(new Font("Segoe UI", Font.BOLD, 14));
        exitMenuItem = new JMenuItem("Exit");
        exitMenuItem.addActionListener(e -> System.exit(0));
        exitMenuItem.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        exitMenu.add(exitMenuItem);
        return exitMenu;
    }

    // Method to create a JMenuItem and associate an action
    private JMenuItem createMenuItem(String title, String panelName) {
        JMenuItem menuItem = new JMenuItem(title);
        menuItem.addActionListener((ActionEvent e) -> cardLayout.show(parentPanel, panelName));
        return menuItem;
    }

    // Method to create a styled JButton with hover effect
    private JButton createStyledButton(String title, String panelName, Dimension size, Color bgColor, Color hoverColor, Font font) {
        JButton button = new JButton(title);
        button.setPreferredSize(size);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(font);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEtchedBorder(Color.GRAY, Color.LIGHT_GRAY));
        button.setToolTipText(title);  // Adding tooltip

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(hoverColor);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });

        button.addActionListener((ActionEvent e) -> cardLayout.show(parentPanel, panelName));
        return button;
    }
}
