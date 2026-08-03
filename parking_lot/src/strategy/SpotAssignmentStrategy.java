package strategy;

import java.util.List;

import models.ParkingFloor;
import models.ParkingSpot;
import models.VehicleType;

public interface SpotAssignmentStrategy {
    ParkingSpot assignSpot(List<ParkingFloor> floors, VehicleType type);
}
