package newjourneyplannar.storage;

import newjourneyplannar.models.*;

import java.io.InputStream;
import java.sql.*;
import java.util.*;

/**
 * Singleton class to manage database connections and shared in-memory data.
 * Acts as the central access point for storing and retrieving users, bookings, routes, and destinations.
 */
public class Datastore {

    // Singleton instance
    private static final Datastore instance = new Datastore();

    // Thread-safe collections for in-memory caching
    private final List<Booking> bookingQueue = Collections.synchronizedList(new ArrayList<>());
    private final List<Route> routeList = Collections.synchronizedList(new ArrayList<>());
    private final Map<String, User> userMap = new HashMap<>();

    // JDBC Connection object (shared)
    public static Connection connection;

    // Private constructor for Singleton pattern
    private Datastore() {
        connectToDatabase();     // Establish connection on startup
        preloadDummyData();      // Optional: for early testing
    }

    /**
     * Access point for the singleton Datastore instance.
     */
    public static Datastore getInstance() {
        return instance;
    }

    /**
     * Establishes a connection to the MySQL database.
     * Reads credentials from application.properties (if available),
     * otherwise uses sensible defaults.
     */
    private void connectToDatabase() {
        String url = "jdbc:mysql://localhost:3306/journeydb?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "root"; // ⚠️ Move to env vars or config in production

        // Try to override with application.properties (if present)
        try (InputStream in = Datastore.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (in != null) {
                Properties props = new Properties();
                props.load(in);
                url = props.getProperty("spring.datasource.url", url);
                user = props.getProperty("spring.datasource.username", user);
                password = props.getProperty("spring.datasource.password", password);
            }
        } catch (Exception e) {
            System.err.println("⚠️ Could not read application.properties: " + e.getMessage());
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to MySQL database: " + url);
        } catch (Exception e) {
            System.err.println("❌ Failed to connect to database: " + e.getMessage());
            connection = null;
        }
    }

    /**
     * Optional dummy data for testing (comment out in production).
     */
    private void preloadDummyData() {
        // You can preload some sample data here if needed
    }

    /**
     * Retrieves all destinations from the MySQL database.
     * @return list of destinations fetched from database.
     */
    public List<Destination> getDestinations() {
        List<Destination> destinations = new ArrayList<>();
        if (connection == null) {
            System.err.println("❌ Cannot fetch destinations: No DB connection.");
            return destinations;
        }

        String query = "SELECT name, location, description, cost, time, distance FROM destinations";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                destinations.add(new Destination(
                        rs.getString("name"),
                        rs.getString("location"),
                        rs.getString("description"),
                        rs.getDouble("cost"),
                        rs.getInt("time"),
                        rs.getInt("distance")
                ));
            }

        } catch (SQLException e) {
            System.err.println("❌ Error fetching destinations: " + e.getMessage());
        }

        return destinations;
    }

    /**
     * Adds a new destination to the database.
     * @param destination the Destination object to insert.
     */
    public void addDestination(Destination destination) {
        if (connection == null) {
            System.err.println("❌ Cannot add destination: No DB connection.");
            return;
        }

        String query = "INSERT INTO destinations (name, location, description, cost, time, distance) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, destination.getName());
            stmt.setString(2, destination.getLocation());
            stmt.setString(3, destination.getDescription());
            stmt.setDouble(4, destination.getCost());
            stmt.setInt(5, destination.getTime());
            stmt.setInt(6, destination.getDistance());

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("✅ Destination added: " + destination.getName());
            }
        } catch (SQLException e) {
            System.err.println("❌ Error adding destination: " + e.getMessage());
        }
    }

    // ======== Other Shared Data Management Methods ========

    public List<Booking> getBookingQueue() {
        return new ArrayList<>(bookingQueue);
    }

    public List<Route> getRoutes() {
        return new ArrayList<>(routeList);
    }

    public Map<String, User> getUserMap() {
        return new HashMap<>(userMap);
    }

    public void addBooking(Booking booking) {
        bookingQueue.add(booking);
        System.out.println("📌 Booking added: " + booking.getBookingID());
    }

    public void addUser(User user) {
        userMap.put(user.getUsername(), user);
        System.out.println("👤 User added: " + user.getUsername());
    }

    public void loadData() {
        System.out.println("ℹ️ Data load simulated.");
    }

    public void saveData() {
        System.out.println("ℹ️ Data save simulated.");
    }
}