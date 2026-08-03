package models;

public class Request {
    private RequestType type;

    // for External Requests
    private int currentFloor;
    private Direction direction;

    // for Internal Requests
    private int elevatorId;
    private int destinationFloor;


    // constructor for external request
    public Request(int currentFloor, Direction direction) {
        this.currentFloor=currentFloor;
        this.direction= direction;
    }

    // constructor for internal Request;
    public Request(int elevatorId, int destinationFloor) {
        this.elevatorId=elevatorId;
        this.destinationFloor=destinationFloor;
    }

    // getters and setters
    public RequestType getType() {
        return type;
    }
    public int getCurrentFloor() {
        return currentFloor;
    }
    public Direction getDirection() {
        return direction;
    }

    public int getElevatorId() {
        return elevatorId;
    }

    public int getDestinationFloor() {
        return destinationFloor;
    }
}
