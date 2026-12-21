package placementportal.gui;

import placementportal.dao.AptitudeDAO;
import placementportal.dao.CompanyDAO;
import placementportal.dao.MockInterviewDAO;
import placementportal.model.AptitudeScore;
import placementportal.model.Company;
import placementportal.model.MockInterview;
import placementportal.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ReportPanel extends JPanel {
    private Student student;
    private CompanyDAO companyDAO;
    private AptitudeDAO aptitudeDAO;
    private MockInterviewDAO mockInterviewDAO;
    
    private JLabel lblName, lblDept, lblCgpa, lblAptitude, lblInterview;
    private DefaultTableModel tableModel;

    public ReportPanel(Student student) {
        this.student = student;
        this.companyDAO = new CompanyDAO();
        this.aptitudeDAO = new AptitudeDAO();
        this.mockInterviewDAO = new MockInterviewDAO();

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new GridLayout(6, 1));
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("PLACEMENT ELIGIBILITY REPORT", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        topPanel.add(title);

        lblName = new JLabel("Student Name: " + student.getName());
        lblDept = new JLabel("Department: " + student.getDepartment());
        lblCgpa = new JLabel("CGPA: " + student.getCgpa());
        lblAptitude = new JLabel("Latest Aptitude Percentage: N/A");
        lblInterview = new JLabel("Latest Mock Interview Score: N/A");

        topPanel.add(lblName);
        topPanel.add(lblDept);
        topPanel.add(lblCgpa);
        topPanel.add(lblAptitude);
        topPanel.add(lblInterview);

        add(topPanel, BorderLayout.NORTH);

        String[] cols = {"Company", "Eligibility"};
        tableModel = new DefaultTableModel(cols, 0);
        JTable table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton btnRefresh = new JButton("Refresh Report");
        btnRefresh.addActionListener(e -> generateReport());
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnRefresh);
        add(bottomPanel, BorderLayout.SOUTH);

        generateReport();
    }

    private void generateReport() {
        // Update labels
        lblName.setText("Student Name: " + student.getName());
        lblDept.setText("Department: " + student.getDepartment());
        lblCgpa.setText("CGPA: " + student.getCgpa());

        List<AptitudeScore> aptScores = aptitudeDAO.getScoresByStudentId(student.getStudentId());
        double latestApt = 0;
        if (!aptScores.isEmpty()) {
            latestApt = aptScores.get(0).getPercentage();
            lblAptitude.setText("Latest Aptitude Percentage: " + latestApt + "%");
        }

        List<MockInterview> mockInterviews = mockInterviewDAO.getInterviewsByStudentId(student.getStudentId());
        if (!mockInterviews.isEmpty()) {
            lblInterview.setText("Latest Mock Interview Score: " + mockInterviews.get(0).getOverallScore());
        }

        // Find max aptitude for eligibility
        double maxAptitude = 0;
        for (AptitudeScore s : aptScores) {
            if (s.getPercentage() > maxAptitude) {
                maxAptitude = s.getPercentage();
            }
        }

        tableModel.setRowCount(0);
        List<Company> companies = companyDAO.getAllCompanies();
        for (Company c : companies) {
            boolean isEligible = true;

            if (student.getCgpa() < c.getMinimumCgpa()) {
                isEligible = false;
            }
            if (maxAptitude < c.getMinimumAptitudePercentage()) {
                isEligible = false;
            }
            if (student.getDepartment() == null || !student.getDepartment().equalsIgnoreCase(c.getRequiredDepartment())) {
                isEligible = false;
            }

            tableModel.addRow(new Object[]{
                    c.getCompanyName(),
                    isEligible ? "Eligible" : "Not Eligible"
            });
        }
    }
}
