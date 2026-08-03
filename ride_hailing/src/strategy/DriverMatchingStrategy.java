package strategy;

import java.util.List;
import java.util.Optional;
import models.Driver;
import models.Location;
import models.VehicleType;

public interface DriverMatchingStrategy {
    Optional<Driver> matchDriver(List<Driver> drivers, VehicleType requestedType, Location riderLocation);
}
