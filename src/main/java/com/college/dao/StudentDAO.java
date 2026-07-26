package com.college.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.college.model.Student;
import com.college.util.DBConnection;

public class StudentDAO {

    public void addStudent(Student student) {

        String sql = "INSERT INTO students(first_name,last_name,father_name,mother_name,gender,dob,mobile,email,address,course,semester,admission_year,admission_type,fees) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, student.getFirstName());
            ps.setString(2, student.getLastName());
            ps.setString(3, student.getFatherName());
            ps.setString(4, student.getMotherName());
            ps.setString(5, student.getGender());
            ps.setString(6, student.getDob());
            ps.setString(7, student.getMobile());
            ps.setString(8, student.getEmail());
            ps.setString(9, student.getAddress());
            ps.setString(10, student.getCourse());
            ps.setInt(11, student.getSemester());
            ps.setInt(12, student.getAdmissionYear());
            ps.setString(13, student.getAdmissionType());
            ps.setDouble(14, student.getFees());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Added Successfully!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void viewStudents() {

    String sql = "SELECT * FROM students";

    try {

        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {

            System.out.println("----------------------------------------");
            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("first_name") + " " + rs.getString("last_name"));
            System.out.println("Father Name: " + rs.getString("father_name"));
            System.out.println("Course: " + rs.getString("course"));
            System.out.println("Semester: " + rs.getInt("semester"));
            System.out.println("Mobile: " + rs.getString("mobile"));
            System.out.println("Fees: " + rs.getDouble("fees"));
        }

        rs.close();
        st.close();
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    public void searchStudent(int id) {

        String sql = "SELECT * FROM students WHERE id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n===== Student Details =====");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("First Name: " + rs.getString("first_name"));
                System.out.println("Last Name: " + rs.getString("last_name"));
                System.out.println("Father Name: " + rs.getString("father_name"));
                System.out.println("Mother Name: " + rs.getString("mother_name"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("DOB: " + rs.getString("dob"));
                System.out.println("Mobile: " + rs.getString("mobile"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Address: " + rs.getString("address"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Semester: " + rs.getInt("semester"));
                System.out.println("Admission Year: " + rs.getInt("admission_year"));
                System.out.println("Admission Type: " + rs.getString("admission_type"));
                System.out.println("Fees: " + rs.getDouble("fees"));

            } else {
                System.out.println("Student Not Found.");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try {

            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Student s = new Student();

                s.setId(rs.getInt("id"));
                s.setFirstName(rs.getString("first_name"));
                s.setLastName(rs.getString("last_name"));
                s.setFatherName(rs.getString("father_name"));
                s.setMotherName(rs.getString("mother_name"));
                s.setGender(rs.getString("gender"));
                s.setDob(rs.getString("dob"));
                s.setMobile(rs.getString("mobile"));
                s.setEmail(rs.getString("email"));
                s.setAddress(rs.getString("address"));
                s.setCourse(rs.getString("course"));
                s.setSemester(rs.getInt("semester"));
                s.setAdmissionYear(rs.getInt("admission_year"));
                s.setAdmissionType(rs.getString("admission_type"));
                s.setFees(rs.getDouble("fees"));

                students.add(s);
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return students;
    }
    public boolean updateStudent(Student student) {

        String sql = "UPDATE students SET first_name=?, last_name=?, father_name=?, mother_name=?, gender=?, dob=?, mobile=?, email=?, address=?, course=?, semester=?, admission_year=?, admission_type=?, fees=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getFirstName());
            ps.setString(2, student.getLastName());
            ps.setString(3, student.getFatherName());
            ps.setString(4, student.getMotherName());
            ps.setString(5, student.getGender());
            ps.setString(6, student.getDob());
            ps.setString(7, student.getMobile());
            ps.setString(8, student.getEmail());
            ps.setString(9, student.getAddress());
            ps.setString(10, student.getCourse());
            ps.setInt(11, student.getSemester());
            ps.setInt(12, student.getAdmissionYear());
            ps.setString(13, student.getAdmissionType());
            ps.setDouble(14, student.getFees());
            ps.setInt(15, student.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public Student findStudentById(int id) {

        String sql = "SELECT * FROM students WHERE id=?";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Student s = new Student();

                s.setId(rs.getInt("id"));
                s.setFirstName(rs.getString("first_name"));
                s.setLastName(rs.getString("last_name"));
                s.setFatherName(rs.getString("father_name"));
                s.setMotherName(rs.getString("mother_name"));
                s.setGender(rs.getString("gender"));
                s.setDob(rs.getString("dob"));
                s.setMobile(rs.getString("mobile"));
                s.setEmail(rs.getString("email"));
                s.setAddress(rs.getString("address"));
                s.setCourse(rs.getString("course"));
                s.setSemester(rs.getInt("semester"));
                s.setAdmissionYear(rs.getInt("admission_year"));
                s.setAdmissionType(rs.getString("admission_type"));
                s.setFees(rs.getDouble("fees"));

                return s;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    public boolean deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id=?";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
