package com.teja.airlines.ui.auth;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import java.awt.*;
import com.teja.airlines.ui.user.FlightSearchUI;
import com.teja.airlines.dao.UserDAO;
import com.teja.airlines.model.User;

public class LoginUI extends JFrame {

    public LoginUI() {
        // 1. Apply the Modern Theme
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Failed to initialize LaF");
        }

        setTitle("Teja Airlines - Welcome");
        setSize(800, 500); // Wider for the side-image look
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- LEFT PANEL (The "Cool Image" Area) ---
        JPanel imagePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // You can load a real image here. For now, let's use a cool Gradient.
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(26, 35, 126), 0, getHeight(), new Color(63, 81, 181));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                g2d.setColor(Color.WHITE);
                g2d.setFont(new Font("SansSerif", Font.BOLD, 30));
                g2d.drawString("Teja Airlines", 40, 200);
                g2d.setFont(new Font("SansSerif", Font.PLAIN, 16));
                g2d.drawString("Explore the world with us.", 40, 230);
            }
        };
        imagePanel.setPreferredSize(new Dimension(400, 500));
        add(imagePanel, BorderLayout.WEST);

        // --- RIGHT PANEL (The Login Form) ---
        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBackground(Color.WHITE);

        JLabel header = new JLabel("Login to your account");
        header.setFont(new Font("SansSerif", Font.BOLD, 22));
        header.setBounds(50, 80, 300, 30);
        formPanel.add(header);

        JTextField emailField = new JTextField();
        emailField.setBorder(BorderFactory.createTitledBorder("Email Address"));
        emailField.setBounds(50, 150, 280, 50);
        formPanel.add(emailField);

        JPasswordField passField = new JPasswordField();
        passField.setBorder(BorderFactory.createTitledBorder("Password"));
        passField.setBounds(50, 220, 280, 50);
        formPanel.add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(50, 310, 280, 45);
        loginBtn.setBackground(new Color(26, 35, 126));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        formPanel.add(loginBtn);

        add(formPanel, BorderLayout.CENTER);

        // --- Logic ---
        loginBtn.addActionListener(e -> {
            UserDAO dao = new UserDAO();
            User user = dao.login(emailField.getText(), new String(passField.getPassword()));

            if (user != null) {
                new FlightSearchUI(user.getUserId());
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials", "Login Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginUI::new);
    }
}