package placementportal.model;

import java.sql.Timestamp;

public class Resume {
    private int resumeId;
    private int studentId;
    private String fileName;
    private String filePath;
    private Timestamp uploadedDate;

    public Resume(int resumeId, int studentId, String fileName, String filePath, Timestamp uploadedDate) {
        this.resumeId = resumeId;
        this.studentId = studentId;
        this.fileName = fileName;
        this.filePath = filePath;
        this.uploadedDate = uploadedDate;
    }

    public int getResumeId() { return resumeId; }
    public void setResumeId(int resumeId) { this.resumeId = resumeId; }
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }
    public Timestamp getUploadedDate() { return uploadedDate; }
    public void setUploadedDate(Timestamp uploadedDate) { this.uploadedDate = uploadedDate; }
}
