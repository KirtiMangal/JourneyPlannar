//package newjourneyplannar.utils;
//
//import java.util.List;
//import java.util.Scanner;
//import newjourneyplannar.models.Destination;
//import newjourneyplannar.storage.Datastore;
//
///**
// * Utility class for searching destinations in the Journey Planner.
// */
//public class SearchUtils {
//
//    /**
//     * Allows user to search for a destination by name (case-insensitive).
//     *
//     * @param scanner Scanner object for reading user input (passed from main program)
//     */
//    public static void searchDestination(Scanner scanner) {
//        // Ask user to enter a destination name to search
//        System.out.print("Enter destination name to search: ");
//        String input = scanner.nextLine().toLowerCase().trim(); // Convert input to lowercase and trim spaces
//
//        // Fetch the list of all available destinations from the Datastore
//        List<Destination> allDestinations = Datastore.getInstance().getDestinations();
//        boolean found = false; // Flag to track if any destination matches
//
//        // If there are no destinations in the system
//        if (allDestinations.isEmpty()) {
//            System.out.println("No destinations available to search.");
//            return;
//        }
//
//        // Loop through each destination to check for matches
//        for (Destination dest : allDestinations) {
//            // Compare destination name (case-insensitive and partial match allowed)
//            if (dest.getName().toLowerCase().contains(input)) {
//                System.out.println(dest); // Print matching destination
//                found = true;
//            }
//        }
//
//        // If no matches were found
//        if (!found) {
//            System.out.println("No matching destination found.");
//        }
//    }
//}
