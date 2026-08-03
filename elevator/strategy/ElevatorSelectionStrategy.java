package strategy;
import java.util.List;

import models.Elevator;
import models.Request;

public interface ElevatorSelectionStrategy {
    Elevator selectElevator(List<Elevator> elevators, Request request);
    
}
