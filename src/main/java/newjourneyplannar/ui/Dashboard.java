package newjourneyplannar.ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import newjourneyplannar.models.Booking;
import newjourneyplannar.models.Destination;
import newjourneyplannar.storage.Datastore;

public class Dashboard extends JFrame {

private static final Color BUTTON_COLOR = new Color(210, 180, 140);

private static JButton createStyledButton(String text) {           
JButton button = new JButton(text);
button.setFocusPainted(false);
button.setBackground(BUTTON_COLOR);
button.setForeground(Color.BLACK);
button.setFont(new Font("Segoe UI", Font.BOLD, 16));
button.setCursor(new Cursor(Cursor.HAND_CURSOR));
button.setPreferredSize(new Dimension(200, 40));
button.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createLineBorder(new Color(120, 90, 70), 2),
BorderFactory.createEmptyBorder(10, 20, 10, 20)
));
return button;
}
private final String username;
private final String userID;
private final JPanel mainPanel;
private final CardLayout cardLayout;
private final Datastore datastore = Datastore.getInstance();

private JPanel cancelBookingPanel;
private JPanel viewBookingsPanel;
private JPanel sortedDestinationsPanel;

public Dashboard(String username, List<Destination> destinations, String userID) {
    this.username = username;
    this.userID = userID;

    setTitle("Journey Planner Dashboard - Welcome " + username);
    setSize(850, 600);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    cardLayout = new CardLayout();
    mainPanel = new JPanel(cardLayout);

    mainPanel.add(buildMenuPanel(), "MENU");
    mainPanel.add(buildDestinationTablePanel(), "VIEW_DESTINATIONS");
    mainPanel.add(buildSearchPanel(), "SEARCH_DESTINATIONS");
    mainPanel.add(buildBookingPanel(), "BOOK_TICKET");
    mainPanel.add(getCancelBookingPanel(), "CANCEL_BOOKING");
    mainPanel.add(getViewBookingsPanel(), "VIEW_MY_BOOKINGS");

    add(mainPanel);
    cardLayout.show(mainPanel, "MENU");
    setLocationRelativeTo(null);
    setVisible(true);
}

private JPanel buildMenuPanel() {
    JPanel panel = new JPanel(new GridLayout(8, 1, 10, 10));
    panel.setBorder(BorderFactory.createEmptyBorder(30, 150, 30, 150));

    JLabel label = new JLabel("Welcome, " + username + "!", SwingConstants.CENTER);
    label.setFont(new Font("Segoe UI", Font.BOLD, 22));
    label.setForeground(new Color(139, 69, 19));
    panel.add(label);

    JButton viewDestinationsBtn = createStyledButton("View All Destinations");
    JButton searchBtn = createStyledButton("Search Destination");
    JButton sortBtn = createStyledButton("Sort Destinations");
    JButton bookBtn = createStyledButton("Book a Ticket");
    JButton viewBookingBtn = createStyledButton("View My Bookings");
    JButton cancelBtn = createStyledButton("Cancel a Booking");
    JButton logoutBtn =createStyledButton("Logout");

    viewDestinationsBtn.addActionListener(e -> cardLayout.show(mainPanel, "VIEW_DESTINATIONS"));
    searchBtn.addActionListener(e -> cardLayout.show(mainPanel, "SEARCH_DESTINATIONS"));
    bookBtn.addActionListener(e -> cardLayout.show(mainPanel, "BOOK_TICKET"));
    viewBookingBtn.addActionListener(e -> {
        mainPanel.add(getViewBookingsPanel(), "VIEW_MY_BOOKINGS");
        cardLayout.show(mainPanel, "VIEW_MY_BOOKINGS");
    });
    cancelBtn.addActionListener(e -> {
        mainPanel.add(getCancelBookingPanel(), "CANCEL_BOOKING");
        cardLayout.show(mainPanel, "CANCEL_BOOKING");
    });
    sortBtn.addActionListener(e -> showSortOptions());
    logoutBtn.addActionListener(e -> {
        dispose();
        JOptionPane.showMessageDialog(null, "Logged out successfully!");
        System.exit(0);
    });

    panel.add(viewDestinationsBtn);
    panel.add(searchBtn);
    panel.add(sortBtn);
    panel.add(bookBtn);
    panel.add(viewBookingBtn);
    panel.add(cancelBtn);
    panel.add(logoutBtn);

    return panel;
}

