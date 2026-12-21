package placementportal.gui;

import placementportal.dao.ResumeDAO;
import placementportal.model.Resume;
import placementportal.model.Student;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class ResumePanel extends JPanel {
    private Student student;
    private ResumeDAO resumeDAO;
    private JLabel lblStatus;
    private String selectedFilePath;
    private String selectedFileName;

    public ResumePanel(Student student) {
        this.student = student;
        this.resumeDAO = new ResumeDAO();

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        
        lblStatus = new JLabel("No resume uploaded.");
        lblStatus.setHorizontalAlignment(SwingConstants.CENTER);
        loadCurrentResume();
        
        JButton btnChoose = new JButton("Choose Resume");
        JButton btnSave = new JButton("Save Resume");

        btnChoose.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showOpenDialog(ResumePanel.this);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    selectedFilePath = selectedFile.getAbsolutePath();
                    selectedFileName = selectedFile.getName();
                    lblStatus.setText("Selected: " + selectedFileName);
                }
            }
        });

        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selectedFilePath == null) {
                    JOptionPane.showMessageDialog(ResumePanel.this, "Please choose a resume first.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (resumeDAO.saveOrUpdateResume(student.getStudentId(), selectedFileName, selectedFilePath)) {
                    JOptionPane.showMessageDialog(ResumePanel.this, "Resume saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadCurrentResume();
                } else {
                    JOptionPane.showMessageDialog(ResumePanel.this, "Failed to save resume.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        centerPanel.add(lblStatus);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnChoose);
        buttonPanel.add(btnSave);
        centerPanel.add(buttonPanel);

        add(centerPanel, BorderLayout.NORTH);
    }

    private void loadCurrentResume() {
        Resume resume = resumeDAO.getResumeByStudentId(student.getStudentId());
        if (resume != null) {
            lblStatus.setText("Current Resume: " + resume.getFileName() + " (Uploaded: " + resume.getUploadedDate() + ")");
        } else {
            lblStatus.setText("No resume uploaded.");
        }
    }
}
