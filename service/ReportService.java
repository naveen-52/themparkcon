package service;

import data.DataStore;
import model.*;

public class ReportService {

    public void showReports() {

        System.out.println("\n==============================");
        System.out.println("           REPORTS");
        System.out.println("==============================");

        // Total Visitors
        System.out.println("Total Visitors: " + DataStore.visitors.size());

        // Total Tickets
        System.out.println("Total Tickets Sold: " + DataStore.tickets.size());

        // Total Revenue
        int revenue = 0;
        for (Ticket t : DataStore.tickets) {
            revenue += t.getPrice();
        }
        System.out.println("Total Revenue: ₹" + revenue);

        // Ride-wise bookings
        System.out.println("\nRide-wise Bookings:");

        for (Ride r : DataStore.rides.values()) {

            int count = 0;

            for (Ticket t : DataStore.tickets) {
                if (t.getRideId() == r.getId()) {
                    count++;
                }
            }

            System.out.println(r.getName() + " → " + count + " bookings");
        }
    }
}