public class Elevator {
    private int id;
    private int currentFloor;
    private String direction;
    private boolean busy;

    public Elevator(int id) {
        this.id = id;
        this.currentFloor = 0;
        this.direction = "IDLE";
        this.busy = false;
    }

    public int getCurrentFloor() { return currentFloor; }
    public boolean isBusy() { return busy; }

    public void moveToFloor(int targetFloor) {
        busy = true;
        if (targetFloor > currentFloor) direction = "UP";
        else if (targetFloor < currentFloor) direction = "DOWN";
        else direction = "IDLE";

        System.out.println("Elevator " + id + " moving " + direction +
                " from " + currentFloor + " to " + targetFloor);

        currentFloor = targetFloor;

        System.out.println("Elevator " + id + " arrived at floor " + currentFloor);
        direction = "IDLE";
        busy = false;
    }
}
