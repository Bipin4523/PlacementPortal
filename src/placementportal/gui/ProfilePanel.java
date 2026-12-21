package placementportal.gui;

import placementportal.dao.StudentDAO;
import placementportal.model.Student;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProfilePanel extends JPanel {
    private Student student;
    private StudentDAO studentDAO;

    private JTextField txtName, txtEmail, txtPhone, txtDepartment, txtCgpa, txtGradYear;

    public ProfilePanel(Student student, StudentDAO studentDAO) {
        this.student = student;
        this.studentDAO = studentDAO;

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;
        
        formPanel.add(new JLabel("Name:"), getGbc(gbc, 0, row));
        txtName = new JTextField(student.getName(), 20);
        formPanel.add(txtName, getGbc(gbc, 1, row++));

        formPanel.add(new JLabel("Email:"), getGbc(gbc, 0, row));
        txtEmail = new JTextField(student.getEmail(), 20);
        formPanel.add(txtEmail, getGbc(gbc, 1, row++));

        formPanel.add(new JLabel("Phone:"), getGbc(gbc, 0, row));
        txtPhone = new JTextField(student.getPhone(), 20);
        formPanel.add(txtPhone, getGbc(gbc, 1, row++));

        formPanel.add(new JLabel("Department:"), getGbc(gbc, 0, row));
        txtDepartment = new JTextField(student.getDepartment(), 20);
        formPanel.add(txtDepartment, getGbc(gbc, 1, row++));

        formPanel.add(new JLabel("CGPA:"), getGbc(gbc, 0, row));
        txtCgpa = new JTextField(String.valueOf(student.getCgpa()), 20);
        formPanel.add(txtCgpa, getGbc(gbc, 1, row++));

        formPanel.add(new JLabel("Graduation Year:"), getGbc(gbc, 0, row));
        txtGradYear = new JTextField(String.valueOf(student.getGraduationYear()), 20);
        formPanel.add(txtGradYear, getGbc(gbc, 1, row++));

        add(formPanel, BorderLayout.CENTER);

        JButton btnSave = new JButton("Save Profile");
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveProfile();
            }
        });
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnSave);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private GridBagConstraints getGbc(GridBagConstraints gbc, int x, int y) {
        gbc.gridx = x;
        gbc.gridy = y;
        return gbc;
    }

    private void saveProfile() {
        try {
            String name = txtName.getText().trim();
            String email = txtEmail.getText().trim();
            String phone = txtPhone.getText().trim();
            String dept = txtDepartment.getText().trim();
            String cgpaStr = txtCgpa.getText().trim();
            String yearStr = txtGradYear.getText().trim();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || dept.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Required fields cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double cgpa = Double.parseDouble(cgpaStr);
            int year = Integer.parseInt(yearStr);

            if (cgpa < 0 || cgpa > 10) {
                JOptionPane.showMessageDialog(this, "CGPA must be between 0 and 10", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            student.setName(name);
            student.setEmail(email);
            student.setPhone(phone);
            student.setDepartment(dept);
            student.setCgpa(cgpa);
            student.setGraduationYear(year);

            if (studentDAO.updateStudent(student)) {
                JOptionPane.showMessageDialog(this, "Profile updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update profile", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid numbers for CGPA or Graduation Year", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
