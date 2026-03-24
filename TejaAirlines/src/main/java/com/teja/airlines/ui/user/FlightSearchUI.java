package com.teja.airlines.ui.user;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import com.teja.airlines.dao.FlightDAO;
import com.teja.airlines.model.Flight;
import com.teja.airlines.ui.user.SeatBookingUI;

public class FlightSearchUI extends JFrame {

    private JComboBox<String> sourceBox;
    private JComboBox<String> destBox;
    private JPanel resultPanel;
    private int userId;

    public FlightSearchUI(int userId) {

        this.userId = userId;

        setTitle("Teja Airlines - Flight Search");
        setSize(600, 500);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel topPanel = new JPanel();

        sourceBox = new JComboBox<>(new String[]{"Hyderabad", "Delhi", "Mumbai"});
        destBox = new JComboBox<>(new String[]{"Delhi", "Mumbai", "Hyderabad"});
        JButton searchBtn = new JButton("Search Flights");

        topPanel.add(new JLabel("Source:"));
        topPanel.add(sourceBox);
        topPanel.add(new JLabel("Destination:"));
        topPanel.add(destBox);
        topPanel.add(searchBtn);

        add(topPanel, BorderLayout.NORTH);

        resultPanel = new JPanel();
        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));

        add(new JScrollPane(resultPanel), BorderLayout.CENTER);

        searchBtn.addActionListener(e -> searchFlights());

        setVisible(true);
    }

    private void searchFlights() {

        String source = (String) sourceBox.getSelectedItem();
        String dest = (String) destBox.getSelectedItem();

        // ✅ Validation added
        if (source.equals(dest)) {
            JOptionPane.showMessageDialog(this, "Source and Destination cannot be same!");
            return;
        }

        FlightDAO dao = new FlightDAO();
        List<Flight> flights = dao.getFlights(source, dest);

        resultPanel.removeAll();

        if (flights.isEmpty()) {
            resultPanel.add(new JLabel("No flights found."));
        } else {
            for (Flight f : flights) {

                JPanel row = new JPanel(new BorderLayout());

                JLabel info = new JLabel(
                        f.getAirline() + " | " +
                        f.getSource() + " → " +
                        f.getDestination() + " | ₹" +
                        f.getPrice()
                );

                JButton bookBtn = new JButton("Book");

                bookBtn.addActionListener(e -> {
                    new SeatBookingUI(userId, f.getFlightId(), f.getPrice());
                });

                row.add(info, BorderLayout.CENTER);
                row.add(bookBtn, BorderLayout.EAST);

                resultPanel.add(row);
            }
        }

        resultPanel.revalidate();
        resultPanel.repaint();
    }
}