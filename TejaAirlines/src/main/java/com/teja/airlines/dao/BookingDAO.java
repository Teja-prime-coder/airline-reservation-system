package com.teja.airlines.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.teja.airlines.model.Booking;
import com.teja.airlines.util.DBConnection;

public class BookingDAO {

    public boolean createBooking(Booking booking) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO bookings(user_id, flight_id, seat_number, amount, status) VALUES (?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, booking.getUserId());
            ps.setInt(2, booking.getFlightId());
            ps.setString(3, booking.getSeatNumber());
            ps.setDouble(4, booking.getAmount());
            ps.setString(5, "CONFIRMED");

            int rows = ps.executeUpdate();

            String updateSeats = "UPDATE flights SET available_seats = available_seats - 1 WHERE flight_id=?";
            PreparedStatement ps2 = con.prepareStatement(updateSeats);
            ps2.setInt(1, booking.getFlightId());
            ps2.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}