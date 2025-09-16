package newjourneyplannar.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import newjourneyplannar.models.Destination;

/**
 * This class displays a table view of all destinations in a separate window using Swing.
 * Each row in the table represents one Destination with its details.
 */
public class TableView extends JFrame {

    /**
     * Constructor to create and show the destination table.
     *
     * @param destinations List of Destination objects to display in the table
     */
    public TableView(List<Destination> destinations) {
        // Set the title of the window
        setTitle("All Destinations");

        // Set the size of the window (width x height)
        setSize(800, 400);

        // Position the window in the center of the screen
        setLocationRelativeTo(null);

        // Close only this window when the user clicks 'X'
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Define the column headers for the table
        String[] columns = {"Name", "City", "Description", "Cost", "Time (hrs)", "Distance (km)"};

        // Create a table model with the column headers and 0 initial rows
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        // Loop through all destinations and add each one as a row in the table
        for (Destination dest : destinations) {
            model.addRow(new Object[]{
                dest.getName(),        // Destination name
                dest.getCity(),        // City where it's located
                dest.getDescription(), // Description of the place
                dest.getCost(),        // Cost to visit
                dest.getTime(),        // Time required (in hours)
                dest.getDistance()     // Distance (in kilometers)
            });
        }

        // Create a JTable and set its model to the one we just filled
        JTable table = new JTable(model);

        // Add scroll functionality in case the table has many rows
        JScrollPane scrollPane = new JScrollPane(table);

        // Add the scroll pane containing the table to the center of the window
        add(scrollPane, BorderLayout.CENTER);
    }
}
