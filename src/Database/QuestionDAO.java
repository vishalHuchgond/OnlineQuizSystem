package Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import Model.Question;

// Question data access object
public class QuestionDAO {
    // Get all questions
    public static ArrayList<Question> getAllQuestions() {
        ArrayList<Question> questions = new ArrayList<>();
        String query = "SELECT * FROM QUESTIONS ORDER BY id ASC";

        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String questionText = rs.getString("question");
                String optionA = rs.getString("option_a");
                String optionB = rs.getString("option_b");
                String optionC = rs.getString("option_c");
                String optionD = rs.getString("option_d");
                String correctAnswer = rs.getString("correct_answer");
                int marks = rs.getInt("marks");

                Question q = new Question(id, questionText, optionA, optionB, optionC, optionD, correctAnswer, marks);
                questions.add(q);
            }
        } catch (SQLException e) {
            System.err.println("Failed to fetch questions!");
            e.printStackTrace();
        }

        return questions;
    }

    // Get question by offset
    public static Question getQuestionByOffset(int offset) {
        Question q = null;
        String query = "SELECT * FROM QUESTIONS ORDER BY id ASC OFFSET ? ROWS FETCH NEXT 1 ROWS ONLY";

        try (Connection conn = DBConnection.getConnection();
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, offset);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String questionText = rs.getString("question");
                    String optionA = rs.getString("option_a");
                    String optionB = rs.getString("option_b");
                    String optionC = rs.getString("option_c");
                    String optionD = rs.getString("option_d");
                    String correctAnswer = rs.getString("correct_answer");
                    int marks = rs.getInt("marks");

                    q = new Question(id, questionText, optionA, optionB, optionC, optionD, correctAnswer, marks);
                }
            }
        } catch (SQLException e) {
            System.err.println("Failed to fetch question at offset " + offset);
            e.printStackTrace();
        }
        return q;
    }

    public static int getTotalQuestionsCount() {
        int count = 0;
        String query = "SELECT COUNT(*) FROM QUESTIONS";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Failed to count questions!");
            e.printStackTrace();
        }
        return count;
    }

    public static boolean addQuestion(Question q) {
        String query = "INSERT INTO QUESTIONS (id, question, option_a, option_b, option_c, option_d, correct_answer, marks) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, q.getId());
            pstmt.setString(2, q.getQuestion());
            pstmt.setString(3, q.getOptionA());
            pstmt.setString(4, q.getOptionB());
            pstmt.setString(5, q.getOptionC());
            pstmt.setString(6, q.getOptionD());
            pstmt.setString(7, q.getCorrectAnswer());
            pstmt.setInt(8, q.getMarks());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean deleteQuestion(int id) {
        String query = "DELETE FROM QUESTIONS WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateQuestion(Question q) {
        String query = "UPDATE QUESTIONS SET question=?, option_a=?, option_b=?, option_c=?, option_d=?, correct_answer=?, marks=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, q.getQuestion());
            pstmt.setString(2, q.getOptionA());
            pstmt.setString(3, q.getOptionB());
            pstmt.setString(4, q.getOptionC());
            pstmt.setString(5, q.getOptionD());
            pstmt.setString(6, q.getCorrectAnswer());
            pstmt.setInt(7, q.getMarks());
            pstmt.setInt(8, q.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static int getNextQuestionId() {
        String query = "SELECT MAX(id) FROM QUESTIONS";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                return rs.getInt(1) + 1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 1;
    }
}