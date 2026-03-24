package com.teja.airlines.model;

public class Flight {

    private int flightId;
    private String airline;
    private String source;
    private String destination;
    private String departureTime;
    private double price;

    // Constructor
    public Flight(int flightId, String airline, String source, 
                  String destination, String departureTime, double price) {
        this.flightId = flightId;
        this.airline = airline;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.price = price;
    }

    // ✅ Getter for flightId (IMPORTANT)
    public int getFlightId() {
        return flightId;
    }

    public String getAirline() {
        return airline;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public double getPrice() {
        return price;
    }
}