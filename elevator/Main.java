import service.ElevatorService;
import strategy.NearestElevatorStrategy;
import models.Request;
import models.Direction;

public class Main {
    public static void main(String[] args) {
        System.out.println("Initialising Elevator System with 2 Lifts");

        ElevatorService system= new ElevatorService(2, new NearestElevatorStrategy());

        // 1. External Request: Someone on Floor 5 wants to go UP
        System.out.println("\n[Passenger on Floor 5 presses UP button]");
        system.acceptRequest(new Request(5, Direction.UP));

        // 2. Internal Request: The person enters Elevator 1 and presses 8
        System.out.println("[Passenger enters Lift 1 and presses Floor 8]");
        system.acceptRequest(new Request(8, 1)); 

        // 3. External Request: Someone on Floor 2 wants to go DOWN
        System.out.println("\n[Passenger on Floor 2 presses DOWN button]");
        system.acceptRequest(new Request(2, Direction.DOWN));

        // 4. Internal Request: The person enters Elevator 2 and presses 0 (Ground)
        System.out.println("[Passenger enters Lift 2 and presses Floor 0]");
        system.acceptRequest(new Request(0, 2));

        System.out.println("\n=== Simulating Elevator Movements ===");
        system.startElevators();
    }
}