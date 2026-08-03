package models;

public class Driver {
    private final String id;
    private String name;
    private Vehicle vehicle;
    private boolean isAvailable;
    private Location currentLocation;

    public Driver(String id, String name, Vehicle vehicle){
        this.id = id;
        this.name = name;
        this.vehicle = vehicle;
        this.isAvailable = true;
    }

    public String getId() { return id; }
    public String getName() { return name;}
    public Vehicle getVehicle() { return vehicle; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    public Location getCurrentLocation(){ return currentLocation;}
    public void setCurrentLocation(Location currentLocation) {this.currentLocation = currentLocation;}
    
}
