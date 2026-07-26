package com.college.gui;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnExit;

    public LoginFrame() {

        setTitle("College Admission Management System");
        setSize(500,350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel heading = new JLabel("COLLEGE ADMISSION SYSTEM");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setBounds(60,20,400,30);

        JLabel subHeading = new JLabel("Admin Login");
        subHeading.setFont(new Font("Segoe UI", Font.PLAIN,18));
        subHeading.setBounds(180,60,150,30);

        JLabel lblUser = new JLabel("Username");
        lblUser.setBounds(70,120,100,25);

        txtUsername = new JTextField();
        txtUsername.setBounds(170,120,220,30);

        JLabel lblPass = new JLabel("Password");
        lblPass.setBounds(70,170,100,25);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(170,170,220,30);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(120,240,100,35);

        btnExit = new JButton("Exit");
        btnExit.setBounds(260,240,100,35);

        panel.add(heading);
        panel.add(subHeading);
        panel.add(lblUser);
        panel.add(txtUsername);
        panel.add(lblPass);
        panel.add(txtPassword);
        panel.add(btnLogin);
        panel.add(btnExit);

        add(panel);

        btnExit.addActionListener(e -> System.exit(0));

        btnLogin.addActionListener(e -> login());
    }

    private void login() {

        String username = txtUsername.getText();
        String password = String.valueOf(txtPassword.getPassword());

        if(username.equals("admin") && password.equals("1234")){

            JOptionPane.showMessageDialog(this, "Login Successful!");

            dispose();

            new Dashboard().setVisible(true);
                    

        }else{

            JOptionPane.showMessageDialog(this,
                    "Invalid Username or Password");
        }

    }
}