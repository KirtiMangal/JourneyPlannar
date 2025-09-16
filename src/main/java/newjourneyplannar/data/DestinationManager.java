// package newjourneyplannar.data;

// import newjourneyplannar.models.Destination;
// import newjourneyplannar.storage.Datastore;

// import java.sql.*;
// import java.util.ArrayList;
// import java.util.List;
// import java.util.Scanner;

// public class DestinationManager {

//     private static final String DB_URL = "jdbc:mysql://localhost:3306/journeydb";
//     private static final String USER = "root";
//     private static final String PASS = "root";

//     // Add a destination to both the in-memory datastore and the database
//     public void addDestination(Destination destination) {
//         Datastore.getInstance().addDestination(destination);
//         saveDestinationToDB(destination);
//         System.out.println("Destination added: " + destination.getName());
//     }

//     // View all destinations stored in the database
//     public void viewAllDestinations() {
//         List<Destination> destinations = getDestinations();

//         System.out.println("\n========= Available Destinations =========");

//         if (destinations.isEmpty()) {
//             System.out.println("No destinations available.");
//             return;
//         }

//         for (int i = 0; i < destinations.size(); i++) {
//             Destination d = destinations.get(i);
//             System.out.printf("%d. %s (%s)\n", i + 1, d.getName(), d.getLocation());
//             System.out.printf("   %s\n", d.getDescription());
//             System.out.printf("   ₹%.2f    %d hr   %d km\n", d.getCost(), d.getTime(), d.getDistance());
//             System.out.println("--------------------------------------------");
//         }
//     }

//     // Search for a destination by name
//     public void searchDestination() {
//         Scanner scanner = new Scanner(System.in);
//         System.out.print("? Enter destination name to search: ");
//         String input = scanner.nextLine().toLowerCase().trim();

//         List<Destination> allDestinations = getDestinations();
//         boolean found = false;

//         for (Destination dest : allDestinations) {
//             if (dest.getName().toLowerCase().contains(input)) {
//                 System.out.println("Found: " + dest.getName() + " - " + dest.getLocation());
//                 System.out.println("Description: " + dest.getDescription());
//                 System.out.printf(" ₹%.2f | %d hr | %d km\n", dest.getCost(), dest.getTime(), dest.getDistance());
//                 System.out.println("------------------------------------------------");
//                 found = true;
//             }
//         }

//         if (!found) {
//             System.out.println("No matching destination found.");
//         }
//     }

//     // Save a destination to the database (avoiding duplicates)
//     private void saveDestinationToDB(Destination destination) {
//         try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {

//             String checkQuery = "SELECT COUNT(*) FROM destinations WHERE LOWER(name) = ?";
//             try (PreparedStatement checkStmt = connection.prepareStatement(checkQuery)) {
//                 checkStmt.setString(1, destination.getName().toLowerCase().trim());
//                 ResultSet rs = checkStmt.executeQuery();

//                 if (rs.next() && rs.getInt(1) > 0) {
//                     System.out.println("⚠️ Destination already exists in the database: " + destination.getName());
//                     return;
//                 }
//             }

//             String insertQuery = "INSERT INTO destinations (name, location, description, cost, time, distance) VALUES (?, ?, ?, ?, ?, ?)";
//             try (PreparedStatement insertStmt = connection.prepareStatement(insertQuery)) {
//                 insertStmt.setString(1, destination.getName().trim());
//                 insertStmt.setString(2, destination.getLocation().trim());
//                 insertStmt.setString(3, destination.getDescription().trim());
//                 insertStmt.setDouble(4, destination.getCost());  // ✅ double instead of int
//                 insertStmt.setInt(5, destination.getTime());
//                 insertStmt.setInt(6, destination.getDistance());

//                 insertStmt.executeUpdate();
//                 System.out.println("Destination saved to the database: " + destination.getName());
//             }

//         } catch (SQLException e) {
//             System.err.println("Error while saving destination: " + destination.getName());
//             e.printStackTrace();
//         }
//     }

//     // Fetch all destinations from the database
//     public List<Destination> fetchDestinationsFromDB() {
//         List<Destination> destinations = new ArrayList<>();

//         try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
//             String query = "SELECT * FROM destinations";
//             try (
//                 Statement statement = connection.createStatement();
//                 ResultSet resultSet = statement.executeQuery(query)
//             ) {
//                 while (resultSet.next()) {
//                     String name = resultSet.getString("name");
//                     String location = resultSet.getString("location");
//                     String description = resultSet.getString("description");
//                     double cost = resultSet.getDouble("cost");
//                     int time = resultSet.getInt("time");
//                     int distance = resultSet.getInt("distance");

//                     Destination destination = new Destination(name, location, description, cost, time, distance);
//                     destinations.add(destination);
//                 }
//             }
//         } catch (SQLException e) {
//             e.printStackTrace();
//         }

