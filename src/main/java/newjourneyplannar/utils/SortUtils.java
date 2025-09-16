package newjourneyplannar.utils;

import java.util.*;
import newjourneyplannar.models.Destination;
import newjourneyplannar.models.Route;

/**
 * Utility class to provide sorting functionality for Destination and Route objects.
 * Helps organize data for better user experience in the Journey Planner.
 */
public class SortUtils {
    
    
    /**
     * Sorts a list of destinations from lowest to highest cost.
     * Helps users find more affordable travel options.
     */
    public static void sortDestinationsByCost(List<Destination> destinations) {
        // Sort by cost using a Comparator on getCost()
        destinations.sort(Comparator.comparingDouble(Destination::getCost));
    }

    /**
     * Sorts a list of destinations by travel time (shortest to longest).
     * Useful for users with limited time who want quick options.
     */
    public static void sortDestinationsByTime(List<Destination> destinations) {
        // Sort by time using a Comparator on getTime()
        destinations.sort(Comparator.comparingInt(Destination::getTime));
    }
    

    /**
     * Sorts destinations based on a combination of cost and time.
     * The weights allow the user to prioritize cost vs time based on their preference.
     * Example: costWeight = 0.6, timeWeight = 0.4
     *
     * @param costWeight  Weight given to the cost factor (between 0 and 1)
     * @param timeWeight  Weight given to the time factor (between 0 and 1)
     */
    public static void sortDestinationsByCostAndTime(List<Destination> destinations, double costWeight, double timeWeight) {
        // Check if the total weight equals 1.0
        if (costWeight + timeWeight != 1.0) {
            throw new IllegalArgumentException("costWeight + timeWeight must equal 1");
        }

        // Sort using a weighted score combining cost and time
        destinations.sort((d1, d2) -> {
            double score1 = (costWeight * d1.getCost()) + (timeWeight * d1.getTime());
            double score2 = (costWeight * d2.getCost()) + (timeWeight * d2.getTime());
            return Double.compare(score1, score2); // Compare based on combined score
        });
    }

    /**
     * Sorts a list of routes by their travel cost (lowest to highest).
     * Helps users pick the most budget-friendly route.
     */
    public static void sortRoutesByCost(List<Route> routes) {
        // Sort routes by their cost
        routes.sort(Comparator.comparingDouble(Route::getCost));
    }
    
}
