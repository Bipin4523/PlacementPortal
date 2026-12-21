package placementportal.gui;

import placementportal.dao.MockInterviewDAO;
import placementportal.model.MockInterview;
import placementportal.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.util.List;

public class MockInterviewPanel extends JPanel {
    private Student student;
    private MockInterviewDAO mockInterviewDAO;
    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField txtCompany, txtDate, txtInterviewer, txtTechScore, txtCommScore;
    private JTextArea txtFeedback;

    public MockInterviewPanel(Student student) {
        this.student = student;
        this.mockInterviewDAO = new MockInterviewDAO();

        setLayout(new BorderLayout());

        // Top Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Add Mock Interview"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;
        formPanel.add(new JLabel("Company Name:"), getGbc(gbc, 0, row));
        txtCompany = new JTextField(15);
        formPanel.add(txtCompany, getGbc(gbc, 1, row++));

        formPanel.add(new JLabel("Interview Date (YYYY-MM-DD):"), getGbc(gbc, 0, row));
        txtDate = new JTextField(10);
        formPanel.add(txtDate, getGbc(gbc, 1, row++));

        formPanel.add(new JLabel("Interviewer:"), getGbc(gbc, 0, row));
        txtInterviewer = new JTextField(15);
        formPanel.add(txtInterviewer, getGbc(gbc, 1, row++));

        formPanel.add(new JLabel("Technical Score (0-10):"), getGbc(gbc, 0, row));
        txtTechScore = new JTextField(5);
        formPanel.add(txtTechScore, getGbc(gbc, 1, row++));

        formPanel.add(new JLabel("Communication Score (0-10):"), getGbc(gbc, 0, row));
        txtCommScore = new JTextField(5);
        formPanel.add(txtCommScore, getGbc(gbc, 1, row++));

        formPanel.add(new JLabel("Feedback:"), getGbc(gbc, 0, row));
        txtFeedback = new JTextArea(3, 20);
        formPanel.add(new JScrollPane(txtFeedback), getGbc(gbc, 1, row++));

        JButton btnAdd = new JButton("Add Mock Interview");
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(btnAdd, gbc);

        add(formPanel, BorderLayout.NORTH);

        // Table Panel
        String[] columns = {"Company", "Date", "Interviewer", "Tech", "Comm", "Overall", "Feedback"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadTableData();

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addInterview();
            }
        });
    }

    private GridBagConstraints getGbc(GridBagConstraints gbc, int x, int y) {
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = 1;
        return gbc;
    }

    private void addInterview() {
        try {
            String company = txtCompany.getText().trim();
            String dateStr = txtDate.getText().trim();
            String interviewer = txtInterviewer.getText().trim();
            double tech = Double.parseDouble(txtTechScore.getText().trim());
            double comm = Double.parseDouble(txtCommScore.getText().trim());
            String feedback = txtFeedback.getText().trim();

            if (company.isEmpty() || dateStr.isEmpty() || interviewer.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Required fields cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (tech < 0 || tech > 10 || comm < 0 || comm > 10) {
                JOptionPane.showMessageDialog(this, "Scores must be between 0 and 10.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Date date = Date.valueOf(dateStr);
            double overall = (tech + comm) / 2.0;

            MockInterview interview = new MockInterview(0, student.getStudentId(), company, date, interviewer, tech, comm, overall, feedback);
            
            if (mockInterviewDAO.addMockInterview(interview)) {
                JOptionPane.showMessageDialog(this, "Interview added successfully!");
                loadTableData();
                txtCompany.setText("");
                txtDate.setText("");
                txtInterviewer.setText("");
                txtTechScore.setText("");
                txtCommScore.setText("");
                txtFeedback.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add interview.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Invalid date format or number values.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadTableData() {
        tableModel.setRowCount(0);
        List<MockInterview> interviews = mockInterviewDAO.getInterviewsByStudentId(student.getStudentId());
        for (MockInterview i : interviews) {
            tableModel.addRow(new Object[]{
                    i.getCompanyName(),
                    i.getInterviewDate(),
                    i.getInterviewer(),
                    i.getTechnicalScore(),
                    i.getCommunicationScore(),
                    i.getOverallScore(),
                    i.getFeedback()
            });
        }
    }
}
