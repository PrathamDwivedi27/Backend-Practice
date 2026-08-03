package strategy;

import models.Location;
import models.VehicleType;

public class DefaultPricingStrategy implements PricingStrategy {

    private static final double PER_KM_RATE=15.0;

    @Override
    public double calculatePrice(Location source, Location destination, VehicleType vehicleType){
        double distance = source.distanceTo(destination);
        double baseFare = getBaseFare(vehicleType);

        return baseFare+(distance + PER_KM_RATE);
    }

    private double getBaseFare(VehicleType vehicleType){
        return switch(vehicleType){
            case MINI -> 50.0;
            case SEDAN -> 80.0;
            case SUV -> 120.0;
            default -> 50.0;
        };
    }
}
