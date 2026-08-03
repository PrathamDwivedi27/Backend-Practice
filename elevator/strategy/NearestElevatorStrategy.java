package strategy;
import models.Direction;
import models.Elevator;
import java.util.List;
import models.Request;
import models.ElevatorState;

public class NearestElevatorStrategy implements ElevatorSelectionStrategy {
    @Override
    public Elevator selectElevator(List<Elevator> elevators, Request request) {
        Elevator bestElevator=null;
        int minDistance= Integer.MAX_VALUE;

        for(Elevator elevator: elevators){
            int distance = Math.abs(elevator.getCurrentFloor()- request.getCurrentFloor());

            // 1. If the elevator is idle, its a good candidate
            if(elevator.getState()==ElevatorState.IDLE){
                if(distance<minDistance){
                    minDistance=distance;
                    bestElevator=elevator;
                }
            }

            // 2. If its is moving and in the same direction and is currently behind the requested floor
            else if(elevator.getDirection() == request.getDirection()){
                if(request.getDirection()==Direction.UP && elevator.getCurrentFloor()<=request.getCurrentFloor()){
                    if(distance<minDistance){
                        minDistance=distance;
                        bestElevator=elevator;
                    }
                }
                else if(request.getDirection()==Direction.DOWN && elevator.getCurrentFloor()>=request.getCurrentFloor()){
                    if(distance<minDistance){
                        minDistance=distance;
                        bestElevator=elevator;
                    }
                }
            }
        }

        // fallback
        if(bestElevator==null){
            bestElevator=elevators.get(0);  // first elevator
        }

        return bestElevator;
    }
}