private void showSortOptions() {
    String[] options = {"Sort by Cost", "Sort by Time", "Sort by Both (Weighted)"};
    int choice = JOptionPane.showOptionDialog(this, "Choose a sorting option:", "Sort Destinations",
            JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

    List<Destination> destinations = datastore.getDestinations();
    List<Destination> sortedList = null;

    try {
        switch (choice) {
            case 0:
                sortedList = destinations.stream()
                        .sorted((d1, d2) -> Double.compare(d1.getCost(), d2.getCost()))
                        .collect(Collectors.toList());
                break;
            case 1:
                sortedList = destinations.stream()
                        .sorted((d1, d2) -> Integer.compare(d1.getTime(), d2.getTime()))
                        .collect(Collectors.toList());
                break;
            case 2:
                String costWeightStr = JOptionPane.showInputDialog(this, "Enter weight for Cost (0.0 - 1.0):");
                String timeWeightStr = JOptionPane.showInputDialog(this, "Enter weight for Time (0.0 - 1.0):");

                if (costWeightStr == null || timeWeightStr == null) return;

                double costWeight = Double.parseDouble(costWeightStr);
                double timeWeight = Double.parseDouble(timeWeightStr);

                if (Math.abs(costWeight + timeWeight - 1.0) > 0.01) {
                    JOptionPane.showMessageDialog(this, "The sum of weights must be 1.0");
                    return;
                }

                sortedList = destinations.stream()
                        .sorted((d1, d2) -> Double.compare(
                                costWeight * d1.getCost() + timeWeight * d1.getTime(),
                                costWeight * d2.getCost() + timeWeight * d2.getTime()))
                        .collect(Collectors.toList());
                break;
            default:
                return;
        }

        if (sortedList != null) {
            showSortedDestinations(sortedList);
        }
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Invalid input for weights.");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error during sorting: " + e.getMessage());
    }
}

private JPanel buildDestinationTablePanel() {
    return createDestinationTablePanel("All Destinations", datastore.getDestinations());
}

private JPanel buildSearchPanel() {
    JPanel panel = new JPanel(new BorderLayout(10, 10));
    panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

    JLabel titleLabel = new JLabel("Search Destination", SwingConstants.CENTER);
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
    titleLabel.setForeground(new Color(139, 69, 19));
    panel.add(titleLabel, BorderLayout.NORTH);

    JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    JLabel searchLabel = new JLabel("Enter Destination Name:");
    JTextField searchField = new JTextField(20);
    JButton searchButton = new JButton("Search");
    searchPanel.add(searchLabel);
    searchPanel.add(searchField);
    searchPanel.add(searchButton);
    panel.add(searchPanel, BorderLayout.NORTH);

    String[] columnNames = {"ID", "Name", "Cost ($)", "Time (Days)", "Distance (km)"};
    DefaultTableModel model = new DefaultTableModel(columnNames, 0);
    JTable resultTable = new JTable(model);
    JScrollPane scrollPane = new JScrollPane(resultTable);
    panel.add(scrollPane, BorderLayout.CENTER);

    searchButton.addActionListener(e -> {
        String query = searchField.getText().trim().toLowerCase();
        model.setRowCount(0);
        if (query.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a destination name.");
            return;
        }

        List<Destination> destinations = datastore.getDestinations();
        int id = 1;
        for (Destination d : destinations) {
            if (d.getName().toLowerCase().contains(query)) {
                model.addRow(new Object[]{id++, d.getName(), d.getCost(), d.getTime(), d.getDistance()});
            }
        }

        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No matching destinations found.");
        }
    });

    JButton backBtn = new JButton("Back to Menu");
    backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
    panel.add(backBtn, BorderLayout.SOUTH);

    return panel;
}



