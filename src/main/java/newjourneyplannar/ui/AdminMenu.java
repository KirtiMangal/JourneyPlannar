package newjourneyplannar.ui;

import java.util.List;
import java.util.Scanner;
import javax.swing.SwingUtilities;
import newjourneyplannar.data.BookingManager;
import newjourneyplannar.data.DestinationManager;
import newjourneyplannar.models.Destination;

/**
 * AdminMenu provides command-line options for admin users.
 * Admins can add destinations, view destinations in a GUI table,
 * and view all bookings.
 */
public class AdminMenu {

    // Managers to handle data operations
    private final DestinationManager destinationManager;
    private final BookingManager bookingManager;

    /**
     * Constructor to initialize the admin menu with managers.
     */
    public AdminMenu(DestinationManager destinationManager, BookingManager bookingManager) {
        this.destinationManager = destinationManager;
        this.bookingManager = bookingManager;
    }

    /**
     * Main admin menu handler that displays options and processes user input.
     */
    public void handleAdminMenu(Scanner scanner) {
        boolean running = true;

        while (running) {
            // Display admin menu options
            System.out.println("\n====================");
            System.out.println("Admin Menu:");
            System.out.println("1. Add Destination");
            System.out.println("2. View All Destinations");
            System.out.println("3. View All Bookings");
            System.out.println("4. Logout");
            System.out.print("Choose an option: ");

            // Get user input for menu selection
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline after number input

            // Handle each option based on user input
            switch (choice) {
                case 1:
                    // Add new destination
                    addDestination(scanner);
                    break;

                case 2:
                    // Fetch all destinations and show them in a Swing table (GUI)
                    List<Destination> destinations = destinationManager.getAllDestinations();
                    SwingUtilities.invokeLater(() -> {
                        TableView view = new TableView(destinations);
                        view.setVisible(true);
                    });
                    break;

                case 3:
                    // View all bookings (console output)
                    bookingManager.viewBookings();
                    break;

                case 4:
                    // Exit the admin menu
                    running = false;
                    System.out.println("Logging out from admin...");
                    break;

                default:
                    // Handle invalid input
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    /**
     * Prompts the admin to input details of a new destination and adds it to the system.
     */
    private void addDestination(Scanner scanner) {
        // Get destination details from admin
        System.out.print("Enter Destination Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter City: ");
        String city = scanner.nextLine();

        System.out.print("Enter Description: ");
        String description = scanner.nextLine();

        System.out.print("Enter Cost: ");
        int cost = scanner.nextInt();

        System.out.print("Enter Time (in hours): ");
        int time = scanner.nextInt();

        System.out.print("Enter Distance (in km): ");
        int distance = scanner.nextInt();
        scanner.nextLine(); // Consume leftover newline

        // Create a new Destination object and save it
        Destination destination = new Destination(name, city, description, cost, time, distance);
        destinationManager.addDestination(destination);

        // Confirmation message
        System.out.println("Destination added successfully!");
    }
}
