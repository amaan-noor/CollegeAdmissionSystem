package com.college.gui;

import java.awt.*;
import javax.swing.*;

import com.college.model.Student;
import com.college.service.StudentService;

public class SearchStudentFrame extends JFrame {

    private JTextField txtId;
    private JTextField txtFirstName;
    private JTextField txtLastName;
    private JTextField txtFather;
    private JTextField txtMother;
    private JTextField txtGender;
    private JTextField txtDOB;
    private JTextField txtMobile;
    private JTextField txtEmail;
    private JTextField txtAddress;
    private JTextField txtCourse;
    private JTextField txtSemester;
    private JTextField txtYear;
    private JTextField txtAdmission;
    private JTextField txtFees;

    private JButton btnSearch;
    private JButton btnClear;

    StudentService service = new StudentService();

    public SearchStudentFrame() {

        setTitle("Search Student");
        setSize(650,700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(17,2,10,10));

        txtId = new JTextField();

        txtFirstName = new JTextField();
        txtLastName = new JTextField();
        txtFather = new JTextField();
        txtMother = new JTextField();
        txtGender = new JTextField();
        txtDOB = new JTextField();
        txtMobile = new JTextField();
        txtEmail = new JTextField();
        txtAddress = new JTextField();
        txtCourse = new JTextField();
        txtSemester = new JTextField();
        txtYear = new JTextField();
        txtAdmission = new JTextField();
        txtFees = new JTextField();

        txtFirstName.setEditable(false);
        txtLastName.setEditable(false);
        txtFather.setEditable(false);
        txtMother.setEditable(false);
        txtGender.setEditable(false);
        txtDOB.setEditable(false);
        txtMobile.setEditable(false);
        txtEmail.setEditable(false);
        txtAddress.setEditable(false);
        txtCourse.setEditable(false);
        txtSemester.setEditable(false);
        txtYear.setEditable(false);
        txtAdmission.setEditable(false);
        txtFees.setEditable(false);

        btnSearch = new JButton("Search");
        btnClear = new JButton("Clear");

        panel.add(new JLabel("Student ID"));
        panel.add(txtId);

        panel.add(btnSearch);
        panel.add(btnClear);

        panel.add(new JLabel("First Name"));
        panel.add(txtFirstName);

        panel.add(new JLabel("Last Name"));
        panel.add(txtLastName);

        panel.add(new JLabel("Father Name"));
        panel.add(txtFather);

        panel.add(new JLabel("Mother Name"));
        panel.add(txtMother);

        panel.add(new JLabel("Gender"));
        panel.add(txtGender);

        panel.add(new JLabel("DOB"));
        panel.add(txtDOB);

        panel.add(new JLabel("Mobile"));
        panel.add(txtMobile);

        panel.add(new JLabel("Email"));
        panel.add(txtEmail);

        panel.add(new JLabel("Address"));
        panel.add(txtAddress);

        panel.add(new JLabel("Course"));
        panel.add(txtCourse);

        panel.add(new JLabel("Semester"));
        panel.add(txtSemester);

        panel.add(new JLabel("Admission Year"));
        panel.add(txtYear);

        panel.add(new JLabel("Admission Type"));
        panel.add(txtAdmission);

        panel.add(new JLabel("Fees"));
        panel.add(txtFees);

        add(new JScrollPane(panel));

        btnSearch.addActionListener(e -> searchStudent());

        btnClear.addActionListener(e -> clearFields());
    }

    private void searchStudent() {

        try {

            int id = Integer.parseInt(txtId.getText());

            Student s = service.findStudentById(id);

            if (s != null) {

                txtFirstName.setText(s.getFirstName());
                txtLastName.setText(s.getLastName());
                txtFather.setText(s.getFatherName());
                txtMother.setText(s.getMotherName());
                txtGender.setText(s.getGender());
                txtDOB.setText(s.getDob());
                txtMobile.setText(s.getMobile());
                txtEmail.setText(s.getEmail());
                txtAddress.setText(s.getAddress());
                txtCourse.setText(s.getCourse());
                txtSemester.setText(String.valueOf(s.getSemester()));
                txtYear.setText(String.valueOf(s.getAdmissionYear()));
                txtAdmission.setText(s.getAdmissionType());
                txtFees.setText(String.valueOf(s.getFees()));

            } else {

                JOptionPane.showMessageDialog(this, "Student Not Found");

                clearFields();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Invalid Student ID");

        }
    }

    private void clearFields() {

        txtId.setText("");
        txtFirstName.setText("");
        txtLastName.setText("");
        txtFather.setText("");
        txtMother.setText("");
        txtGender.setText("");
        txtDOB.setText("");
        txtMobile.setText("");
        txtEmail.setText("");
        txtAddress.setText("");
        txtCourse.setText("");
        txtSemester.setText("");
        txtYear.setText("");
        txtAdmission.setText("");
        txtFees.setText("");
    }
}