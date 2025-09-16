package newjourneyplannar;

import java.util.List;
import java.util.Scanner;

import newjourneyplannar.models.Destination;
import newjourneyplannar.storage.Datastore;

public class SearchUtils {

    public static void main(String[] args) {
        searchDestination();
    }

    public static void searchDestination() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter destination name to search: ");
            String input = scanner.nextLine().toLowerCase();

            List<Destination> allDestinations = Datastore.getInstance().getDestinations();
            boolean found = false;

            for (Destination dest : allDestinations) {
                if (dest.getName().toLowerCase().contains(input)) {
                    System.out.println(dest);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No matching destination found.");
            }
        }
    }
}