//         return destinations;
//     }

//     // Get destinations (fetch from the database)
//     public List<Destination> getDestinations() {
//         return fetchDestinationsFromDB();
//     }

//     // ✅ Implemented properly
//     public List<Destination> getAllDestinations() {
//         return fetchDestinationsFromDB();
//     }
// }

// package newjourneyplannar.data;

// import newjourneyplannar.models.Destination;
// import newjourneyplannar.storage.Datastore;

// import java.sql.*;
// import java.util.ArrayList;
// import java.util.List;
// import java.util.Scanner;

// public class DestinationManager {

//     private static final String DB_URL = "jdbc:mysql://localhost:3306/journeydb";
//     private static final String USER = "root";
//     private static final String PASS = "root";

//     // ✅ Add a destination to both the in-memory datastore and the database
//     public void addDestination(Destination destination) {
//         Datastore.getInstance().addDestination(destination);
//         saveDestinationToDB(destination);
//         System.out.println("Destination added: " + destination.getName());
//     }

//     // ✅ View all destinations (now using DB fetch)
//     public void viewAllDestinations() {
//         List<Destination> destinations = fetchDestinationsFromDB();

//         System.out.println("\n========= Available Destinations =========");

//         if (destinations.isEmpty()) {
//             System.out.println("No destinations available.");
//             return;
//         }

//         for (int i = 0; i < destinations.size(); i++) {
//             Destination d = destinations.get(i);
//             System.out.printf("%d. %s (%s)\n", i + 1, d.getName(), d.getLocation());
//             System.out.printf("   %s\n", d.getDescription());
//             System.out.printf("   ₹%.2f    %d hr   %d km\n", d.getCost(), d.getTime(), d.getDistance());
//             System.out.println("--------------------------------------------");
//         }
//     }

//     // ✅ Search for a destination by name (case-insensitive)
//     public void searchDestination() {
//         Scanner scanner = new Scanner(System.in);
//         System.out.print("? Enter destination name to search: ");
//         String input = scanner.nextLine().toLowerCase().trim();

//         List<Destination> allDestinations = fetchDestinationsFromDB();
//         boolean found = false;

//         for (Destination dest : allDestinations) {
//             if (dest.getName().toLowerCase().contains(input)) {
//                 System.out.println("Found: " + dest.getName() + " - " + dest.getLocation());
//                 System.out.println("Description: " + dest.getDescription());
//                 System.out.printf(" ₹%.2f | %d hr | %d km\n", dest.getCost(), dest.getTime(), dest.getDistance());
//                 System.out.println("------------------------------------------------");
//                 found = true;
//             }
//         }

//         if (!found) {
//             System.out.println("No matching destination found.");
//         }
//     }

//     // ✅ Save a destination to the database (avoiding duplicates)
//     private void saveDestinationToDB(Destination destination) {
//         try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {

//             // check duplicate
//             String checkQuery = "SELECT COUNT(*) FROM destinations WHERE LOWER(name) = ?";
//             try (PreparedStatement checkStmt = connection.prepareStatement(checkQuery)) {
//                 checkStmt.setString(1, destination.getName().toLowerCase().trim());
//                 ResultSet rs = checkStmt.executeQuery();

//                 if (rs.next() && rs.getInt(1) > 0) {
//                     System.out.println("⚠️ Destination already exists in the database: " + destination.getName());
//                     return;
//                 }
//             }

//             // insert if not duplicate
//             String insertQuery = "INSERT INTO destinations (name, location, description, cost, time, distance) VALUES (?, ?, ?, ?, ?, ?)";
//             try (PreparedStatement insertStmt = connection.prepareStatement(insertQuery)) {
//                 insertStmt.setString(1, destination.getName().trim());
//                 insertStmt.setString(2, destination.getLocation().trim());
//                 insertStmt.setString(3, destination.getDescription().trim());
//                 insertStmt.setDouble(4, destination.getCost());
//                 insertStmt.setInt(5, destination.getTime());
//                 insertStmt.setInt(6, destination.getDistance());

//                 insertStmt.executeUpdate();
//                 System.out.println("✅ Destination saved to the database: " + destination.getName());
//             }

//         } catch (SQLException e) {
//             System.err.println("❌ Error while saving destination: " + destination.getName());
//             e.printStackTrace();
//         }
//     }

//     // ✅ Fetch all destinations from the database
//     public List<Destination> fetchDestinationsFromDB() {
//         List<Destination> destinations = new ArrayList<>();

//         try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
//             String query = "SELECT * FROM destinations";
//             try (Statement statement = connection.createStatement();
//                  ResultSet resultSet = statement.executeQuery(query)) {

