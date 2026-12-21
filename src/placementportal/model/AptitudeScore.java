package placementportal.model;

import java.sql.Date;

public class AptitudeScore {
    private int scoreId;
    private int studentId;
    private String testName;
    private Date testDate;
    private int totalQuestions;
    private int correctAnswers;
    private int score;
    private double percentage;

    public AptitudeScore(int scoreId, int studentId, String testName, Date testDate, int totalQuestions, int correctAnswers, int score, double percentage) {
        this.scoreId = scoreId;
        this.studentId = studentId;
        this.testName = testName;
        this.testDate = testDate;
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
        this.score = score;
        this.percentage = percentage;
    }

    public int getScoreId() { return scoreId; }
    public void setScoreId(int scoreId) { this.scoreId = scoreId; }
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public String getTestName() { return testName; }
    public void setTestName(String testName) { this.testName = testName; }
    public Date getTestDate() { return testDate; }
    public void setTestDate(Date testDate) { this.testDate = testDate; }
    public int getTotalQuestions() { return totalQuestions; }
    public void setTotalQuestions(int totalQuestions) { this.totalQuestions = totalQuestions; }
    public int getCorrectAnswers() { return correctAnswers; }
    public void setCorrectAnswers(int correctAnswers) { this.correctAnswers = correctAnswers; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public double getPercentage() { return percentage; }
    public void setPercentage(double percentage) { this.percentage = percentage; }
}
