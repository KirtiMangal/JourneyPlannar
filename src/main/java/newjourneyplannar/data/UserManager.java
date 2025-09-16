// package newjourneyplannar.data;

// import java.sql.*;
// import java.util.ArrayList;
// import java.util.List;
// import newjourneyplannar.models.User;
// import newjourneyplannar.storage.Datastore;

// public class UserManager {
//     private final List<User> users = new ArrayList<>();

//     // ✅ Register a new user
//     public boolean registerUser(String username, String email, String password) {
//         Connection conn = Datastore.connection;

//         if (conn == null) {
//             System.out.println("❌ Database connection is not available.");
//             return false;
//         }

//         // ✅ Check if username OR email already exists
//         try (PreparedStatement checkStmt = conn.prepareStatement(
//                 "SELECT * FROM users WHERE username = ? OR email = ?")) {
//             checkStmt.setString(1, username);
//             checkStmt.setString(2, email);

//             try (ResultSet rs = checkStmt.executeQuery()) {
//                 if (rs.next()) {
//                     System.out.println("❌ Username or Email already exists.");
//                     return false;
//                 }
//             }
//         } catch (SQLException e) {
//             System.out.println("⚠️ Error checking username/email: " + e.getMessage());
//             return false;
//         }

//         // ✅ Insert new user into database
//         try (PreparedStatement insertStmt = conn.prepareStatement(
//                 "INSERT INTO users (username, email, password) VALUES (?, ?, ?)")) {
//             insertStmt.setString(1, username);
//             insertStmt.setString(2, email);
//             insertStmt.setString(3, password); // ⚠️ Plain text (hash it in prod)

//             int rows = insertStmt.executeUpdate();
//             if (rows > 0) {
//                 System.out.println("✅ Registration successful for user: " + username);
//                 return true;
//             }
//         } catch (SQLIntegrityConstraintViolationException e) {
//             System.out.println("❌ Username or Email already exists (constraint violation).");
//             return false;
//         } catch (SQLException e) {
//             System.out.println("⚠️ Error inserting user: " + e.getMessage());
//             return false;
//         }

//         return false;
//     }

//     // ✅ Login a user (by username OR email)
//     public User loginUser(String usernameOrEmail, String password) {
//         Connection conn = Datastore.connection;

//         if (conn == null) {
//             System.out.println("❌ Database connection is not available.");
//             return null;
//         }

//         try (PreparedStatement stmt = conn.prepareStatement(
//                 "SELECT * FROM users WHERE (username = ? OR email = ?) AND password = ?")) {
//             stmt.setString(1, usernameOrEmail);
//             stmt.setString(2, usernameOrEmail);
//             stmt.setString(3, password);

//             try (ResultSet rs = stmt.executeQuery()) {
//                 if (rs.next()) {
//                     String userID = rs.getString("id");
//                     String userName = rs.getString("username");
//                     String userEmail = rs.getString("email");
//                     String userPassword = rs.getString("password");

//                     System.out.println("✅ Login successful for: " + userName);
//                     return new User(userID, userName, userEmail, userPassword);
//                 } else {
//                     System.out.println("❌ Invalid credentials. Try again.");
//                 }
//             }
//         } catch (SQLException e) {
//             System.out.println("⚠️ An error occurred during login: " + e.getMessage());
//             e.printStackTrace();
//         }

//         return null;
//     }
// }

package newjourneyplannar.data;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import newjourneyplannar.models.User;
import newjourneyplannar.storage.Datastore;

public class UserManager {

    // Register a new user
    public boolean registerUser(String username, String email, String password) {
        Connection conn = Datastore.connection;

        if (conn == null) {
            System.out.println("❌ Connection is not available.");
            return false;
        }

        // Check if username OR email already exists
        try (PreparedStatement checkStmt = conn.prepareStatement(
                "SELECT * FROM users WHERE username = ? OR email = ?")) {
            checkStmt.setString(1, username);
            checkStmt.setString(2, email);

            try (ResultSet rs = checkStmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("⚠️ Username or Email already exists.");
                    return false;
                }
            }
        } catch (SQLException e) {
            System.out.println("❌ Error checking username/email: " + e.getMessage());
            return false;
        }

        // Insert new user (with hashed password)
        try (PreparedStatement insertStmt = conn.prepareStatement(
                "INSERT INTO users (username, email, password) VALUES (?, ?, ?)")) {
            insertStmt.setString(1, username);
            insertStmt.setString(2, email);
            insertStmt.setString(3, hashPassword(password));

            int rows = insertStmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Registration successful.");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("❌ Error inserting user: " + e.getMessage());
        }

        return false;
    }

    // Login a user (by username OR email)
    public User loginUser(String usernameOrEmail, String password) {
        Connection conn = Datastore.connection;

        if (conn == null) {
            System.out.println("❌ Connection is not available.");
            return null;
        }

        try (PreparedStatement stmt = conn.prepareStatement(
                "SELECT * FROM users WHERE username = ? OR email = ?")) {
            stmt.setString(1, usernameOrEmail);
            stmt.setString(2, usernameOrEmail);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String storedHash = rs.getString("password");
                    if (storedHash.equals(hashPassword(password))) {
                        String userID = rs.getString("id");
                        String userName = rs.getString("username");
                        String userEmail = rs.getString("email");

                        System.out.println("✅ Login successful.");
                        return new User(userID, userName, userEmail, storedHash);
                    } else {
                        System.out.println("⚠️ Invalid password.");
                    }
                } else {
                    System.out.println("⚠️ No user found with given credentials.");
                }
            }
        } catch (SQLException e) {
            System.out.println("❌ Error during login: " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // Fetch all users
    public List<User> getAllUsers() {
        List<User> userList = new ArrayList<>();
        Connection conn = Datastore.connection;

        if (conn == null) {
            System.out.println("❌ Connection is not available.");
            return userList;
        }

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM users")) {

            while (rs.next()) {
                userList.add(new User(
                        rs.getString("id"),
                        rs.getString("username"),
                        rs.getString("email"),
                        rs.getString("password")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error fetching users: " + e.getMessage());
        }

        return userList;
    }

    // Delete a user by ID
    public boolean deleteUser(String userID) {
        Connection conn = Datastore.connection;

        if (conn == null) {
            System.out.println("❌ Connection is not available.");
            return false;
        }

        try (PreparedStatement stmt = conn.prepareStatement("DELETE FROM users WHERE id = ?")) {
            stmt.setString(1, userID);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ User deleted successfully.");
                return true;
            } else {
                System.out.println("⚠️ No user found with ID: " + userID);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error deleting user: " + e.getMessage());
        }

        return false;
    }

    // Utility: Hash passwords with SHA-256
    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashedBytes = md.digest(password.getBytes());

            StringBuilder sb = new StringBuilder();
            for (byte b : hashedBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("❌ Error hashing password: " + e.getMessage());
        }
    }
}