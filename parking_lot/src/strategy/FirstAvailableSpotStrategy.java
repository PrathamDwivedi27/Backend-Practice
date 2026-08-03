package strategy;

import java.util.List;
import models.ParkingFloor;
import models.ParkingSpot;
import models.SpotStatus;
import models.SpotType;
import models.VehicleType;

public class FirstAvailableSpotStrategy implements SpotAssignmentStrategy {
    @Override
    public ParkingSpot assignSpot(List<ParkingFloor> floors, VehicleType vehicleType){
        SpotType requiredSpotType= getSpotTypeForVehicle(vehicleType);

        for( ParkingFloor floor:floors){
            for(ParkingSpot spot: floor.getSpots()){
                if(spot.getType()==requiredSpotType && spot.getStatus()==SpotStatus.FREE){
                    return spot;
                }
            }
        }
        return null;
    }

    private SpotType getSpotTypeForVehicle(VehicleType vehicleType){
        return switch (vehicleType) {
            case BIKE -> SpotType.TWO_WHEELER;
            case CAR -> SpotType.COMPACT;
            case TRUCK -> SpotType.LARGE;
            default -> throw new IllegalArgumentException("Unknown Vehicle Type");
        };
    }
}
