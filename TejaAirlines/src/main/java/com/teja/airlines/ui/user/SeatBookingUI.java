package com.teja.airlines.ui.user;

import javax.swing.*;
import com.teja.airlines.dao.BookingDAO;
import com.teja.airlines.model.Booking;
import com.teja.airlines.util.TicketGenerator;

public class SeatBookingUI extends JFrame {

    public SeatBookingUI(int userId, int flightId, double price) {
        setTitle("Seat Booking - Teja Airlines");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel seatLabel = new JLabel("Select Seat:");
        seatLabel.setBounds(50, 50, 100, 30);

        String[] seats = {"A1", "A2", "A3", "B1", "B2", "B3"};
        JComboBox<String> seatBox = new JComboBox<>(seats);
        seatBox.setBounds(150, 50, 100, 30);

        JButton payBtn = new JButton("Proceed to Payment");
        payBtn.setBounds(100, 150, 200, 30);

        add(seatLabel);
        add(seatBox);
        add(payBtn);

        payBtn.addActionListener(e -> {
            try {
                String seat = (String) seatBox.getSelectedItem();

                // 1. Create Booking Object
                Booking booking = new Booking(userId, flightId, seat, price);

                // 2. SAVE TO DATABASE IMMEDIATELY
                BookingDAO dao = new BookingDAO();
                dao.createBooking(booking);

                // 3. SHOW CONFIRMATION MESSAGE
                JOptionPane.showMessageDialog(this, "Booking Saved to Database!\nBooking Confirmed!");

                // 4. GENERATE TICKET (Optional Background Task)
                TicketGenerator.generateTicket("Teja", "Flight ID: " + flightId, seat, price);

                // 5. OPEN PAYMENT UI AND CLOSE THIS ONE
                SwingUtilities.invokeLater(() -> {
                    new PaymentUI(price);
                    this.dispose();
                });

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error during booking: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        setVisible(true);
    }
}