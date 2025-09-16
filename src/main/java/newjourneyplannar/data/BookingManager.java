package newjourneyplannar.data;

import java.util.UUID;
import java.util.Iterator;
import java.util.Scanner;

import newjourneyplannar.models.Booking;
import newjourneyplannar.models.User;
import newjourneyplannar.storage.Datastore;

/**
 * Manages booking operations such as booking journeys, 
 * viewing user bookings, cancelling bookings, and viewing all bookings.
 */
public class BookingManager {

    private Scanner sc = new Scanner(System.in);

    /**
     * Books a journey for a user by taking input for source, destination, date, and time.
     */
    public void bookJourney(User user) {
        System.out.print("Enter Source: ");
        String source = sc.nextLine();
        System.out.print("Enter Destination: ");
        String destination = sc.nextLine();
        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = sc.nextLine();
        System.out.print("Enter Time (HH:MM): ");
        String time = sc.nextLine();

        String bookingID = UUID.randomUUID().toString().substring(0, 6); // Shortened ID
        Booking booking = new Booking(bookingID, user.getUsername(), source, destination, date, time);

        Datastore.getInstance().getBookingQueue().add(booking);
        System.out.println("Journey booked successfully! Booking ID: " + bookingID);
    }

    /**
     * Displays all bookings made by the specified user.
     */
    public void viewUserBookings(User user) {
        boolean found = false;
        System.out.println("\n🧾 Your Bookings:");

        for (Booking b : Datastore.getInstance().getBookingQueue()) {
            if (b.getUsername().equalsIgnoreCase(user.getUsername())) {
                System.out.println("Booking ID: " + b.getBookingID() +
                                   ", Source: " + b.getSource() +
                                   ", Destination: " + b.getDestination() +
                                   ", Date: " + b.getDate() +
                                   ", Time: " + b.getTime());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No bookings found.");
        }
    }

    /**
     * Allows the user to cancel a booking by providing a valid booking ID.
     */
    public void cancelBooking(User user) {
        System.out.print("Enter Booking ID to cancel: ");
        String bookingID = sc.nextLine();
        Iterator<Booking> iterator = Datastore.getInstance().getBookingQueue().iterator();
        boolean cancelled = false;

        while (iterator.hasNext()) {
            Booking b = iterator.next();
            if (b.getBookingID().equalsIgnoreCase(bookingID)
                    && b.getUsername().equalsIgnoreCase(user.getUsername())) {
                iterator.remove();
                System.out.println("Booking cancelled successfully.");
                cancelled = true;
                break;
            }
        }

        if (!cancelled) {
            System.out.println("Booking not found or doesn't belong to you.");
        }
    }

    /**
     * Displays all bookings in the system (intended for admin use).
     */
    public void viewBookings() {
        System.out.println("\nAll Bookings:");

        if (Datastore.getInstance().getBookingQueue().isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        for (Booking b : Datastore.getInstance().getBookingQueue()) {
            System.out.println("Booking ID: " + b.getBookingID() +
                               ", Username: " + b.getUsername() +
                               ", Source: " + b.getSource() +
                               ", Destination: " + b.getDestination() +
                               ", Date: " + b.getDate() +
                               ", Time: " + b.getTime());
        }
    }
}
