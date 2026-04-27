package model;

public class Ticket {
    private static int counter = 1;

    private int ticketId;
    private int visitorId;
    private int rideId;
    private int price;

    public Ticket(int visitorId, int rideId, int price) {
        this.ticketId = counter++;
        this.visitorId = visitorId;
        this.rideId = rideId;
        this.price = price;
    }

    public int getTicketId() {
        return ticketId;
    }

    public int getVisitorId() {
        return visitorId;
    }

    public int getRideId() {
        return rideId;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Ticket ID: " + ticketId +
               ", Visitor ID: " + visitorId +
               ", Ride ID: " + rideId +
               ", Price: " + price;
    }
}