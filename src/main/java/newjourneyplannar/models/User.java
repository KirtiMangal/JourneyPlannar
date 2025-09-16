package newjourneyplannar.models;

import java.util.Objects;

/**
 * Represents a user of the Journey Planner system.
 * Stores basic user credentials and identifiers.
 */
public class User {
    private final String userID;
    private final String username;
    private final String email;
    private final String password; // ⚠️ Should be stored hashed in production.

    /**
     * Constructs a new User.
     *
     * @param userID   Unique identifier for the user (can be UUID or database ID).
     * @param username Display name or login name of the user.
     * @param email    Contact email of the user.
     * @param password Password (should be hashed in production environments).
     */
    public User(String userID, String username, String email, String password) {
        this.userID = userID;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    /** Gets the user's unique ID. */
    public String getUserID() {
        return userID;
    }

    /** Gets the username. */
    public String getUsername() {
        return username;
    }

    /** Gets the user's email. */
    public String getEmail() {
        return email;
    }

    /**
     * Gets the user's password.
     * ⚠️ Never expose raw passwords in real applications.
     */
    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return "User{" +
                "userID='" + userID + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return Objects.equals(userID, user.userID) &&
               Objects.equals(username, user.username) &&
               Objects.equals(email, user.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userID, username, email);
    }
}