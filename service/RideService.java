package service;

import model.Ride;
import data.DataStore;

public class RideService {

    public void addRide(String name, int capacity) {
        if (capacity <= 0) {
            System.out.println("Invalid capacity");
            return;
        }

        Ride ride = new Ride(name, capacity);
        DataStore.rides.put(ride.getId(), ride);

        System.out.println("Ride added successfully!");
    }

    public void viewRides() {
        if (DataStore.rides.isEmpty()) {
            System.out.println("No rides available");
            return;
        }

        for (Ride r : DataStore.rides.values()) {
            System.out.println("ID: " + r.getId() +
                    ", Name: " + r.getName() +
                    ", Capacity: " + r.getCapacity() +
                    ", Current: " + r.getCurrentCount() +
                    ", Status: " + r.getStatus());
        }
    }

    // 🔥 NEW METHOD (major improvement)
    public void showAvailableRidesWithPrice(int age) {
    if (DataStore.rides.isEmpty()) {
        System.out.println("No rides available");
        return;
    }

    System.out.println("\n--- Available Rides ---");

    for (Ride r : DataStore.rides.values()) {

        if (!r.getStatus().equals("OPEN")) continue;

        String availability = (r.getCurrentCount() < r.getCapacity()) ? "Available" : "Full";

        int price = (age < 12) ? 100 : 200;

        System.out.println(
                "ID: " + r.getId() +
                " | Name: " + r.getName() +
                " | Price: " + price +
                " | Seats: " + r.getCurrentCount() + "/" + r.getCapacity() +
                " | " + availability
        );
    }
}

    public Ride getRide(int id) {
        return DataStore.rides.get(id);
    }
}