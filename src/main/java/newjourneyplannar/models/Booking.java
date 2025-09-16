package newjourneyplannar.models;

public class Booking {
    private String bookingID;
    private String username;
    private String source;
    private String destination;
    private String date;
    private String time;

    public Booking(String bookingID, String username, String source, String destination, String date, String time) {
        this.bookingID = bookingID;
        this.username = username;
        this.source = source;
        this.destination = destination;
        this.date = date;
        this.time = time;
    }

    public String getBookingID() {
        return bookingID;
    }

    public String getUsername() {
        return username;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public String getDestinationName() {
        return destination; // alias for clarity in UI
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    // Setters for updating booking details
    public void setSource(String source) {
        this.source = source;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
