package com.college.gui;

import java.awt.*;
import javax.swing.*;

import com.college.model.Student;
import com.college.service.StudentService;

public class AddStudentFrame extends JFrame {

    JTextField txtFirstName, txtLastName, txtFather, txtMother;
    JTextField txtDOB, txtMobile, txtEmail, txtAddress;
    JTextField txtSemester, txtYear, txtFees;

    JComboBox<String> genderBox;
    JComboBox<String> courseBox;
    JComboBox<String> admissionBox;

    JButton btnSave, btnReset;

    StudentService service = new StudentService();

    public AddStudentFrame() {

        setTitle("New Student Admission");
        setSize(600,700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(15,2,10,10));

        txtFirstName = new JTextField();
        txtLastName = new JTextField();
        txtFather = new JTextField();
        txtMother = new JTextField();

        genderBox = new JComboBox<>(new String[]{"Male","Female","Other"});

        txtDOB = new JTextField();
        txtMobile = new JTextField();
        txtEmail = new JTextField();
        txtAddress = new JTextField();

        courseBox = new JComboBox<>(new String[]{
                "B.Tech CSE",
                "BCA",
                "BBA",
                "MBA",
                "MCA"
        });

        txtSemester = new JTextField();
        txtYear = new JTextField();

        admissionBox = new JComboBox<>(new String[]{"New","Old"});

        txtFees = new JTextField();

        btnSave = new JButton("Save");
        btnReset = new JButton("Reset");

        panel.add(new JLabel("First Name"));
        panel.add(txtFirstName);

        panel.add(new JLabel("Last Name"));
        panel.add(txtLastName);

        panel.add(new JLabel("Father Name"));
        panel.add(txtFather);

        panel.add(new JLabel("Mother Name"));
        panel.add(txtMother);

        panel.add(new JLabel("Gender"));
        panel.add(genderBox);

        panel.add(new JLabel("DOB (YYYY-MM-DD)"));
        panel.add(txtDOB);

        panel.add(new JLabel("Mobile"));
        panel.add(txtMobile);

        panel.add(new JLabel("Email"));
        panel.add(txtEmail);

        panel.add(new JLabel("Address"));
        panel.add(txtAddress);

        panel.add(new JLabel("Course"));
        panel.add(courseBox);

        panel.add(new JLabel("Semester"));
        panel.add(txtSemester);

        panel.add(new JLabel("Admission Year"));
        panel.add(txtYear);

        panel.add(new JLabel("Admission Type"));
        panel.add(admissionBox);

        panel.add(new JLabel("Fees"));
        panel.add(txtFees);

        panel.add(btnSave);
        panel.add(btnReset);

        add(panel);

        btnSave.addActionListener(e -> saveStudent());

        btnReset.addActionListener(e -> clearForm());
    }

    private void saveStudent() {

        try {

            Student student = new Student();

            student.setFirstName(txtFirstName.getText());
            student.setLastName(txtLastName.getText());
            student.setFatherName(txtFather.getText());
            student.setMotherName(txtMother.getText());
            student.setGender(genderBox.getSelectedItem().toString());
            student.setDob(txtDOB.getText());
            student.setMobile(txtMobile.getText());
            student.setEmail(txtEmail.getText());
            student.setAddress(txtAddress.getText());
            student.setCourse(courseBox.getSelectedItem().toString());
            student.setSemester(Integer.parseInt(txtSemester.getText()));
            student.setAdmissionYear(Integer.parseInt(txtYear.getText()));
            student.setAdmissionType(admissionBox.getSelectedItem().toString());
            student.setFees(Double.parseDouble(txtFees.getText()));

            service.addStudent(student);

            JOptionPane.showMessageDialog(this,
                    "Student Added Successfully!");

            clearForm();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter valid details.");

        }

    }

    private void clearForm(){

        txtFirstName.setText("");
        txtLastName.setText("");
        txtFather.setText("");
        txtMother.setText("");
        txtDOB.setText("");
        txtMobile.setText("");
        txtEmail.setText("");
        txtAddress.setText("");
        txtSemester.setText("");
        txtYear.setText("");
        txtFees.setText("");
    }

}
