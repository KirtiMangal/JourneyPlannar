package newjourneyplannar.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a node in a graph structure for route planning.
 * Each node contains a destination and its connected routes (edges).
 */
public class GraphNode {
    private Destination destination;     // The destination represented by this node
    private List<Route> routes;          // Routes (edges) from this node to other nodes

    /**
     * Constructs a GraphNode with the specified destination.
     *
     * @param destination The destination associated with this node.
     */
    public GraphNode(Destination destination) {
        this.destination = destination;
        this.routes = new ArrayList<>();
    }

    // Getters and Setters

    public Destination getDestination() {
        return destination;
    }

    public void setDestination(Destination destination) {
        this.destination = destination;
    }

    public List<Route> getRoutes() {
        return routes;
    }

    public void setRoutes(List<Route> routes) {
        this.routes = routes;
    }

    /**
     * Adds a new route from this node to another destination.
     *
     * @param route The route to be added.
     */
    public void addRoute(Route route) {
        routes.add(route);
    }

    /**
     * Displays this node's destination and the destinations it connects to.
     */
    public void displayNodeDetails() {
        System.out.println("Destination: " + destination.getName());
        System.out.println("Connected routes:");
        for (Route route : routes) {
            System.out.println(route.getDestination().getName() + " (" + route.getDistance() + " km, ₹" + route.getCost() + ")");
        }
    }
}
