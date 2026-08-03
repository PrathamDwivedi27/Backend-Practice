
import models.Driver;
import models.Location;
import models.Rider;
import models.Trip;
import models.Vehicle;
import models.VehicleType;
import service.RideSharingService;
import strategy.DefaultPricingStrategy;
import strategy.DriverMatchingStrategy;
import strategy.NearestDriverMatchingStrategy;
import strategy.PricingStrategy;

public class Main {
    public static void main(String[] args) {
        
        // 1. Initialize the Strategies
        DriverMatchingStrategy nearestDriverStrategy = new NearestDriverMatchingStrategy();
        PricingStrategy defaultPricing = new DefaultPricingStrategy();

        // 2. Initialize the Manager
        RideSharingService olaUber = new RideSharingService(nearestDriverStrategy, defaultPricing);

        // 3. Create Vehicles and Drivers
        Vehicle v1 = new Vehicle("DL-123", VehicleType.MINI);
        Vehicle v2 = new Vehicle("HR-456", VehicleType.SUV);
        
        // Let's say Driver 1 is at coordinates (2, 2) and Driver 2 is at (10, 10)
        Driver driver1 = new Driver("D1", "Ramesh", v1);
        driver1.setCurrentLocation(new Location(2, 2)); 
        
        Driver driver2 = new Driver("D2", "Suresh", v2);
        driver2.setCurrentLocation(new Location(10, 10));

        Driver driver3 = new Driver("D3", "Ramesh", v2);
        driver3.setCurrentLocation(new Location(5, 5));

        olaUber.registerDriver(driver1);
        olaUber.registerDriver(driver2);
        olaUber.registerDriver(driver3);

        // 4. Create a Rider
        Rider rider1 = new Rider("R1", "Pratham"); //

        // 5. Rider requests an SUV from location (0,0) to (5,5)
        Location pickup = new Location(0, 0);
        Location dropoff = new Location(5, 5);
        
        Trip myTrip = olaUber.requestTrip(rider1, pickup, dropoff, VehicleType.SUV);

        // 6. Simulate the ride lifecycle
        if (myTrip != null) {
            myTrip.startTrip();
            System.out.println("Trip Status: " + myTrip.getStatus());
            
            myTrip.completeTrip();
            System.out.println("Trip Status: " + myTrip.getStatus());
            System.out.println("Is Ramesh available again? " + driver3.isAvailable());
        }
    }
}