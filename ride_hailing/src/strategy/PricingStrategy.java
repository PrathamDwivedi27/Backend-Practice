package strategy;

import models.Location;
import models.VehicleType;

public interface PricingStrategy {
    double calculatePrice(Location source, Location destination, VehicleType vehicleType);
}
