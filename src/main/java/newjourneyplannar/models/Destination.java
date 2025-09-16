package newjourneyplannar.models;

/**
 * Represents a travel destination with its relevant details such as name, location, description,
 * cost, time required, and distance.
 */
public class Destination {
    private int id;                 // Optional internal identifier
    private String name;           // Name of the destination
    private String location;       // Location or city of the destination
    private String description;    // Description about the destination
    private double cost;           // Cost of traveling to this destination
    private int time;              // Estimated travel time in hours
    private int distance;          // Distance to the destination in kilometers

    /**
     * Constructor to initialize a destination (excluding ID).
     *
     * @param name        The name of the destination.
     * @param location    The location or city of the destination.
     * @param description A brief description of the destination.
     * @param cost        The cost to travel to this destination.
     * @param time        Estimated travel time in hours.
     * @param distance    Distance in kilometers.
     */
    public Destination(String name, String location, String description, double cost, int time, int distance) {
        this.name = name;
        this.location = location;
        this.description = description;
        this.cost = cost;
        this.time = time;
        this.distance = distance;
    }

    // Getters

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getDescription() {
        return description;
    }

    public double getCost() {
        return cost;
    }

    public int getTime() {
        return time;
    }

    public int getDistance() {
        return distance;
    }

    // You can optionally include a setter for ID if needed by DB
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Returns a formatted string representation of the destination.
     */
    @Override
    public String toString() {
        return name + " (" + location + ")\n" +
               "Description: " + description + "\n" +
               "Cost: ₹" + cost + " | Time: " + time + " hrs | Distance: " + distance + " km\n";
    }

    /**
     * Legacy placeholder method; remove or implement if needed.
     *
     * @throws UnsupportedOperationException if called.
     */
    public Object getCity() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
