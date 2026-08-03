package strategy;

import java.util.List;
import models.ParkingFloor;
import models.ParkingSpot;
import models.SpotStatus;
import models.SpotType;
import models.VehicleType;
import java.util.PriorityQueue;


class NearestSpotStrategy implements SpotAssignmentStrategy {
    
    @Override
    public ParkingSpot assignSpot(List<ParkingFloor> floors, VehicleType vehicleType) {
        SpotType requiredSpotType = getSpotTypeForVehicle(vehicleType);

        // Min-Heap: Sorts spots so the one with the smallest distance is always at the front
        PriorityQueue<ParkingSpot> minHeap = new PriorityQueue<>(
            (spot1, spot2) -> Integer.compare(spot1.getDistanceFromGate(), spot2.getDistanceFromGate())
        );

        // 1. Find all free spots of the correct type and add them to the heap
        for (ParkingFloor floor : floors) {
            for (ParkingSpot spot : floor.getSpots()) {
                if (spot.getType() == requiredSpotType && spot.getStatus() == SpotStatus.FREE) {
                    minHeap.add(spot);
                }
            }
        }

        // 2. Return the closest spot, or null if the heap is empty (lot is full)
        return minHeap.poll(); 
    }

    private SpotType getSpotTypeForVehicle(VehicleType vehicleType) {
        switch (vehicleType) {
            case BIKE: return SpotType.TWO_WHEELER;
            case CAR: return SpotType.COMPACT;
            case TRUCK: return SpotType.LARGE;
            default: throw new IllegalArgumentException("Unknown vehicle type");
        }
    }
}