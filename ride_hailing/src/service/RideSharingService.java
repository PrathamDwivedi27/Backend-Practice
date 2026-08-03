package service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import models.Driver;
import models.Location;
import models.Rider;
import models.Trip;
import models.VehicleType;
import strategy.DriverMatchingStrategy;
import strategy.PricingStrategy;

public class RideSharingService {
    private List<Driver> allDrivers;
    private List<Trip> allTrips;

    private DriverMatchingStrategy matchingStrategy;
    private PricingStrategy pricingStrategy;

    public RideSharingService(DriverMatchingStrategy matchingStrategy, PricingStrategy pricingStrategy){
        this.allDrivers = new ArrayList<>();
        this.allTrips = new ArrayList<>();

        this.matchingStrategy = matchingStrategy;
        this.pricingStrategy = pricingStrategy;
    }

    public void registerDriver(Driver driver){
        allDrivers.add(driver);
    }

    public Trip requestTrip(Rider rider, Location source, Location destination, VehicleType requestedType){
        System.out.println("\n--- New Trip Requested by " + rider.getName() + " ---");

        Optional<Driver> matchedDriver = matchingStrategy.matchDriver(allDrivers, requestedType, source);

        if (matchedDriver.isEmpty()) {
            System.out.println("No available drivers found for " + requestedType + ". Please try again later.");
            return null; // Or throw a NoDriversAvailableException
        }

        Driver assignedDriver = matchedDriver.get();
        System.out.println("Matched with Driver: " + assignedDriver.getName());

        // 3. Calculate the Price
        double calculatedPrice = pricingStrategy.calculatePrice(source, destination, requestedType);
        System.out.println("Calculated Fare: Rs. " + calculatedPrice);

        // 4. Create the Trip and Update States
        String tripId = UUID.randomUUID().toString();
        Trip newTrip = new Trip(tripId, rider, source, destination);
        
        newTrip.assignDriver(assignedDriver, calculatedPrice);
        allTrips.add(newTrip);

        return newTrip;
    }
}
