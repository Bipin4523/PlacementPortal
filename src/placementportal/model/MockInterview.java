package placementportal.model;

import java.sql.Date;

public class MockInterview {
    private int interviewId;
    private int studentId;
    private String companyName;
    private Date interviewDate;
    private String interviewer;
    private double technicalScore;
    private double communicationScore;
    private double overallScore;
    private String feedback;

    public MockInterview(int interviewId, int studentId, String companyName, Date interviewDate, String interviewer, double technicalScore, double communicationScore, double overallScore, String feedback) {
        this.interviewId = interviewId;
        this.studentId = studentId;
        this.companyName = companyName;
        this.interviewDate = interviewDate;
        this.interviewer = interviewer;
        this.technicalScore = technicalScore;
        this.communicationScore = communicationScore;
        this.overallScore = overallScore;
        this.feedback = feedback;
    }

    public int getInterviewId() { return interviewId; }
    public void setInterviewId(int interviewId) { this.interviewId = interviewId; }
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public Date getInterviewDate() { return interviewDate; }
    public void setInterviewDate(Date interviewDate) { this.interviewDate = interviewDate; }
    public String getInterviewer() { return interviewer; }
    public void setInterviewer(String interviewer) { this.interviewer = interviewer; }
    public double getTechnicalScore() { return technicalScore; }
    public void setTechnicalScore(double technicalScore) { this.technicalScore = technicalScore; }
    public double getCommunicationScore() { return communicationScore; }
    public void setCommunicationScore(double communicationScore) { this.communicationScore = communicationScore; }
    public double getOverallScore() { return overallScore; }
    public void setOverallScore(double overallScore) { this.overallScore = overallScore; }
    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }
}
