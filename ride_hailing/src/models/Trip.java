package models;

public class Trip {
    private String tripId;
    private Rider rider;
    private Driver driver;
    private Location source;
    private Location destination;
    private double price;
    private TripStatus tripStatus;

    public Trip(String tripId, Rider rider, Location source, Location destination){
        this.tripId = tripId;
        this.rider = rider;
        this.source = source;
        this.destination = destination;
        this.tripStatus = TripStatus.REQUESTED;
    }

    public void assignDriver(Driver driver, double calculatedPrice){
        this.driver = driver;
        this.price = calculatedPrice;
        this.tripStatus = TripStatus.ACCEPTED;
        this.driver.setAvailable(false);
    }

    public void startTrip(){
        this.tripStatus= TripStatus.IN_PROGRESS;
    }

    public void completeTrip(){
        this.tripStatus = TripStatus.COMPLETED;
        this.driver.setAvailable(true);
    }

    public TripStatus getStatus() { return tripStatus; }
    public Location getSource() { return source; }
    public Location getDestination() { return destination; }
}
