import java.util.ArrayList;
import java.util.List;
import models.ParkingFloor;
import models.ParkingSpot;
import models.SpotType;
import models.Ticket;
import models.Vehicle;
import models.VehicleType;
import service.ParkingLotService;
import strategy.FirstAvailableSpotStrategy;
import strategy.SpotAssignmentStrategy;

public class Main {
    public static void main(String[] args) {
        
        // 1. Initialize the Parking Lot Infrastructure
        List<ParkingFloor> floors = new ArrayList<>();
        
        // Creating 2 floors. Each floor has: 1 Truck spot, 2 Bike spots, 2 Car spots
        for (int i = 1; i <= 2; i++) {
            List<ParkingSpot> spots = new ArrayList<>();
            spots.add(new ParkingSpot("F" + i + "-T1", SpotType.LARGE));
            spots.add(new ParkingSpot("F" + i + "-B1", SpotType.TWO_WHEELER));
            spots.add(new ParkingSpot("F" + i + "-B2", SpotType.TWO_WHEELER));
            spots.add(new ParkingSpot("F" + i + "-C1", SpotType.COMPACT));
            spots.add(new ParkingSpot("F" + i + "-C2", SpotType.COMPACT));
            floors.add(new ParkingFloor(i, spots));
        }

        // 2. Initialize Service with the Strategy
        SpotAssignmentStrategy strategy = new FirstAvailableSpotStrategy();
        ParkingLotService parkingLot = new ParkingLotService(floors, strategy);

        // 3. Run the Simulation
        System.out.println("PARKING LOT OPEN\n");

        Vehicle car1 = new Vehicle("UP53-AB-1234", VehicleType.CAR);
        Vehicle bike1 = new Vehicle("UP53-XY-9876", VehicleType.BIKE);
        Vehicle truck1 = new Vehicle("UP53-TR-0001", VehicleType.TRUCK);
        Vehicle truck2 = new Vehicle("UP53-TR-0002", VehicleType.TRUCK);
        Vehicle truck3 = new Vehicle("UP53-TR-0003", VehicleType.TRUCK);

        // Park available vehicles
        System.out.println("--- Parking Initial Vehicles ---");
        Ticket t1 = parkingLot.parkVehicle(car1);
        Ticket t2 = parkingLot.parkVehicle(bike1);
        
        // We only have 2 large spots total, so these first two trucks will fit
        Ticket t3 = parkingLot.parkVehicle(truck1); // Goes to F1-T1
        Ticket t4 = parkingLot.parkVehicle(truck2); // Goes to F2-T1
        
        System.out.println("\n--- Attempting to park 3rd Truck (Lot is full for trucks) ---");
        Ticket t5 = null;
        try {
            // This will throw the IllegalStateException
            t5 = parkingLot.parkVehicle(truck3); 
        } catch (IllegalStateException e) {
            // We catch it here so the program doesn't crash!
            System.out.println("Caught Exception: " + e.getMessage());
        }

        System.out.println("\n--- Unparking a Truck ---");
        if (t3 != null) {
            parkingLot.unparkVehicle(t3.getTicketId());
        }

        System.out.println("\n--- Attempting to park 3rd Truck again ---");
        try {
            // Now that a spot is free, this will succeed
            t5 = parkingLot.parkVehicle(truck3);
        } catch (IllegalStateException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }
}