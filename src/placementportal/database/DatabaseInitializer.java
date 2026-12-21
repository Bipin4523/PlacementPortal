package placementportal.database;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DatabaseInitializer {
    public static void initialize() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                    "id SERIAL PRIMARY KEY, " +
                    "username VARCHAR(50) UNIQUE NOT NULL, " +
                    "password VARCHAR(50) NOT NULL, " +
                    "role VARCHAR(20) NOT NULL" +
                    ")");

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS students (" +
                    "student_id SERIAL PRIMARY KEY, " +
                    "name VARCHAR(100), " +
                    "email VARCHAR(100), " +
                    "phone VARCHAR(20), " +
                    "department VARCHAR(50), " +
                    "cgpa DOUBLE PRECISION, " +
                    "graduation_year INT, " +
                    "user_id INT REFERENCES users(id)" +
                    ")");

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS resumes (" +
                    "resume_id SERIAL PRIMARY KEY, " +
                    "student_id INT REFERENCES students(student_id), " +
                    "file_name VARCHAR(255), " +
                    "file_path TEXT, " +
                    "uploaded_date TIMESTAMP" +
                    ")");

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS aptitude_scores (" +
                    "score_id SERIAL PRIMARY KEY, " +
                    "student_id INT REFERENCES students(student_id), " +
                    "test_name VARCHAR(100), " +
                    "test_date DATE, " +
                    "total_questions INT, " +
                    "correct_answers INT, " +
                    "score INT, " +
                    "percentage DOUBLE PRECISION" +
                    ")");

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS mock_interviews (" +
                    "interview_id SERIAL PRIMARY KEY, " +
                    "student_id INT REFERENCES students(student_id), " +
                    "company_name VARCHAR(100), " +
                    "interview_date DATE, " +
                    "interviewer VARCHAR(100), " +
                    "technical_score DOUBLE PRECISION, " +
                    "communication_score DOUBLE PRECISION, " +
                    "overall_score DOUBLE PRECISION, " +
                    "feedback TEXT" +
                    ")");

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS companies (" +
                    "company_id SERIAL PRIMARY KEY, " +
                    "company_name VARCHAR(100) UNIQUE, " +
                    "minimum_cgpa DOUBLE PRECISION, " +
                    "minimum_aptitude_percentage DOUBLE PRECISION, " +
                    "required_department VARCHAR(50)" +
                    ")");

            insertUserIfNotExists(conn, "admin", "admin123", "ADMIN");
            int studentUserId = insertUserIfNotExists(conn, "student", "student123", "STUDENT");
            insertStudentIfNotExists(conn, studentUserId, "Default Student");

            insertCompanyIfNotExists(conn, "TCS", 6.0, 60.0, "CSE");
            insertCompanyIfNotExists(conn, "Infosys", 6.5, 65.0, "CSE");
            insertCompanyIfNotExists(conn, "Wipro", 6.0, 60.0, "IT");
            insertCompanyIfNotExists(conn, "Accenture", 6.5, 65.0, "IT");
            insertCompanyIfNotExists(conn, "Cognizant", 6.0, 60.0, "ECE");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static int insertUserIfNotExists(Connection conn, String username, String password, String role) throws Exception {
        String checkSql = "SELECT id FROM users WHERE username = ?";
        try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        }

        String insertSql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";
        try (PreparedStatement insertStmt = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
            insertStmt.setString(1, username);
            insertStmt.setString(2, password);
            insertStmt.setString(3, role);
            insertStmt.executeUpdate();
            ResultSet rs = insertStmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return -1;
    }

    private static void insertStudentIfNotExists(Connection conn, int userId, String name) throws Exception {
        String checkSql = "SELECT student_id FROM students WHERE user_id = ?";
        try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setInt(1, userId);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                return;
            }
        }

        String insertSql = "INSERT INTO students (name, user_id) VALUES (?, ?)";
        try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
            insertStmt.setString(1, name);
            insertStmt.setInt(2, userId);
            insertStmt.executeUpdate();
        }
    }

    private static void insertCompanyIfNotExists(Connection conn, String name, double cgpa, double aptitude, String dept) throws Exception {
        String checkSql = "SELECT company_id FROM companies WHERE company_name = ?";
        try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setString(1, name);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                return;
            }
        }

        String insertSql = "INSERT INTO companies (company_name, minimum_cgpa, minimum_aptitude_percentage, required_department) VALUES (?, ?, ?, ?)";
        try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
            insertStmt.setString(1, name);
            insertStmt.setDouble(2, cgpa);
            insertStmt.setDouble(3, aptitude);
            insertStmt.setString(4, dept);
            insertStmt.executeUpdate();
        }
    }
}
