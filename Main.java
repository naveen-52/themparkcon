import service.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        VisitorService visitorService = new VisitorService();
        RideService rideService = new RideService();
        TicketService ticketService = new TicketService();

        // 🔥 ADMIN LOGIN
        boolean isAdmin = false;

        System.out.println("1. Admin Login");
        System.out.println("2. User Mode");
        System.out.print("Enter choice: ");
        int mode = sc.nextInt();

        if (mode == 1) {
            sc.nextLine();
            System.out.print("Enter password: ");
            String pass = sc.nextLine();

            if (pass.equals("admin123")) {
                isAdmin = true;
                System.out.println("Admin login successful");
            } else {
                System.out.println("Wrong password");
                return;
            }
        }

        while (true) {

            System.out.println("\n===== THEME PARK SYSTEM =====");

            if (isAdmin) {
                System.out.println("1. Add Visitor");
                System.out.println("2. View Visitors");
                System.out.println("3. Add Ride");
                System.out.println("4. View Rides");
                System.out.println("5. Book Ticket");
                System.out.println("6. View Tickets");
                System.out.println("7. Reports");
                System.out.println("8. Exit");
                System.out.println("9. Switch Mode");
            } else {
                System.out.println("1. View Visitors");
                System.out.println("2. View Rides");
                System.out.println("3. Book Ticket");
                System.out.println("4. View Tickets");
                System.out.println("5. Exit");
            }

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                // 🔥 ADMIN + USER
                case 1:
                    if (!isAdmin) {
                        visitorService.viewVisitors();
                        break;
                    }
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter age: ");
                    int age = sc.nextInt();

                    visitorService.addVisitor(name, age);
                    break;

                case 2:
                    if (!isAdmin) {
                        rideService.viewRides();
                        break;
                    }
                    visitorService.viewVisitors();
                    break;

                case 3:
                    if (!isAdmin) {
                        // USER → Book Ticket
                        System.out.println("\n==============================");
                        System.out.println("        BOOK TICKET");
                        System.out.println("==============================");

                        System.out.println("\nStep 1: Select Visitor");
                        System.out.println("----------------------");
                        visitorService.showVisitorsShort();

                        System.out.print("\nEnter Visitor ID: ");
                        int vId = sc.nextInt();

                        var visitor = visitorService.getVisitor(vId);

                        if (visitor == null) {
                            System.out.println("Invalid visitor ID");
                            break;
                        }

                        int visitorAge = visitor.getAge();
                        int price = (visitorAge < 12) ? 100 : 200;

                        System.out.println("\nStep 2: Select Ride");
                        System.out.println("-------------------");
                        rideService.showAvailableRidesWithPrice(visitorAge);

                        System.out.print("\nEnter Ride ID: ");
                        int rId = sc.nextInt();

                        System.out.println("\nStep 3: Confirmation");
                        System.out.println("-------------------");
                        System.out.println("Ticket Price: ₹" + price);

                        System.out.print("Confirm booking? (yes/no): ");
                        sc.nextLine();
                        String confirm = sc.nextLine();

                        if (!confirm.equalsIgnoreCase("yes")) {
                            System.out.println("Booking cancelled");
                            break;
                        }

                        ticketService.bookTicket(vId, rId);
                        break;
                    }

                    // ADMIN → Add Ride
                    sc.nextLine();
                    System.out.print("Enter ride name: ");
                    String rideName = sc.nextLine();

                    System.out.print("Enter capacity: ");
                    int cap = sc.nextInt();

                    rideService.addRide(rideName, cap);
                    break;

                case 4:
                    if (!isAdmin) {
                        ticketService.viewTickets();
                        break;
                    }
                    rideService.viewRides();
                    break;

                case 5:
                    if (!isAdmin) {
                        System.exit(0);
                    }

                    // ADMIN → Book Ticket
                    System.out.println("\n==============================");
                    System.out.println("        BOOK TICKET");
                    System.out.println("==============================");

                    System.out.println("\nStep 1: Select Visitor");
                    System.out.println("----------------------");
                    visitorService.showVisitorsShort();

                    System.out.print("\nEnter Visitor ID: ");
                    int vId = sc.nextInt();

                    var visitor = visitorService.getVisitor(vId);

                    if (visitor == null) {
                        System.out.println("Invalid visitor ID");
                        break;
                    }

                    int visitorAge = visitor.getAge();
                    int price = (visitorAge < 12) ? 100 : 200;

                    System.out.println("\nStep 2: Select Ride");
                    System.out.println("-------------------");
                    rideService.showAvailableRidesWithPrice(visitorAge);

                    System.out.print("\nEnter Ride ID: ");
                    int rId = sc.nextInt();

                    System.out.println("\nStep 3: Confirmation");
                    System.out.println("-------------------");
                    System.out.println("Ticket Price: ₹" + price);

                    System.out.print("Confirm booking? (yes/no): ");
                    sc.nextLine();
                    String confirm = sc.nextLine();

                    if (!confirm.equalsIgnoreCase("yes")) {
                        System.out.println("Booking cancelled");
                        break;
                    }

                    ticketService.bookTicket(vId, rId);
                    break;

                case 6:
                    if (!isAdmin) {
                        System.out.println("Invalid choice");
                        break;
                    }
                    ticketService.viewTickets();
                    break;

                case 7:
                    if (!isAdmin) {
                        System.out.println("Invalid choice");
                        break;
                    }
                    ReportService reportService = new ReportService();
                    reportService.showReports();
                    break;

                case 8:
                    System.exit(0);

                case 9:
    sc.nextLine();

    System.out.println("1. Switch to Admin");
    System.out.println("2. Switch to User");

    int modeChoice = sc.nextInt();

    if (modeChoice == 1) {
        sc.nextLine();
        System.out.print("Enter admin password: ");
        String pass = sc.nextLine();

        if (pass.equals("admin123")) {
            isAdmin = true;
            System.out.println("Switched to Admin mode");
        } else {
            System.out.println("Wrong password");
        }
    } else if (modeChoice == 2) {
        isAdmin = false;
        System.out.println("Switched to User mode");
    } else {
        System.out.println("Invalid choice");
    }

    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}