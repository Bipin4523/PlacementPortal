package placementportal.gui;

import placementportal.dao.StudentDAO;
import placementportal.model.Student;
import placementportal.model.User;

import javax.swing.*;
import java.awt.*;

public class StudentDashboard extends JFrame {
    private Student student;
    private StudentDAO studentDAO;

    public StudentDashboard(User user) {
        this.studentDAO = new StudentDAO();
        this.student = studentDAO.getStudentByUserId(user.getId());

        if (this.student == null) {
            JOptionPane.showMessageDialog(null, "Student record not found. Please contact admin.");
            System.exit(1);
        }

        setTitle("Placement Portal - Student Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel lblWelcome = new JLabel("Welcome, " + student.getName(), SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 24));
        lblWelcome.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        mainPanel.add(lblWelcome, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Profile", new ProfilePanel(student, studentDAO));
        tabbedPane.addTab("Resume", new ResumePanel(student));
        tabbedPane.addTab("Aptitude", new AptitudePanel(student));
        tabbedPane.addTab("Mock Interview", new MockInterviewPanel(student));
        tabbedPane.addTab("Company Eligibility", new EligibilityPanel(student));
        tabbedPane.addTab("Eligibility Report", new ReportPanel(student));
        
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
}
