package service;

import java.util.HashMap;
import java.util.List;

import models.ParkingFloor;
import models.ParkingSpot;
import models.Ticket;
import models.Vehicle;
import strategy.SpotAssignmentStrategy;

public class ParkingLotService {
    private final List<ParkingFloor> floors;
    private final SpotAssignmentStrategy assignmentStrategy;
    private final HashMap<String, Ticket> activeTickets;

    public ParkingLotService(List<ParkingFloor> floors, SpotAssignmentStrategy assignmentStrategy) {
        this.floors = floors;
        this.assignmentStrategy = assignmentStrategy;
        this.activeTickets = new HashMap<>();
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        ParkingSpot spot = assignmentStrategy.assignSpot(floors, vehicle.getType());
        if (spot == null) {
            throw new IllegalStateException("No available parking spot for vehicle: " + vehicle.getVehicleNumber());
        }

        spot.parkVehicle(vehicle);
        Ticket ticket = new Ticket(vehicle, spot);
        activeTickets.put(ticket.getTicketId(), ticket);
        return ticket;
    }

    public void unparkVehicle(String ticketId) {
        Ticket ticket = activeTickets.remove(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("No active ticket found for id: " + ticketId);
        }

        ticket.getSpot().unparkVehicle();
    }

    public Ticket getActiveTicket(String ticketId) {
        return activeTickets.get(ticketId);
    }
}
