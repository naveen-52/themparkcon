package model;
import java.util.LinkedList;
import java.util.Queue;
public class Ride {
    private static int counter = 1;

    private int id;
    private String name;
    private int capacity;
    private int currentCount;
    private String status; // OPEN / CLOSED

    public Ride(String name, int capacity) {
        this.id = counter++;
        this.name = name;
        this.capacity = capacity;
        this.currentCount = 0;
        this.status = "OPEN";
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCurrentCount() {
        return currentCount;
    }

    public void incrementCount() {
        this.currentCount++;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    private Queue<Integer> waitingQueue = new LinkedList<>();

public Queue<Integer> getWaitingQueue() {
    return waitingQueue;
}

public void setCurrentCount(int i) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'setCurrentCount'");
}
}