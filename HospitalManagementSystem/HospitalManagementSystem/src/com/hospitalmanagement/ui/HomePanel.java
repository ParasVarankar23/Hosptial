package com.hospitalmanagement.ui;

import javax.swing.*;
import java.awt.*;

public class HomePanel extends JPanel {
    private final JPanel parentPanel;
    private final CardLayout cardLayout;
    JLabel l1, l2;
    JButton b1, b2, b3, b4;

    public HomePanel(JPanel parentPanel, CardLayout cardLayout) {
        this.parentPanel = parentPanel;
        this.cardLayout = cardLayout;
        initializeUI();
    }

    private void initializeUI() {
        l1 = new JLabel("LifeLine Hospital", SwingConstants.CENTER);
        l2 = new JLabel("Where Healing Hands and Compassionate Hearts Meet.", SwingConstants.CENTER);
        b1 = new JButton("Admin");
        b2 = new JButton("Doctors");
        b3 = new JButton("Patients");
        b4 = new JButton("Receptionist");

        b1.addActionListener(e -> cardLayout.show(parentPanel, "Admin Panel"));
        b2.addActionListener(e -> cardLayout.show(parentPanel, "Doctor Panel"));
        b3.addActionListener(e -> cardLayout.show(parentPanel, "Patient Panel"));
        b4.addActionListener(e -> cardLayout.show(parentPanel, "Receptionist Panel"));

        setLayout(new GridLayout(4, 1, 10, 10));

        JPanel panel1 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel1.add(b1);
        panel1.add(b2);

        JPanel panel2 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel2.add(b3);
        panel2.add(b4);

        add(l1);
        add(l2);
        add(panel1);
        add(panel2);
    }
}
