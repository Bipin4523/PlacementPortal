package placementportal.dao;

import placementportal.database.DatabaseConnection;
import placementportal.model.MockInterview;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MockInterviewDAO {
    public boolean addMockInterview(MockInterview interview) {
        String query = "INSERT INTO mock_interviews (student_id, company_name, interview_date, interviewer, technical_score, communication_score, overall_score, feedback) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, interview.getStudentId());
            stmt.setString(2, interview.getCompanyName());
            stmt.setDate(3, interview.getInterviewDate());
            stmt.setString(4, interview.getInterviewer());
            stmt.setDouble(5, interview.getTechnicalScore());
            stmt.setDouble(6, interview.getCommunicationScore());
            stmt.setDouble(7, interview.getOverallScore());
            stmt.setString(8, interview.getFeedback());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<MockInterview> getInterviewsByStudentId(int studentId) {
        List<MockInterview> interviews = new ArrayList<>();
        String query = "SELECT * FROM mock_interviews WHERE student_id = ? ORDER BY interview_date DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                interviews.add(new MockInterview(
                        rs.getInt("interview_id"),
                        rs.getInt("student_id"),
                        rs.getString("company_name"),
                        rs.getDate("interview_date"),
                        rs.getString("interviewer"),
                        rs.getDouble("technical_score"),
                        rs.getDouble("communication_score"),
                        rs.getDouble("overall_score"),
                        rs.getString("feedback")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return interviews;
    }

    public List<MockInterview> getAllInterviews() {
        List<MockInterview> interviews = new ArrayList<>();
        String query = "SELECT * FROM mock_interviews ORDER BY interview_date DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                interviews.add(new MockInterview(
                        rs.getInt("interview_id"),
                        rs.getInt("student_id"),
                        rs.getString("company_name"),
                        rs.getDate("interview_date"),
                        rs.getString("interviewer"),
                        rs.getDouble("technical_score"),
                        rs.getDouble("communication_score"),
                        rs.getDouble("overall_score"),
                        rs.getString("feedback")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return interviews;
    }
}
