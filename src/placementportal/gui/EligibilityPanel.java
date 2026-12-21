package placementportal.gui;

import placementportal.dao.AptitudeDAO;
import placementportal.dao.CompanyDAO;
import placementportal.model.AptitudeScore;
import placementportal.model.Company;
import placementportal.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class EligibilityPanel extends JPanel {
    private Student student;
    private CompanyDAO companyDAO;
    private AptitudeDAO aptitudeDAO;
    private JTable table;
    private DefaultTableModel tableModel;

    public EligibilityPanel(Student student) {
        this.student = student;
        this.companyDAO = new CompanyDAO();
        this.aptitudeDAO = new AptitudeDAO();

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        JButton btnCheck = new JButton("Check Eligibility");
        topPanel.add(btnCheck);
        add(topPanel, BorderLayout.NORTH);

        String[] columns = {"Company", "Min CGPA", "Min Aptitude %", "Required Dept", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadCompanies();

        btnCheck.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkEligibility();
            }
        });
    }

    private void loadCompanies() {
        tableModel.setRowCount(0);
        List<Company> companies = companyDAO.getAllCompanies();
        for (Company c : companies) {
            tableModel.addRow(new Object[]{
                    c.getCompanyName(),
                    c.getMinimumCgpa(),
                    c.getMinimumAptitudePercentage(),
                    c.getRequiredDepartment(),
                    "Pending..."
            });
        }
    }

    private void checkEligibility() {
        List<AptitudeScore> scores = aptitudeDAO.getScoresByStudentId(student.getStudentId());
        double maxAptitude = 0;
        for (AptitudeScore s : scores) {
            if (s.getPercentage() > maxAptitude) {
                maxAptitude = s.getPercentage();
            }
        }

        List<Company> companies = companyDAO.getAllCompanies();
        tableModel.setRowCount(0);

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
                    c.getMinimumCgpa(),
                    c.getMinimumAptitudePercentage(),
                    c.getRequiredDepartment(),
                    isEligible ? "ELIGIBLE" : "NOT ELIGIBLE"
            });
        }
    }
}
