package strategy;

import java.util.List;
import java.util.Optional;
import models.Driver;
import models.Location;
import models.VehicleType;

public class NearestDriverMatchingStrategy implements DriverMatchingStrategy {
    @Override
    public Optional<Driver>matchDriver(List<Driver> drivers, VehicleType requestedType, Location riderLocation){
        Driver nearestDriver = null;
        double minDistance = Double.MAX_VALUE;

        for (Driver driver: drivers){
            if(!driver.isAvailable()) continue;

            if(driver.getVehicle().getVehicleType()!=requestedType) continue;

            double distanceToRider= driver.getCurrentLocation().distanceTo(riderLocation);

            if(distanceToRider < minDistance){
                minDistance = distanceToRider;
                nearestDriver = driver;
            }
        }
        return Optional.ofNullable(nearestDriver);
    }
}