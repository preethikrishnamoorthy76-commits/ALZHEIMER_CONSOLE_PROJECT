package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProgressRepository {

    public ProgressRepository() {}

    // Create initial progress entry when user logs in
    public void createProgress(String username) {
        String checkSql = "SELECT COUNT(*) FROM progress WHERE username = ?";
        String insertSql = "INSERT INTO progress (username, score) VALUES (?, 0)";

        Connection conn = DatabaseConnection.getConnection();
        
        try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();
            
            if (rs.next() && rs.getInt(1) == 0) {
                // User doesn't exist in progress table, create new entry
                try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                    insertStmt.setString(1, username);
                    insertStmt.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.out.println("Error creating progress: " + e.getMessage());
        }
    }

    // Update score in progress table by adding new points
    public void updateScore(String username, int points) {
        String getSql = "SELECT score FROM progress WHERE username = ?";
        String updateSql = "UPDATE progress SET score = ? WHERE username = ?";

        Connection conn = DatabaseConnection.getConnection();
        
        try (PreparedStatement getStmt = conn.prepareStatement(getSql)) {
            getStmt.setString(1, username);
            ResultSet rs = getStmt.executeQuery();
            
            if (rs.next()) {
                int currentScore = rs.getInt("score");
                int newScore = currentScore + points;
                
                try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                    updateStmt.setInt(1, newScore);
                    updateStmt.setString(2, username);
                    updateStmt.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.out.println("Error updating score: " + e.getMessage());
        }
    }

    // Show cumulative progress from progress table
    public void viewProgressTable(String username) {
        String sql = "SELECT username, score FROM progress WHERE username = ?";
        
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                System.out.println("\n Total Cumulative Score:");
                System.out.println("Username: " + rs.getString("username"));
                System.out.println("Total Score: " + rs.getInt("score"));
            }
        } catch (SQLException e) {
            System.out.println("Error viewing progress: " + e.getMessage());
        }
    }

    // Evaluate cognitive stage based on average score from activities
    public void evaluateCognitiveStage(String username) {
        String sql = "SELECT AVG(score) as avgScore FROM activities WHERE username = ?";

        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                double avgScore = rs.getDouble("avgScore");
                String stage;
                String advice;

                if (avgScore >= 30) {
                    stage = "No Alzheimer";
                    advice = "Excellent! Your memory skills are sharp. Keep maintaining brain activity!";
                } else if (avgScore >= 15) {
                    stage = "Mild Cognitive Impairment";
                    advice = "You're doing well. Continue practicing these memory games daily!";
                } else {
                    stage = "Severe Memory Loss";
                    advice = "Don't worry — regular exercises will help improve your memory over time.";
                }

                System.out.println("\nCognitive Assessment Report");
                System.out.println("---------------------------------");
                System.out.printf("Average Score: %.2f%n", avgScore);
                System.out.println("Detected Stage: " + stage);

                double previousAvg = getPreviousAverage(username);
                if (previousAvg != -1) {
                    if (avgScore > previousAvg)
                        System.out.println("Progress: Improving memory performance!");
                    else if (avgScore < previousAvg)
                        System.out.println("Progress: Slight decline. Try to practice more regularly.");
                    else
                        System.out.println("Progress: Stable performance.");
                }

                System.out.println(" Advice: " + advice);
                System.out.println("---------------------------------\n");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get previous average for comparison
    private double getPreviousAverage(String username) {
        String sql = "SELECT AVG(score) as avgScore FROM activities WHERE username = ? AND date < date('now')";

        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("avgScore");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
}