private JPanel buildBookingPanel() {
JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
panel.setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));

JTextField dateField = new JTextField();
JTextField timeField = new JTextField();
JTextField sourceField = new JTextField();
JComboBox<String> destCombo = new JComboBox<>();
datastore.getDestinations().forEach(d -> destCombo.addItem(d.getName()));

panel.add(new JLabel("Date (YYYY-MM-DD):"));
panel.add(dateField);
panel.add(new JLabel("Time (HH:MM):"));
panel.add(timeField);
panel.add(new JLabel("Source:"));
panel.add(sourceField);
panel.add(new JLabel("Destination:"));
panel.add(destCombo);

JButton bookBtn = new JButton("Confirm Booking");
JButton backBtn = new JButton("Back to Menu");
panel.add(bookBtn);
panel.add(backBtn);

bookBtn.addActionListener(e -> {
    try {
        String dateInput = dateField.getText().trim();
        String timeInput = timeField.getText().trim();
        String source = sourceField.getText().trim();
        String destination = (String) destCombo.getSelectedItem();

        // Validate date
        LocalDate date;
        try {
            date = LocalDate.parse(dateInput);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Invalid date format. Use YYYY-MM-DD and ensure it's a valid calendar date.");
        }

        // Validate time
        LocalTime time;
        try {
            time = LocalTime.parse(timeInput);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Invalid time format. Use HH:MM (24-hour format).");
        }

        if (source.isEmpty()) {
            throw new IllegalArgumentException("Source cannot be empty.");
        }

        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Please select a destination.");
        }

        if (source.equalsIgnoreCase(destination)) {
            throw new IllegalArgumentException("Source and destination cannot be the same.");
        }

        String bookingID = "BK" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        Booking booking = new Booking(bookingID, username, source, destination, date.toString(), time.toString());
        datastore.addBooking(booking);

        JOptionPane.showMessageDialog(this, "✅ Booking successful!\nID: " + bookingID);
        cardLayout.show(mainPanel, "MENU");

    } catch (IllegalArgumentException ex) {
        JOptionPane.showMessageDialog(this, "⚠️ " + ex.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "❌ Unexpected error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace();
    }
});

backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
return panel;


}

private JPanel getViewBookingsPanel() {
    viewBookingsPanel = buildViewBookingsPanel();
    return viewBookingsPanel;
}

private JPanel buildViewBookingsPanel() {
    JPanel panel = new JPanel(new BorderLayout(10, 10));
    panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

    JLabel titleLabel = new JLabel("View Bookings", SwingConstants.CENTER);
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
    titleLabel.setForeground(new Color(139, 69, 19));
    panel.add(titleLabel, BorderLayout.NORTH);

    JTextArea bookingsArea = new JTextArea(15, 50);
    bookingsArea.setEditable(false);
    JScrollPane scrollPane = new JScrollPane(bookingsArea);
    panel.add(scrollPane, BorderLayout.CENTER);

    StringBuilder sb = new StringBuilder();
    List<Booking> bookings = datastore.getBookingQueue();
    bookings.stream()
            .filter(b -> b.getUsername().equalsIgnoreCase(username))
            .forEach(b -> sb.append("🔹 Booking ID: ").append(b.getBookingID())
                    .append("\n🔹 Destination: ").append(b.getDestinationName())
                    .append("\n🔹 Date: ").append(b.getDate())
                    .append("\n-------------------------------\n"));

    bookingsArea.setText(sb.length() == 0 ? "❌ No bookings found." : sb.toString());

    JButton backBtn = new JButton("Back to Menu");
    backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
    panel.add(backBtn, BorderLayout.SOUTH);

    return panel;
}

