import java.util.*;

public class Building {
    private List<Elevator> elevators;

    public Building(int numElevators) {
        elevators = new ArrayList<>();
        for (int i = 1; i <= numElevators; i++) {
            elevators.add(new Elevator(i));
        }
    }

    public void handleRequest(Request r) {
        Elevator selected = null;
        int minDistance = Integer.MAX_VALUE;

        for (Elevator e : elevators) {
            if (!e.isBusy()) {
                int distance = Math.abs(e.getCurrentFloor() - r.getFloor());
                if (distance < minDistance) {
                    minDistance = distance;
                    selected = e;
                }
            }
        }

        if (selected != null) {
            selected.moveToFloor(r.getFloor());
        } else {
            System.out.println("All elevators busy. Request to floor " + r.getFloor() + " is waiting...");
        }
    }
}
