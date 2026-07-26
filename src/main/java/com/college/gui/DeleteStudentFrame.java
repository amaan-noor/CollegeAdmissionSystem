package com.college.gui;

import java.awt.GridLayout;

import javax.swing.*;

import com.college.model.Student;
import com.college.service.StudentService;

public class DeleteStudentFrame extends JFrame {

    private JTextField txtId;
    private JTextField txtFirstName;
    private JTextField txtLastName;
    private JTextField txtCourse;
    private JTextField txtSemester;
    private JTextField txtMobile;
    private JTextField txtFees;

    private JButton btnSearch;
    private JButton btnDelete;
    private JButton btnClear;

    StudentService service = new StudentService();

    public DeleteStudentFrame() {

        setTitle("Delete Student");
        setSize(550,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(10,2,10,10));

        txtId = new JTextField();
        txtFirstName = new JTextField();
        txtLastName = new JTextField();
        txtCourse = new JTextField();
        txtSemester = new JTextField();
        txtMobile = new JTextField();
        txtFees = new JTextField();

        txtFirstName.setEditable(false);
        txtLastName.setEditable(false);
        txtCourse.setEditable(false);
        txtSemester.setEditable(false);
        txtMobile.setEditable(false);
        txtFees.setEditable(false);

        btnSearch = new JButton("Search");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");

        panel.add(new JLabel("Student ID"));
        panel.add(txtId);

        panel.add(btnSearch);
        panel.add(btnClear);

        panel.add(new JLabel("First Name"));
        panel.add(txtFirstName);

        panel.add(new JLabel("Last Name"));
        panel.add(txtLastName);

        panel.add(new JLabel("Course"));
        panel.add(txtCourse);

        panel.add(new JLabel("Semester"));
        panel.add(txtSemester);

        panel.add(new JLabel("Mobile"));
        panel.add(txtMobile);

        panel.add(new JLabel("Fees"));
        panel.add(txtFees);

        panel.add(btnDelete);

        add(panel);

        btnSearch.addActionListener(e -> loadStudent());

        btnDelete.addActionListener(e -> deleteStudent());

        btnClear.addActionListener(e -> clearFields());

    }

    private void loadStudent(){

        try{

            int id = Integer.parseInt(txtId.getText());

            Student s = service.findStudentById(id);

            if(s != null){

                txtFirstName.setText(s.getFirstName());
                txtLastName.setText(s.getLastName());
                txtCourse.setText(s.getCourse());
                txtSemester.setText(String.valueOf(s.getSemester()));
                txtMobile.setText(s.getMobile());
                txtFees.setText(String.valueOf(s.getFees()));

            }else{

                JOptionPane.showMessageDialog(this,
                        "Student Not Found");

                clearFields();

            }

        }catch(Exception e){

            JOptionPane.showMessageDialog(this,
                    "Invalid Student ID");

        }

    }

    private void deleteStudent(){

        try{

            int id = Integer.parseInt(txtId.getText());

            int option = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this student?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if(option == JOptionPane.YES_OPTION){

                boolean deleted = service.deleteStudent(id);

                if(deleted){

                    JOptionPane.showMessageDialog(this,
                            "Student Deleted Successfully");

                    clearFields();

                }else{

                    JOptionPane.showMessageDialog(this,
                            "Delete Failed");

                }

            }

        }catch(Exception e){

            JOptionPane.showMessageDialog(this,
                    "Invalid Student ID");

        }

    }

    private void clearFields(){

        txtId.setText("");
        txtFirstName.setText("");
        txtLastName.setText("");
        txtCourse.setText("");
        txtSemester.setText("");
        txtMobile.setText("");
        txtFees.setText("");

    }

}