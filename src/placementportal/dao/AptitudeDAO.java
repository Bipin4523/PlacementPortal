package placementportal.dao;

import placementportal.database.DatabaseConnection;
import placementportal.model.AptitudeScore;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AptitudeDAO {
    public boolean addAptitudeScore(AptitudeScore score) {
        String query = "INSERT INTO aptitude_scores (student_id, test_name, test_date, total_questions, correct_answers, score, percentage) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, score.getStudentId());
            stmt.setString(2, score.getTestName());
            stmt.setDate(3, score.getTestDate());
            stmt.setInt(4, score.getTotalQuestions());
            stmt.setInt(5, score.getCorrectAnswers());
            stmt.setInt(6, score.getScore());
            stmt.setDouble(7, score.getPercentage());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<AptitudeScore> getScoresByStudentId(int studentId) {
        List<AptitudeScore> scores = new ArrayList<>();
        String query = "SELECT * FROM aptitude_scores WHERE student_id = ? ORDER BY test_date DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                scores.add(new AptitudeScore(
                        rs.getInt("score_id"),
                        rs.getInt("student_id"),
                        rs.getString("test_name"),
                        rs.getDate("test_date"),
                        rs.getInt("total_questions"),
                        rs.getInt("correct_answers"),
                        rs.getInt("score"),
                        rs.getDouble("percentage")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return scores;
    }

    public List<AptitudeScore> getAllScores() {
        List<AptitudeScore> scores = new ArrayList<>();
        String query = "SELECT * FROM aptitude_scores ORDER BY test_date DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                scores.add(new AptitudeScore(
                        rs.getInt("score_id"),
                        rs.getInt("student_id"),
                        rs.getString("test_name"),
                        rs.getDate("test_date"),
                        rs.getInt("total_questions"),
                        rs.getInt("correct_answers"),
                        rs.getInt("score"),
                        rs.getDouble("percentage")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return scores;
    }
}
