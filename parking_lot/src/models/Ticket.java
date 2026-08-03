package models;

import java.util.UUID;

public class Ticket {
    private final String ticketId;
    private Vehicle vehicle;
    private ParkingSpot spot;

    public Ticket(Vehicle vehicle, ParkingSpot spot) {
        this.ticketId = UUID.randomUUID().toString().substring(0,5);
        this.vehicle = vehicle;
        this.spot = spot;
    }

    // getters

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getSpot() {
        return spot;
    }
}