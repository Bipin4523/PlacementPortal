package placementportal.gui;

import placementportal.dao.AptitudeDAO;
import placementportal.model.AptitudeScore;
import placementportal.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.util.List;

public class AptitudePanel extends JPanel {
    private Student student;
    private AptitudeDAO aptitudeDAO;
    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField txtTestName, txtTestDate, txtTotalQuestions, txtCorrectAnswers;

    public AptitudePanel(Student student) {
        this.student = student;
        this.aptitudeDAO = new AptitudeDAO();

        setLayout(new BorderLayout());

        // Top Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Add New Aptitude Score"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        formPanel.add(new JLabel("Test Name:"), getGbc(gbc, 0, 0));
        txtTestName = new JTextField(15);
        formPanel.add(txtTestName, getGbc(gbc, 1, 0));

        formPanel.add(new JLabel("Test Date (YYYY-MM-DD):"), getGbc(gbc, 2, 0));
        txtTestDate = new JTextField(10);
        formPanel.add(txtTestDate, getGbc(gbc, 3, 0));

        formPanel.add(new JLabel("Total Questions:"), getGbc(gbc, 0, 1));
        txtTotalQuestions = new JTextField(10);
        formPanel.add(txtTotalQuestions, getGbc(gbc, 1, 1));

        formPanel.add(new JLabel("Correct Answers:"), getGbc(gbc, 2, 1));
        txtCorrectAnswers = new JTextField(10);
        formPanel.add(txtCorrectAnswers, getGbc(gbc, 3, 1));

        JButton btnAdd = new JButton("Add Score");
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(btnAdd, gbc);

        add(formPanel, BorderLayout.NORTH);

        // Table Panel
        String[] columns = {"Test Name", "Date", "Total Questions", "Correct Answers", "Score", "Percentage"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadTableData();

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addScore();
            }
        });
    }

    private GridBagConstraints getGbc(GridBagConstraints gbc, int x, int y) {
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        return gbc;
    }

    private void addScore() {
        try {
            String name = txtTestName.getText().trim();
            String dateStr = txtTestDate.getText().trim();
            int total = Integer.parseInt(txtTotalQuestions.getText().trim());
            int correct = Integer.parseInt(txtCorrectAnswers.getText().trim());

            if (name.isEmpty() || dateStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Required fields cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (total <= 0 || correct < 0 || correct > total) {
                JOptionPane.showMessageDialog(this, "Invalid questions/answers values.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Date date = Date.valueOf(dateStr);
            double percentage = ((double) correct / total) * 100.0;

            AptitudeScore score = new AptitudeScore(0, student.getStudentId(), name, date, total, correct, correct, percentage);
            
            if (aptitudeDAO.addAptitudeScore(score)) {
                JOptionPane.showMessageDialog(this, "Score added successfully!");
                loadTableData();
                txtTestName.setText("");
                txtTestDate.setText("");
                txtTotalQuestions.setText("");
                txtCorrectAnswers.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add score.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Invalid date format or number values.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadTableData() {
        tableModel.setRowCount(0);
        List<AptitudeScore> scores = aptitudeDAO.getScoresByStudentId(student.getStudentId());
        for (AptitudeScore s : scores) {
            tableModel.addRow(new Object[]{
                    s.getTestName(),
                    s.getTestDate(),
                    s.getTotalQuestions(),
                    s.getCorrectAnswers(),
                    s.getScore(),
                    s.getPercentage()
            });
        }
    }
}
