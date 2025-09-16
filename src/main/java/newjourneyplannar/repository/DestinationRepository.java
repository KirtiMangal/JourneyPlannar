package newjourneyplannar.repository;

import java.util.ArrayList;
import java.util.List;
import newjourneyplannar.models.Destination;

public class DestinationRepository {
    private final List<Destination> destinations = new ArrayList<>();

    public DestinationRepository() {
        destinations.add(new Destination("Paris Getaway", "Paris", "Romantic city with Eiffel Tower", 1200.0, 8, 850));
        destinations.add(new Destination("Tokyo Explorer", "Tokyo", "Modern city with rich culture", 1500.0, 14, 9600));
        destinations.add(new Destination("Grand Canyon Tour", "Arizona", "Natural wonder of the world", 700.0, 5, 400));
        destinations.add(new Destination("Sydney Adventure", "Sydney", "Opera House and beaches", 1700.0, 12, 7500));
        destinations.add(new Destination("Cairo Historical Trip", "Cairo", "Explore the pyramids", 1000.0, 10, 4200));
        destinations.add(new Destination("Bali Retreat", "Bali", "Relaxing tropical vacation", 1100.0, 9, 6700));
    }

    public List<Destination> getAllDestinations() {
        return destinations;
    }
}