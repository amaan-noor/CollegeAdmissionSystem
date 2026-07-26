package com.college.gui;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.college.model.Student;
import com.college.service.StudentService;

public class ViewStudentFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    StudentService service = new StudentService();

    public ViewStudentFrame() {

        setTitle("View Students");
        setSize(1000, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columns = {
                "ID",
                "First Name",
                "Last Name",
                "Course",
                "Semester",
                "Mobile",
                "Admission",
                "Fees"
        };

        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        JButton refresh = new JButton("Refresh");

        refresh.addActionListener(e -> loadStudents());

        add(scrollPane, BorderLayout.CENTER);
        add(refresh, BorderLayout.SOUTH);

        loadStudents();
    }

    private void loadStudents() {

        model.setRowCount(0);

        List<Student> list = service.getAllStudents();

        for (Student s : list) {

            model.addRow(new Object[]{

                    s.getId(),
                    s.getFirstName(),
                    s.getLastName(),
                    s.getCourse(),
                    s.getSemester(),
                    s.getMobile(),
                    s.getAdmissionType(),
                    s.getFees()

            });

        }

    }

}