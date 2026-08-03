package models;

public class ParkingSpot {
    private final String spotId;
    private final SpotType type;
    private SpotStatus status;
    private Vehicle vehicle;

    public ParkingSpot(String spotId, SpotType type) {
        this.spotId = spotId;
        this.type = type;
        this.status = SpotStatus.FREE;
    }

    public void parkVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.status = SpotStatus.OCCUPIED;
    }

    public void unparkVehicle() {
        this.vehicle = null;
        this.status = SpotStatus.FREE;
    }

    public String getSpotId() {
        return spotId;
    }

    public SpotType getType() {
        return type;
    }

    public SpotStatus getStatus() {
        return status;
    }

}
