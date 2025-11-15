
package repository;

import java.sql.*;

public class ActivityRepository {
    private Connection conn;

    public ActivityRepository() {
        conn = DatabaseConnection.getConnection();
        createTableIfNotExists();
    }

    private void createTableIfNotExists() {
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS activities (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "username TEXT, " +
                    "activity TEXT, " +
                    "score INTEGER, " +
                    "date TEXT)");
        } catch (SQLException e) {
            System.out.println("Error creating activities table: " + e.getMessage());
        }
    }

    public void saveActivity(String username, String activity, int score) {
        String sql = "INSERT INTO activities (username, activity, score, date) VALUES (?, ?, ?, datetime('now'))";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, activity);
            ps.setInt(3, score);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving activity: " + e.getMessage());
        }
    }

    public void showProgress(String username) {
        String sql = "SELECT activity, score, date FROM activities WHERE username = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n=== Progress Report for " + username + " ===");
            System.out.printf("%-20s %-10s %-20s%n", "Activity", "Score", "Date");
            System.out.println("--------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-20s %-10d %-20s%n",
                        rs.getString("activity"), rs.getInt("score"), rs.getString("date"));
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving progress: " + e.getMessage());
        }
    }
}
