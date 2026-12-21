package placementportal.gui;

import placementportal.dao.AptitudeDAO;
import placementportal.dao.CompanyDAO;
import placementportal.dao.MockInterviewDAO;
import placementportal.model.AptitudeScore;
import placementportal.model.Company;
import placementportal.model.MockInterview;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminDashboard extends JFrame {
    public AdminDashboard() {
        setTitle("Placement Portal - Admin Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel lblWelcome = new JLabel("Admin Dashboard", SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 24));
        lblWelcome.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        mainPanel.add(lblWelcome, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        
        tabbedPane.addTab("Aptitude Scores", createAptitudePanel());
        tabbedPane.addTab("Mock Interviews", createMockInterviewPanel());
        tabbedPane.addTab("Companies", createCompaniesPanel());

        mainPanel.add(tabbedPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
        bottomPanel.add(btnLogout);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JPanel createAptitudePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        AptitudeDAO dao = new AptitudeDAO();
        List<AptitudeScore> scores = dao.getAllScores();

        String[] cols = {"Student ID", "Test Name", "Date", "Score", "Percentage"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        for (AptitudeScore s : scores) {
            model.addRow(new Object[]{s.getStudentId(), s.getTestName(), s.getTestDate(), s.getScore(), s.getPercentage()});
        }
        JTable table = new JTable(model);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createMockInterviewPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        MockInterviewDAO dao = new MockInterviewDAO();
        List<MockInterview> interviews = dao.getAllInterviews();

        String[] cols = {"Student ID", "Company", "Date", "Tech", "Comm", "Overall", "Feedback"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        for (MockInterview i : interviews) {
            model.addRow(new Object[]{i.getStudentId(), i.getCompanyName(), i.getInterviewDate(), i.getTechnicalScore(), i.getCommunicationScore(), i.getOverallScore(), i.getFeedback()});
        }
        JTable table = new JTable(model);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createCompaniesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        CompanyDAO dao = new CompanyDAO();
        List<Company> companies = dao.getAllCompanies();

        String[] cols = {"Company ID", "Name", "Min CGPA", "Min Aptitude %", "Dept"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        for (Company c : companies) {
            model.addRow(new Object[]{c.getCompanyId(), c.getCompanyName(), c.getMinimumCgpa(), c.getMinimumAptitudePercentage(), c.getRequiredDepartment()});
        }
        JTable table = new JTable(model);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }
}
