package com.college.gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Dashboard extends JFrame {

    public Dashboard() {

        setTitle("College Admission Dashboard");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 248, 250));

        JLabel title = new JLabel("COLLEGE ADMISSION MANAGEMENT SYSTEM");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setBounds(100, 20, 500, 40);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBounds(80, 90, 520, 280);
        buttonPanel.setLayout(new GridLayout(3, 2, 20, 20));

        JButton btnAdd = new JButton("Add Student");
        JButton btnView = new JButton("View Students");
        JButton btnSearch = new JButton("Search Student");
        JButton btnUpdate = new JButton("Update Student");
        JButton btnDelete = new JButton("Delete Student");
        JButton btnLogout = new JButton("Logout");

        Font btnFont = new Font("Segoe UI", Font.BOLD, 16);

        btnAdd.setFont(btnFont);
        btnView.setFont(btnFont);
        btnSearch.setFont(btnFont);
        btnUpdate.setFont(btnFont);
        btnDelete.setFont(btnFont);
        btnLogout.setFont(btnFont);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnView);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnLogout);

        panel.add(title);
        panel.add(buttonPanel);

        add(panel);

        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        btnAdd.addActionListener(e -> {
            new AddStudentFrame().setVisible(true);
        });


        btnView.addActionListener(e -> {
            new ViewStudentFrame().setVisible(true);
        });

        btnSearch.addActionListener(e -> {
            new SearchStudentFrame().setVisible(true);
        });

        btnUpdate.addActionListener(e -> {
            new UpdateStudentFrame().setVisible(true);
        });

        btnDelete.addActionListener(e -> {
            new DeleteStudentFrame().setVisible(true);
        });
    }
}