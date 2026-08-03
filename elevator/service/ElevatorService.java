package service;
import models.Direction;
import models.Elevator;
import models.ElevatorState;
import models.Request;
import models.RequestType;
import strategy.ElevatorSelectionStrategy;

import java.util.ArrayList;
import java.util.List;

public class ElevatorService {
    public List<Elevator> elevators;

    private ElevatorSelectionStrategy selectionStrategy;

    public ElevatorService(int numElevators, ElevatorSelectionStrategy selectionStrategy) {
        this.elevators=new ArrayList<>();
        this.selectionStrategy=selectionStrategy;

        for(int i=1;i<=numElevators;i++){
            elevators.add(new Elevator(i));
        }
    }

    // Single entry point for all the requests
    public void acceptRequest(Request request){
        Elevator targetElevator;

        // if request type is internal , we know the elevator then
        if(request.getType() == RequestType.INTERNAL){
            targetElevator= elevators.get(request.getElevatorId()-1);
            addStopToElevator(targetElevator, request.getDestinationFloor());
        }

        else {
            targetElevator = selectionStrategy.selectElevator(elevators, request);
            addStopToElevator(targetElevator, request.getCurrentFloor());
        }
    }

    private void addStopToElevator(Elevator elevator, int targetFloor){
        // figure out if this stop requires the elevator to go up or down
        if(targetFloor > elevator.getCurrentFloor()){
            elevator.addUpStops(targetFloor);
            if(elevator.getState()==ElevatorState.IDLE){
                elevator.setState(ElevatorState.MOVING);
                elevator.setDirection(Direction.UP);
            }
            
        }
        else if(targetFloor < elevator.getCurrentFloor()){
            elevator.addDownStops(targetFloor);
            if(elevator.getState()==ElevatorState.IDLE){
                elevator.setState(ElevatorState.MOVING);
                elevator.setDirection(Direction.DOWN);
            }
            
        }

        System.out.println("Elevator "+elevator.getId()+" is now moving to floor "+targetFloor);
    }

    // Method to simulate the movement of elevators 
    public void startElevators(){
        for (Elevator elevator: elevators){
            if(elevator.getState() == ElevatorState.MOVING){
                processElevator(elevator);
            }
        }
    }

    private void processElevator(Elevator elevator) {
        System.out.println("\n--- Starting Elevator " + elevator.getId() + " ---");

        while (!elevator.getUpStops().isEmpty() || !elevator.getDownStops().isEmpty()){

            if(elevator.getDirection()==Direction.UP){
                if(!elevator.getUpStops().isEmpty()){
                    int nextFloor=elevator.getUpStops().poll();
                    System.out.println("Elevator "+elevator.getId()+" is moving up to floor "+nextFloor);
                    elevator.setCurrentFloor(nextFloor);
                }
                else {
                    // reached the top requested floor switch the direction if there are down stops
                    elevator.setDirection(Direction.DOWN);
                }
            }
            

            else if(elevator.getDirection()==Direction.DOWN){
                if(!elevator.getDownStops().isEmpty()){
                    int nextFloor=elevator.getDownStops().poll();
                    System.out.println("Elevator "+elevator.getId()+" is moving down to floor "+nextFloor);
                    elevator.setCurrentFloor(nextFloor);
                }
                else {
                    // reached the top requested floor switch the direction if there are down stops
                    elevator.setDirection(Direction.UP);
                }
            }
            
        }

        // once empty , reset the elevator to idle
        elevator.setState(ElevatorState.IDLE);
        elevator.setDirection(Direction.NONE);
        System.out.println("Elevator "+elevator.getId()+" is now idle at floor "+elevator.getCurrentFloor());
    }

    
}