private JPanel getCancelBookingPanel() {
    cancelBookingPanel = buildCancelBookingPanel();
    return cancelBookingPanel;
}


private JPanel buildCancelBookingPanel() {
JPanel panel = new JPanel(new BorderLayout(10, 10));
panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
JLabel titleLabel = new JLabel("Cancel Booking", SwingConstants.CENTER);
titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
titleLabel.setForeground(new Color(139, 69, 19));
panel.add(titleLabel, BorderLayout.NORTH);

// --- Input panel with Booking ID and button ---
JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
JLabel idLabel = new JLabel("Enter Booking ID:");
JTextField idField = new JTextField(15);
JButton searchCancelBtn = new JButton("Search & Cancel");

inputPanel.add(idLabel);
inputPanel.add(idField);
inputPanel.add(searchCancelBtn);
panel.add(inputPanel, BorderLayout.CENTER);

// --- Output area to show result ---
JTextArea outputArea = new JTextArea(6, 50);
outputArea.setEditable(false);
outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
outputArea.setLineWrap(true);
outputArea.setWrapStyleWord(true);
JScrollPane scrollPane = new JScrollPane(outputArea);

JPanel bottomPanel = new JPanel(new BorderLayout());
bottomPanel.add(scrollPane, BorderLayout.CENTER);
panel.add(bottomPanel, BorderLayout.SOUTH);

// --- Back button ---
JButton backBtn = new JButton("Back to Menu");
backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
bottomPanel.add(backBtn, BorderLayout.SOUTH);

// --- Button action ---
searchCancelBtn.addActionListener(e -> {
    String bookingId = idField.getText().trim();
    if (bookingId.isEmpty()) {
        outputArea.setText("⚠️ Please enter a Booking ID.");
        return;
    }

    List<Booking> bookings = datastore.getBookingQueue();

    Booking target = null;
    for (Booking b : bookings) {
        if (b.getBookingID().equalsIgnoreCase(bookingId) &&
            b.getUsername().equalsIgnoreCase(username)) {
            target = b;
            break;
        }
    }

    if (target != null) {
        bookings.remove(target);
        outputArea.setText("✅ Booking cancelled successfully!\n\n" +
                           "Booking ID: " + target.getBookingID() + "\n" +
                           "Destination: " + target.getDestinationName() + "\n" +
                           "Date: " + target.getDate() + "\n" +
                           "Time: " + target.getTime() + "\n" +
                           "Source: " + target.getSource());
    } else {
        outputArea.setText("❌ No matching booking found with ID: " + bookingId);
    }
});

return panel;
}
private void showSortedDestinations(List<Destination> sortedDestinations) {
    sortedDestinationsPanel = createDestinationTablePanel("Sorted Destinations", sortedDestinations);
    mainPanel.add(sortedDestinationsPanel, "SORTED_RESULTS");
    cardLayout.show(mainPanel, "SORTED_RESULTS");
}

private JPanel createDestinationTablePanel(String title, List<Destination> list) {
    JPanel panel = new JPanel(new BorderLayout(10, 10));
    panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

    JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
    titleLabel.setForeground(new Color(139, 69, 19));
    panel.add(titleLabel, BorderLayout.NORTH);

    String[] columnNames = {"ID", "Name", "Cost ($)", "Time (Days)", "Distance (km)"};
    DefaultTableModel model = new DefaultTableModel(columnNames, 0);

    int id = 1;
    for (Destination d : list) {
        model.addRow(new Object[]{id++, d.getName(), d.getCost(), d.getTime(), d.getDistance()});
    }

    JTable table = new JTable(model);
    panel.add(new JScrollPane(table), BorderLayout.CENTER);

    JButton backBtn = new JButton("Back to Menu");
    backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
    panel.add(backBtn, BorderLayout.SOUTH);

    return panel;
}}