// package newjourneyplannar.ui;

// import java.util.Scanner;
// import javax.swing.SwingUtilities;
// import javax.swing.JFrame;

// import newjourneyplannar.storage.Datastore;
// import newjourneyplannar.models.User;
// import newjourneyplannar.data.UserManager;
// import newjourneyplannar.data.BookingManager;
// import newjourneyplannar.data.DestinationManager;

// /**
//  * MainMenu serves as the entry point for the Journey Planner application.
//  * It provides a text-based interface for users to register, log in,
//  * view/search destinations, manage bookings, and launch the dashboard.
//  */
// public class MainMenu extends JFrame {

//     // Scanner for reading user input
//     private static final Scanner sc = new Scanner(System.in);

//     // Logged-in user (null if no one is logged in)
//     private static User currentUser = null;

//     // Managers to handle different operations
//     private static final UserManager userManager = new UserManager();
//     private static final BookingManager bookingManager = new BookingManager();
//     private static final DestinationManager destinationManager = new DestinationManager();

//     public MainMenu() {
//         // Agar tum GUI menu banana chahte ho to yahan buttons add kar sakte ho
//         setTitle("Journey Planner - Main Menu");
//         setSize(400, 300);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setLocationRelativeTo(null);
//     }

//     /**
//      * Main method that starts the application.
//      */
//     public static void main(String[] args) {
//         // Load all previously saved data
//         Datastore.getInstance().loadData();

//         // Infinite loop to keep showing menu until user exits
//         while (true) {
//             System.out.println("\n===== Journey Planner Main Menu =====");
//             System.out.println("1. Register");
//             System.out.println("2. Login");
//             System.out.println("3. View All Destinations");
//             System.out.println("4. Search Destination");
//             System.out.println("5. View My Bookings");
//             System.out.println("6. Cancel Booking");
//             System.out.println("7. Logout");
//             System.out.println("8. Exit");
//             System.out.print("Enter your choice: ");

//             // Get user's menu choice
//             int choice = getUserChoice();

//             // Handle selected menu option
//             switch (choice) {
//                 case 1 -> registerUser();  // Register a new user
//                 case 2 -> loginUser();     // Login an existing user
//                 case 3 -> destinationManager.viewAllDestinations(); // Show all destinations
//                 case 4 -> destinationManager.searchDestination();   // Search a destination

//                 case 5 -> {
//                     if (checkLogin()) {
//                         System.out.println("Bookings for " + currentUser.getUsername() + ":");
//                         bookingManager.viewUserBookings(currentUser);
//                     }
//                 }

//                 case 6 -> {
//                     if (checkLogin()) {
//                         bookingManager.cancelBooking(currentUser);
//                     }
//                 }

//                 case 7 -> {
//                     currentUser = null;
//                     System.out.println("You have been logged out.");
//                 }

//                 case 8 -> {
//                     System.out.println("Thank you for using Journey Planner!");
//                     Datastore.getInstance().saveData();
//                     System.exit(0);
//                 }

//                 default -> System.out.println("Invalid choice. Please try again.");
//             }
//         }
//     }

//     private static int getUserChoice() {
//         while (true) {
//             String input = sc.nextLine().trim();
//             try {
//                 return Integer.parseInt(input);
//             } catch (NumberFormatException e) {
//                 System.out.print("Invalid input. Please enter a number: ");
//             }
//         }
//     }

//     private static boolean checkLogin() {
//         if (currentUser == null) {
//             System.out.println("Please login to perform this action.");
//             return false;
//         }
//         return true;
//     }

//     private static void registerUser() {
//         System.out.println("\n------ User Registration ------");

//         System.out.print("Enter username: ");
//         String username = sc.nextLine();

//         System.out.print("Enter email: ");
//         String email = sc.nextLine();

//         System.out.print("Enter password: ");
//         String password = sc.nextLine();

//         boolean isRegistered = userManager.registerUser(username, email, password);
//         if (isRegistered) {
//             System.out.println("Registration successful. Please login to continue.");
//         } else {
//             System.out.println("Registration failed. Username or email might already exist.");
//         }
//     }

//     private static void loginUser() {
//         System.out.println("\n------ User Login ------");

//         System.out.print("Enter username: ");
//         String username = sc.nextLine();

//         System.out.print("Enter password: ");
//         String password = sc.nextLine();

//         currentUser = userManager.loginUser(username, password);