//                 while (resultSet.next()) {
//                     String name = resultSet.getString("name");
//                     String location = resultSet.getString("location");
//                     String description = resultSet.getString("description");
//                     double cost = resultSet.getDouble("cost");
//                     int time = resultSet.getInt("time");
//                     int distance = resultSet.getInt("distance");

//                     Destination destination = new Destination(name, location, description, cost, time, distance);
//                     destinations.add(destination);
//                 }
//             }
//         } catch (SQLException e) {
//             e.printStackTrace();
//         }

//         return destinations;
//     }

//     // ✅ Wrapper for fetching
//     public List<Destination> getDestinations() {
//         return fetchDestinationsFromDB();
//     }

//     // ✅ Same as above, just keeping your method
//     public List<Destination> getAllDestinations() {
//         return fetchDestinationsFromDB();
//     }
// }

package newjourneyplannar.data;

import newjourneyplannar.models.Destination;
import newjourneyplannar.repository.DestinationRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DestinationManager {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/journeydb";
    private static final String USER = "root";
    private static final String PASS = "root";

    private final DestinationRepository destinationRepository = new DestinationRepository();

    // Add a destination (only DB duplicates checked)
    public void addDestination(Destination destination) {
        if (isDestinationInDB(destination.getName())) {
            System.out.println("⚠️ Destination already exists in the database: " + destination.getName());
            return;
        }

        saveDestinationToDB(destination);
        System.out.println("✅ Destination added: " + destination.getName());
    }

    private boolean isDestinationInDB(String name) {
        String query = "SELECT COUNT(*) FROM destinations WHERE LOWER(name) = ?";
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, name.toLowerCase().trim());
            ResultSet rs = stmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                return true;
            }
        } catch (SQLException e) {
            System.err.println("❌ Error checking destination in DB: " + name);
            e.printStackTrace();
        }
        return false;
    }

    // View all destinations (repository + DB)
    public void viewAllDestinations() {
        List<Destination> allDestinations = getAllDestinations();

        System.out.println("\n========= Available Destinations =========");

        if (allDestinations.isEmpty()) {
            System.out.println("No destinations available.");
            return;
        }

        int index = 1;
        for (Destination d : allDestinations) {
            System.out.printf("%d. %s (%s)\n", index++, d.getName(), d.getLocation());
            System.out.printf("   %s\n", d.getDescription());
            System.out.printf("   ₹%.2f    %d hr   %d km\n", d.getCost(), d.getTime(), d.getDistance());
            System.out.println("--------------------------------------------");
        }
    }

    public void searchDestination() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("? Enter destination name to search: ");
        String input = scanner.nextLine().toLowerCase().trim();

        List<Destination> allDestinations = getAllDestinations();
        boolean found = false;

        for (Destination dest : allDestinations) {
            if (dest.getName().toLowerCase().contains(input)) {
                System.out.println("Found: " + dest.getName() + " - " + dest.getLocation());
                System.out.println("Description: " + dest.getDescription());
                System.out.printf(" ₹%.2f | %d hr | %d km\n", dest.getCost(), dest.getTime(), dest.getDistance());
                System.out.println("------------------------------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching destination found.");
        }
    }

    private void saveDestinationToDB(Destination destination) {
        String insertQuery = "INSERT INTO destinations (name, location, description, cost, time, distance) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement insertStmt = connection.prepareStatement(insertQuery)) {

            insertStmt.setString(1, destination.getName().trim());
            insertStmt.setString(2, destination.getLocation().trim());
            insertStmt.setString(3, destination.getDescription().trim());
            insertStmt.setDouble(4, destination.getCost());
            insertStmt.setInt(5, destination.getTime());
            insertStmt.setInt(6, destination.getDistance());

            insertStmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("❌ Error while saving destination: " + destination.getName());
            e.printStackTrace();
        }
    }

    public List<Destination> fetchDestinationsFromDB() {
        List<Destination> destinations = new ArrayList<>();
        String query = "SELECT * FROM destinations";

        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Destination destination = new Destination(
                        rs.getString("name"),
                        rs.getString("location"),
                        rs.getString("description"),
                        rs.getDouble("cost"),
                        rs.getInt("time"),
                        rs.getInt("distance")
                );
                destinations.add(destination);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error fetching destinations from DB");
            e.printStackTrace();
        }

        return destinations;
    }

    // Fetch only DB destinations
    public List<Destination> getDestinations() {
        return fetchDestinationsFromDB();
    }

    // Fetch repository + DB destinations
    public List<Destination> getAllDestinations() {
        List<Destination> allDestinations = new ArrayList<>();
        allDestinations.addAll(destinationRepository.getAllDestinations()); 
        allDestinations.addAll(fetchDestinationsFromDB());
        return allDestinations;
    }
}