package com.teja.airlines.model;

public class Booking {

    private int bookingId;
    private int userId;
    private int flightId;
    private String seatNumber;
    private double amount;

    public Booking(int userId, int flightId, String seatNumber, double amount) {
        this.userId = userId;
        this.flightId = flightId;
        this.seatNumber = seatNumber;
        this.amount = amount;
    }

    public int getUserId() { return userId; }
    public int getFlightId() { return flightId; }
    public String getSeatNumber() { return seatNumber; }
    public double getAmount() { return amount; }
}