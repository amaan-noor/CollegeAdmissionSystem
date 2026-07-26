package com.college.service;

import com.college.dao.StudentDAO;
import com.college.model.Student;
import java.util.List;

public class StudentService {

    StudentDAO dao = new StudentDAO();

    public void addStudent(Student student) {
        dao.addStudent(student);
    }
    public void viewStudents() {
        dao.viewStudents();
    }
    public void searchStudent(int id) {
        dao.searchStudent(id);
    }
    public List<Student> getAllStudents() {
        return dao.getAllStudents();
    }
    public Student findStudentById(int id){
        return dao.findStudentById(id);
    }

    public boolean updateStudent(Student student){
        return dao.updateStudent(student);
    }
    public boolean deleteStudent(int id){
        return dao.deleteStudent(id);
    }
}