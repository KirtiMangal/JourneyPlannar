//package newjourneyplannar.utils;
//
//import java.util.*;
//
///**
// * Utility class for graph-related algorithms used in the Journey Planner.
// * Implements Dijkstra's algorithm to find the shortest path between destinations.
// */
//public class GraphUtils {
//
//    /**
//     * Represents a travel route (or connection) from one destination to another.
//     */
//    public static class Edge {
//        public int destinationIndex; // Index of the destination node
//        public int cost;             // Cost to travel to the destination
//
//        public Edge(int destinationIndex, int cost) {
//            this.destinationIndex = destinationIndex;
//            this.cost = cost;
//        }
//    }
//
//    /**
//     * Finds the shortest path between two destinations using Dijkstra's algorithm.
//     *
//     * @param graph            The graph represented as an adjacency list
//     * @param sourceIndex      Index of the starting destination
//     * @param destinationIndex Index of the target destination
//     * @return A list of destination indices forming the shortest path
//     */
//    public static List<Integer> findShortestPath(
//            Map<Integer, List<Edge>> graph,
//            int sourceIndex,
//            int destinationIndex) {
//
//        int n = graph.size(); // Total number of destinations
//
//        int[] dist = new int[n];     // Array to store the shortest distances
//        int[] prev = new int[n];     // Array to store the previous node in path
//
//        Arrays.fill(dist, Integer.MAX_VALUE); // Initialize all distances to infinity
//        Arrays.fill(prev, -1);                // No path discovered yet
//
//        dist[sourceIndex] = 0; // Distance to source is always 0
//
//        // Priority Queue to always process the node with the smallest distance first
//        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.comparingInt(i -> dist[i]));
//        pq.add(sourceIndex);
//
//        while (!pq.isEmpty()) {
//            int current = pq.poll(); // Get the node with the smallest distance
//
//            // If we've reached the destination, stop the loop
//            if (current == destinationIndex) break;
//
//            // Check all neighbors (edges) of the current node
//            for (Edge edge : graph.getOrDefault(current, new ArrayList<>())) {
//                int neighbor = edge.destinationIndex;
//                int newDist = dist[current] + edge.cost;
//
//                // If we found a shorter path to the neighbor
//                if (newDist < dist[neighbor]) {
//                    dist[neighbor] = newDist;     // Update shortest distance
//                    prev[neighbor] = current;     // Remember the path
//                    pq.add(neighbor);             // Add neighbor to the queue
//                }
//            }
//        }
//
//        // Reconstruct the shortest path from destination back to source
//        List<Integer> path = new ArrayList<>();
//        for (int at = destinationIndex; at != -1; at = prev[at]) {
//            path.add(at);
//        }
//
//        Collections.reverse(path); // Reverse the path to go from source to destination
//
//        // If the path only contains the destination and not the source, no path exists
//        if (path.size() == 1 && path.get(0) != sourceIndex) {
//            return Collections.emptyList();
//        }
//
//        return path; // Return the final shortest path as a list of indices
//    }
//
//    /**
//     * Calculates the total cost of a path.
//     *
//     * @param path  A list of destination indices representing the path
//     * @param graph The graph (adjacency list) containing all edges
//     * @return The total cost of traveling along the path, or -1 if the path is invalid
//     */
//    public static int getPathCost(List<Integer> path, Map<Integer, List<Edge>> graph) {
//        int cost = 0;
//
//        // Go through each pair of nodes in the path
//        for (int i = 0; i < path.size() - 1; i++) {
//            int current = path.get(i);
//            int next = path.get(i + 1);
//            boolean found = false;
//
//            // Look for the edge from current to next
//            for (Edge edge : graph.get(current)) {
//                if (edge.destinationIndex == next) {
//                    cost += edge.cost; // Add the cost of the edge to the total
//                    found = true;
//                    break;
//                }
//            }
//
//            if (!found) return -1; // If no direct connection found, return -1 (invalid path)
//        }
//
//        return cost; // Return the total travel cost
//    }
//}
