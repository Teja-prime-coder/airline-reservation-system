package com.teja.airlines.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.teja.airlines.model.Flight;
import com.teja.airlines.util.DBConnection;

public class FlightDAO {

    public List<Flight> getFlights(String source, String destination) {
        List<Flight> flights = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM flights WHERE source=? AND destination=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, source);
            ps.setString(2, destination);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                flights.add(new Flight(
                        rs.getInt("flight_id"),
                        rs.getString("airline"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getString("departure_time"),
                        rs.getDouble("price")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return flights;
    }
}