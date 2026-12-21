package placementportal.dao;

import placementportal.database.DatabaseConnection;
import placementportal.model.Resume;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;

public class ResumeDAO {
    public Resume getResumeByStudentId(int studentId) {
        String query = "SELECT * FROM resumes WHERE student_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Resume(
                        rs.getInt("resume_id"),
                        rs.getInt("student_id"),
                        rs.getString("file_name"),
                        rs.getString("file_path"),
                        rs.getTimestamp("uploaded_date")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean saveOrUpdateResume(int studentId, String fileName, String filePath) {
        Resume existing = getResumeByStudentId(studentId);
        String query;
        if (existing == null) {
            query = "INSERT INTO resumes (student_id, file_name, file_path, uploaded_date) VALUES (?, ?, ?, ?)";
        } else {
            query = "UPDATE resumes SET file_name=?, file_path=?, uploaded_date=? WHERE student_id=?";
        }
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            if (existing == null) {
                stmt.setInt(1, studentId);
                stmt.setString(2, fileName);
                stmt.setString(3, filePath);
                stmt.setTimestamp(4, new Timestamp(new Date().getTime()));
            } else {
                stmt.setString(1, fileName);
                stmt.setString(2, filePath);
                stmt.setTimestamp(3, new Timestamp(new Date().getTime()));
                stmt.setInt(4, studentId);
            }
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
