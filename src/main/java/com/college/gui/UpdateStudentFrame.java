package com.college.gui;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import com.college.model.Student;
import com.college.service.StudentService;

public class UpdateStudentFrame extends JFrame {

    private JTextField txtId;
    private JTextField txtFirstName;
    private JTextField txtLastName;
    private JTextField txtFatherName;
    private JTextField txtMotherName;
    private JTextField txtDOB;
    private JTextField txtMobile;
    private JTextField txtEmail;
    private JTextField txtAddress;
    private JTextField txtSemester;
    private JTextField txtAdmissionYear;
    private JTextField txtFees;

    private JComboBox<String> cmbGender;
    private JComboBox<String> cmbCourse;
    private JComboBox<String> cmbAdmissionType;

    private JButton btnLoad;
    private JButton btnUpdate;

    private StudentService service = new StudentService();

    public UpdateStudentFrame() {

        setTitle("Update Student");
        setSize(600,700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(16,2,10,10));

        txtId = new JTextField();
        txtFirstName = new JTextField();
        txtLastName = new JTextField();
        txtFatherName = new JTextField();
        txtMotherName = new JTextField();
        txtDOB = new JTextField();
        txtMobile = new JTextField();
        txtEmail = new JTextField();
        txtAddress = new JTextField();
        txtSemester = new JTextField();
        txtAdmissionYear = new JTextField();
        txtFees = new JTextField();

        cmbGender = new JComboBox<>(new String[]{"Male","Female","Other"});

        cmbCourse = new JComboBox<>(new String[]{
                "B.Tech CSE",
                "BCA",
                "BBA",
                "MBA",
                "MCA"
        });

        cmbAdmissionType = new JComboBox<>(new String[]{
                "New",
                "Old"
        });

        btnLoad = new JButton("Load");
        btnUpdate = new JButton("Update");

        panel.add(new JLabel("Student ID"));
        panel.add(txtId);

        panel.add(btnLoad);
        panel.add(new JLabel(""));

        panel.add(new JLabel("First Name"));
        panel.add(txtFirstName);

        panel.add(new JLabel("Last Name"));
        panel.add(txtLastName);

        panel.add(new JLabel("Father Name"));
        panel.add(txtFatherName);

        panel.add(new JLabel("Mother Name"));
        panel.add(txtMotherName);

        panel.add(new JLabel("Gender"));
        panel.add(cmbGender);

        panel.add(new JLabel("DOB"));
        panel.add(txtDOB);

        panel.add(new JLabel("Mobile"));
        panel.add(txtMobile);

        panel.add(new JLabel("Email"));
        panel.add(txtEmail);

        panel.add(new JLabel("Address"));
        panel.add(txtAddress);

        panel.add(new JLabel("Course"));
        panel.add(cmbCourse);

        panel.add(new JLabel("Semester"));
        panel.add(txtSemester);

        panel.add(new JLabel("Admission Year"));
        panel.add(txtAdmissionYear);

        panel.add(new JLabel("Admission Type"));
        panel.add(cmbAdmissionType);

        panel.add(new JLabel("Fees"));
        panel.add(txtFees);

        panel.add(btnUpdate);

        add(panel);

        btnLoad.addActionListener(e -> loadStudent());

        btnUpdate.addActionListener(e -> updateStudent());
    }

    private void loadStudent() {

        try {

            int id = Integer.parseInt(txtId.getText());

            Student student = service.findStudentById(id);

            if(student != null){

                txtFirstName.setText(student.getFirstName());
                txtLastName.setText(student.getLastName());
                txtFatherName.setText(student.getFatherName());
                txtMotherName.setText(student.getMotherName());
                cmbGender.setSelectedItem(student.getGender());
                txtDOB.setText(student.getDob());
                txtMobile.setText(student.getMobile());
                txtEmail.setText(student.getEmail());
                txtAddress.setText(student.getAddress());
                cmbCourse.setSelectedItem(student.getCourse());
                txtSemester.setText(String.valueOf(student.getSemester()));
                txtAdmissionYear.setText(String.valueOf(student.getAdmissionYear()));
                cmbAdmissionType.setSelectedItem(student.getAdmissionType());
                txtFees.setText(String.valueOf(student.getFees()));

            }else{

                JOptionPane.showMessageDialog(this,"Student Not Found");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,"Invalid Student ID");

        }

    }

    private void updateStudent() {

        try {

            Student student = new Student();

            student.setId(Integer.parseInt(txtId.getText()));
            student.setFirstName(txtFirstName.getText());
            student.setLastName(txtLastName.getText());
            student.setFatherName(txtFatherName.getText());
            student.setMotherName(txtMotherName.getText());
            student.setGender(cmbGender.getSelectedItem().toString());
            student.setDob(txtDOB.getText());
            student.setMobile(txtMobile.getText());
            student.setEmail(txtEmail.getText());
            student.setAddress(txtAddress.getText());
            student.setCourse(cmbCourse.getSelectedItem().toString());
            student.setSemester(Integer.parseInt(txtSemester.getText()));
            student.setAdmissionYear(Integer.parseInt(txtAdmissionYear.getText()));
            student.setAdmissionType(cmbAdmissionType.getSelectedItem().toString());
            student.setFees(Double.parseDouble(txtFees.getText()));

            boolean updated = service.updateStudent(student);

            if(updated){

                JOptionPane.showMessageDialog(this,
                        "Student Updated Successfully");

            }else{

                JOptionPane.showMessageDialog(this,
                        "Update Failed");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Please Enter Valid Details");

        }

    }

}
