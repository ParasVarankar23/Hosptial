package com.hospitalmanagement.ui;
import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JPanel {
    private final JPanel parentPanel;
    private final CardLayout cardLayout;
    JLabel userNameLabel, passwordLabel;
    JTextField userNameField;
    JPasswordField passwordField;
    JButton loginButton;
    public LoginPanel(JPanel parentPanel, CardLayout cardLayout){
        this.parentPanel = parentPanel;
        this.cardLayout = cardLayout;
        initializeUI();
    }
    private void initializeUI(){
        setLayout(new BorderLayout());
        
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.BLUE);
        JLabel headerLabel = new JLabel("Login Page");
        headerLabel.setFont(new Font("Default", Font.BOLD, 30));
        headerPanel.add(headerLabel, JLabel.CENTER);
        add(headerPanel, BorderLayout.NORTH);
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        
        userNameLabel = new JLabel("Username : ");
        userNameLabel.setFont(new Font("Default", Font.PLAIN, 18));
        userNameField = new JTextField(15);
        userNameField.setText("Admin");
        
        userNameField.setPreferredSize(new Dimension(150, 28));
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        mainPanel.add(userNameLabel, gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        mainPanel.add(userNameField, gbc);
        
        
        passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Default", Font.PLAIN, 18));
        passwordField = new JPasswordField(15);
        passwordField.setText("password");
        passwordField.setPreferredSize(new Dimension(150, 28));
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        mainPanel.add(passwordLabel, gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        mainPanel.add(passwordField, gbc);
        add(mainPanel, BorderLayout.CENTER);
        
        loginButton = new JButton("Login");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(loginButton, gbc);
        
        loginButton.addActionListener(e -> {
           String username = userNameField.getText();
           String password = new String(passwordField.getPassword());
           if(username.equals("Admin") && password.equals("password")){
               cardLayout.show(parentPanel, "Admin Panel");
           }
           else{
               JOptionPane.showMessageDialog(mainPanel,"Invalid Credentials", "Login Failed", JOptionPane.WARNING_MESSAGE);
           }
        });
    }
}
