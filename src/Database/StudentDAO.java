package Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Student data access object
public class StudentDAO {
    // Save student to database
    public static void saveStudent(String name, String rollNo) {
        String query = "INSERT INTO STUDENTS (roll_no, student_name) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, rollNo);
            pstmt.setString(2, name);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Student registered: Roll=" + rollNo + ", Name=" + name);
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 1) {
                System.out.println("Student with Roll=" + rollNo + " already exists. Proceeding to login.");
            } else {
                System.err.println("Failed to save student!");
                e.printStackTrace();
            }
        }
    }

    public static List<String[]> getAllStudents() {
        List<String[]> students = new ArrayList<>();
        String query = "SELECT roll_no, student_name FROM STUDENTS ORDER BY roll_no ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                students.add(new String[]{
                    rs.getString("roll_no"),
                    rs.getString("student_name")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }
}
