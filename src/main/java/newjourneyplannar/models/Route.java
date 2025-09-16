package newjourneyplannar.models;

/**
 * Represents a travel route between two destinations in the Journey Planner.
 * Contains details such as distance, estimated time, and cost of travel.
 */
public class Route {
    private Destination source;
    private Destination destination;
    private int distance; // in kilometers
    private int time;     // in hours
    private double cost;  // in local currency

    /**
     * Constructs a Route between two destinations.
     *
     * @param source      The starting destination.
     * @param destination The ending destination.
     * @param distance    Distance in kilometers.
     * @param time        Estimated travel time in hours.
     * @param cost        Estimated travel cost.
     */
    public Route(Destination source, Destination destination, int distance, int time, double cost) {
        this.source = source;
        this.destination = destination;
        this.distance = distance;
        this.time = time;
        this.cost = cost;
    }

    // Getters and Setters

    public Destination getSource() {
        return source;
    }

    public void setSource(Destination source) {
        this.source = source;
    }

    public Destination getDestination() {
        return destination;
    }

    public void setDestination(Destination destination) {
        this.destination = destination;
    }

    public int getDistance() {
        return distance;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "Route{" +
               "source=" + (source != null ? source.getName() : "N/A") +
               ", destination=" + (destination != null ? destination.getName() : "N/A") +
               ", distance=" + distance +
               " km, time=" + time +
               " hrs, cost=" + cost +
               '}';
    }
}