//         if (currentUser != null) {
//             System.out.println("Login Successful. Welcome, " + currentUser.getUsername() + "!");

//             // Launch the GUI dashboard on successful login
//             SwingUtilities.invokeLater(() -> {
//                 Dashboard dashboard = new Dashboard(
//                         currentUser.getUsername(),
//                         Datastore.getInstance().getDestinations(),
//                         currentUser.getUserID()
//                 );
//                 dashboard.setVisible(true);
//             });

//         } else {
//             System.out.println("Invalid credentials.");
//         }
//     }
// }

package newjourneyplannar.ui;

import javax.swing.*;
import java.awt.*;
import newjourneyplannar.storage.Datastore;
import newjourneyplannar.models.User;
import newjourneyplannar.data.UserManager;
import newjourneyplannar.data.BookingManager;
import newjourneyplannar.data.DestinationManager;

public class MainMenu extends JFrame {

    private static User currentUser = null;

    private static final UserManager userManager = new UserManager();
    private static final BookingManager bookingManager = new BookingManager();
    private static final DestinationManager destinationManager = new DestinationManager();

    public MainMenu() {
        setTitle("Journey Planner - Main Menu");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Buttons for menu
        JButton btnRegister = new JButton("Register");
        JButton btnLogin = new JButton("Login");
        JButton btnViewAll = new JButton("View All Destinations");
        JButton btnSearch = new JButton("Search Destination");
        JButton btnBookings = new JButton("View My Bookings");
        JButton btnCancel = new JButton("Cancel Booking");
        JButton btnLogout = new JButton("Logout");
        JButton btnExit = new JButton("Exit");

        // Panel for layout
        setLayout(new GridLayout(8, 1, 10, 10));
        add(btnRegister);
        add(btnLogin);
        add(btnViewAll);
        add(btnSearch);
        add(btnBookings);
        add(btnCancel);
        add(btnLogout);
        add(btnExit);

        // Action Listeners
        btnRegister.addActionListener(e -> registerUser());
        btnLogin.addActionListener(e -> loginUser());
        btnViewAll.addActionListener(e -> destinationManager.viewAllDestinations());
        btnSearch.addActionListener(e -> destinationManager.searchDestination());
        btnBookings.addActionListener(e -> {
            if (checkLogin()) {
                bookingManager.viewUserBookings(currentUser);
            }
        });
        btnCancel.addActionListener(e -> {
            if (checkLogin()) {
                bookingManager.cancelBooking(currentUser);
            }
        });
        btnLogout.addActionListener(e -> {
            currentUser = null;
            JOptionPane.showMessageDialog(this, "You have been logged out.");
        });
        btnExit.addActionListener(e -> {
            Datastore.getInstance().saveData();
            JOptionPane.showMessageDialog(this, "Thank you for using Journey Planner!");
            System.exit(0);
        });
    }

    private static boolean checkLogin() {
        if (currentUser == null) {
            JOptionPane.showMessageDialog(null, "Please login to perform this action.");
            return false;
        }
        return true;
    }

    private static void registerUser() {
        String username = JOptionPane.showInputDialog("Enter username:");
        String email = JOptionPane.showInputDialog("Enter email:");
        String password = JOptionPane.showInputDialog("Enter password:");

        if (username == null || email == null || password == null) return;

        boolean isRegistered = userManager.registerUser(username, email, password);
        if (isRegistered) {
            JOptionPane.showMessageDialog(null, "Registration successful. Please login to continue.");
        } else {
            JOptionPane.showMessageDialog(null, "Registration failed. Username or email might already exist.");
        }
    }

    private static void loginUser() {
        String username = JOptionPane.showInputDialog("Enter username:");
        String password = JOptionPane.showInputDialog("Enter password:");

        if (username == null || password == null) return;

        currentUser = userManager.loginUser(username, password);

        if (currentUser != null) {
            JOptionPane.showMessageDialog(null, "Login Successful. Welcome, " + currentUser.getUsername() + "!");
            SwingUtilities.invokeLater(() -> {
                Dashboard dashboard = new Dashboard(
                        currentUser.getUsername(),
                        Datastore.getInstance().getDestinations(),
                        currentUser.getUserID()
                );
                dashboard.setVisible(true);
            });
        } else {
            JOptionPane.showMessageDialog(null, "Invalid credentials.");
        }
    }

    public static void main(String[] args) {
        Datastore.getInstance().loadData();
        SwingUtilities.invokeLater(() -> new MainMenu().setVisible(true));
    }
}