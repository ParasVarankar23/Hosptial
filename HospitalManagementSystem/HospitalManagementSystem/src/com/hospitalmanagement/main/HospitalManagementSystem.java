package com.hospitalmanagement.main;

import javax.swing.*;
import java.awt.*;
import com.hospitalmanagement.ui.*;

public class HospitalManagementSystem {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Hospital Management System");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1920, 800);
            frame.setLocationRelativeTo(null);

            CardLayout cardLayout = new CardLayout();
            JPanel mainPanel = new JPanel(cardLayout);

            // Existing panels
            AdminPanel adminPanel = new AdminPanel(mainPanel, cardLayout);
//            HomePanel homePanel = new HomePanel(mainPanel, cardLayout);
            LoginPanel loginPanel = new LoginPanel(mainPanel, cardLayout);
            AddDoctorPanel addDoctorPanel = new AddDoctorPanel(mainPanel, cardLayout);
            AddPatientPanel addPatientPanel = new AddPatientPanel(mainPanel, cardLayout);
            AddReceptionistPanel addreceptionistPanel = new AddReceptionistPanel(mainPanel, cardLayout);
            AddAppointmentPanel addAppointmentPanel = new AddAppointmentPanel(mainPanel, cardLayout);
            ViewDoctorPanel viewDoctorPanel = new ViewDoctorPanel(mainPanel, cardLayout);
            ViewAppointmentPanel viewAppointmentPanel = new ViewAppointmentPanel(mainPanel, cardLayout);
            ViewPatientPanel viewPatientPanel = new ViewPatientPanel(mainPanel, cardLayout); // Added ViewPatientPanel
            ViewReceptionistPanel viewReceptionistPanel = new ViewReceptionistPanel(mainPanel, cardLayout);
            // Adding panels to the mainPanel with corresponding names
            mainPanel.add(addDoctorPanel, "Add Doctor Panel");
            mainPanel.add(addPatientPanel, "Add Patient Panel");
//            mainPanel.add(homePanel, "Home Panel");
            mainPanel.add(adminPanel, "Admin Panel");
            mainPanel.add(loginPanel, "Login Panel");
            mainPanel.add(addreceptionistPanel, "Add Receptionist Panel");
            mainPanel.add(viewDoctorPanel, "View Doctor Panel");
            mainPanel.add(addAppointmentPanel, "Add Appointment Panel");
            mainPanel.add(viewAppointmentPanel, "View Appointment Panel");
            mainPanel.add(viewPatientPanel, "View Patient Panel");
            mainPanel.add(viewReceptionistPanel, "View Receptionist Panel");

            // Show the login panel initially
            cardLayout.show(mainPanel, "Login Panel");

            frame.add(mainPanel);
            frame.setVisible(true);
        });
    }
}
