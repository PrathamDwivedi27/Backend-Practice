package models;
import java.util.PriorityQueue;
import java.util.Collections;

public class Elevator {
    private int id;     // lift1 or lift 2
    private int currentFloor;

    private Direction direction;    // UP, Down, None
    private ElevatorState state;    // IDLE , Moving

    // two priority queue
    /*
    The upStops queue is a Min-Heap. If the lift is at floor 2 and needs to go to 5 and 7, it should stop at 5 first (lowest number).

    The downStops queue is a Max-Heap. If the lift is at floor 8 and needs to go to 4 and 2, it should stop at 4 first (highest number).

    */

    private PriorityQueue<Integer> upStops;
    private PriorityQueue<Integer> downStops;

    public Elevator(int id) {
        this.id=id;
        this.currentFloor=0;
        this.direction=Direction.NONE;
        this.state=ElevatorState.IDLE;
        this.upStops= new PriorityQueue<>();
        this.downStops= new PriorityQueue<>(Collections.reverseOrder());

    }

    public void addUpStops(int floor) {
        if(!upStops.contains(floor)){
            upStops.offer(floor);
        }
    }

    public void addDownStops(int floor){
        if(!downStops.contains(floor)){
            downStops.offer(floor);
        }
    }

    // getters and setters
    public int getId() {
        return id;
    }
    public int getCurrentFloor() {
        return currentFloor;
    }
    public Direction getDirection() {
        return direction;
    }
    public ElevatorState getState() {
        return state;
    }
    public PriorityQueue<Integer> getUpStops() {
        return upStops;
    }
    public PriorityQueue<Integer> getDownStops() {
        return downStops;
    }

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    public void setState(ElevatorState state) {
        this.state = state;
    }
}
