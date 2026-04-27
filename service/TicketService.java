package service;

import model.*;
import data.DataStore;

public class TicketService {

    public void bookTicket(int visitorId, int rideId) {

        Visitor visitor = DataStore.visitors.get(visitorId);
        Ride ride = DataStore.rides.get(rideId);

        if (visitor == null) {
            System.out.println("Visitor not found");
            return;
        }

        if (ride == null) {
            System.out.println("Ride not found");
            return;
        }

        if (!ride.getStatus().equals("OPEN")) {
            System.out.println("Ride is closed");
            return;
        }

        // 🔥 Queue logic
        if (ride.getCurrentCount() >= ride.getCapacity()) {

            ride.getWaitingQueue().add(visitorId);

            System.out.println("Ride is full. Added to waiting queue.");
            return;
        }

        int price = calculatePrice(visitor.getAge());

        Ticket ticket = new Ticket(visitorId, rideId, price);
        DataStore.tickets.add(ticket);

        ride.incrementCount();

        System.out.println("Ticket booked successfully!");
    }

    private int calculatePrice(int age) {
        return (age < 12) ? 100 : 200;
    }

    public void processQueue(Ride ride) {

        if (!ride.getWaitingQueue().isEmpty() &&
            ride.getCurrentCount() < ride.getCapacity()) {

            int nextVisitorId = ride.getWaitingQueue().poll();

            Ticket ticket = new Ticket(nextVisitorId, ride.getId(), 200);

            DataStore.tickets.add(ticket);
            ride.incrementCount();

            System.out.println("Queue processed: Visitor " + nextVisitorId + " got ticket");
        }
    }

    public void cancelTicket(int ticketId) {

        Ticket ticketToRemove = null;

        for (Ticket t : DataStore.tickets) {
            if (t.getTicketId() == ticketId) {
                ticketToRemove = t;
                break;
            }
        }

        if (ticketToRemove == null) {
            System.out.println("Ticket not found");
            return;
        }

        // Get ride
        Ride ride = DataStore.rides.get(ticketToRemove.getRideId());

        // Remove ticket
        DataStore.tickets.remove(ticketToRemove);

        // Reduce count
        ride.setCurrentCount(ride.getCurrentCount() - 1);

        System.out.println("Ticket cancelled successfully!");

        // 🔥 process queue AFTER freeing seat
        processQueue(ride);
    }

    public void viewTickets() {
        if (DataStore.tickets.isEmpty()) {
            System.out.println("No tickets found");
            return;
        }

        for (Ticket t : DataStore.tickets) {
            System.out.println(t);
        }
    }

    public int previewPrice(int visitorId) {
        Visitor v = DataStore.visitors.get(visitorId);

        if (v == null) return -1;

        return (v.getAge() < 12) ? 100 : 200;
    }
}