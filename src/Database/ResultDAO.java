package Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Result data access object
public class ResultDAO {
    // Save exam result
    public static void saveResult(String roll, int score) {
        String query = "INSERT INTO RESULTS (roll_no, score) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, roll);
            pstmt.setInt(2, score);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Result saved: Roll=" + roll + ", Score=" + score);
            }
        } catch (SQLException e) {
            System.err.println("Failed to save result!");
            e.printStackTrace();
        }
    }

    public static List<String[]> getAllResultsDetailed() {
        List<String[]> results = new ArrayList<>();
        String query = "SELECT r.roll_no, s.student_name, r.score " +
                      "FROM RESULTS r " +
                      "JOIN STUDENTS s ON r.roll_no = s.roll_no " +
                      "ORDER BY r.score DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                results.add(new String[]{
                    rs.getString("roll_no"),
                    rs.getString("student_name"),
                    String.valueOf(rs.getInt("score"))
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return results;
    }
}