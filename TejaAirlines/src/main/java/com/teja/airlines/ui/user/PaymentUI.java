package com.teja.airlines.ui.user;

import javax.swing.*;
import java.awt.*;

public class PaymentUI extends JFrame {

    public PaymentUI(double amount) {
        setTitle("Payment - Teja Airlines");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel amountLabel = new JLabel("Total Amount: ₹" + amount);
        amountLabel.setFont(new Font("Arial", Font.BOLD, 14));
        amountLabel.setBounds(50, 40, 300, 30);

        JLabel cardLabel = new JLabel("Card Number:");
        cardLabel.setBounds(50, 90, 100, 30);

        JTextField cardField = new JTextField();
        cardField.setBounds(150, 90, 150, 30);

        JButton payBtn = new JButton("Pay Now");
        payBtn.setBounds(120, 170, 150, 40);
        payBtn.setBackground(new Color(34, 139, 34));
        payBtn.setForeground(Color.WHITE);

        add(amountLabel);
        add(cardLabel);
        add(cardField);
        add(payBtn);

        payBtn.addActionListener(e -> {
            if (cardField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter card details.");
                return;
            }

            // SIMULATE PAYMENT PROCESSING
            JOptionPane.showMessageDialog(this, "Processing Payment...");
            
            // FINAL SUCCESS MESSAGES
            JOptionPane.showMessageDialog(this, "Payment Successful!");
            JOptionPane.showMessageDialog(this, "Your Ticket has been generated successfully!\nCheck: TejaAirlines_Ticket.pdf");

            // CLOSE APP OR RETURN TO MAIN
            this.dispose();
        });

        setVisible(true);
    }
}