package com.madesh.student_management_hibernate.main;

import com.madesh.student_management_hibernate.dao.StudentDAO;
import com.madesh.student_management_hibernate.entity.Address;
import com.madesh.student_management_hibernate.entity.Student;
import com.madesh.student_management_hibernate.util.HibernateUtil;

import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // ===========================
        // SAVE
        // ===========================

        Address address = new Address();
        address.setDoorNo("22A");
        address.setStreet("MG Road");
        address.setCity("Coimbatore");
        address.setPincode("641035");

        Student student = new Student();
        student.setName("Madesh");
        student.setEmail("madesh@gmail.com");
        student.setPhone("9876543210");
        student.setAddress(address);

        dao.saveStudent(student);

        // Get the generated ID
        int studentId = student.getStudentId();

        // ===========================
        // GET BY ID
        // ===========================

        Student s = dao.getStudentById(studentId);

        if (s != null) {
            System.out.println("\n===== STUDENT BY ID =====");
            System.out.println("ID      : " + s.getStudentId());
            System.out.println("Name    : " + s.getName());
            System.out.println("Email   : " + s.getEmail());
            System.out.println("Phone   : " + s.getPhone());
            System.out.println("City    : " + s.getAddress().getCity());
        }

        // ===========================
        // GET ALL
        // ===========================

        System.out.println("\n===== ALL STUDENTS =====");

        List<Student> students = dao.getAllStudents();

        for (Student st : students) {

            System.out.println("----------------------------");
            System.out.println("ID      : " + st.getStudentId());
            System.out.println("Name    : " + st.getName());
            System.out.println("Email   : " + st.getEmail());
            System.out.println("Phone   : " + st.getPhone());
            System.out.println("City    : " + st.getAddress().getCity());
        }

        // ===========================
        // UPDATE
        // ===========================

        Student updateStudent = dao.getStudentById(studentId);

        if (updateStudent != null) {

            updateStudent.setName("Madesh R");
            updateStudent.setEmail("madeshr@gmail.com");

            dao.updateStudent(updateStudent);
        }

        // ===========================
        // DELETE
        // ===========================

        dao.deleteStudent(studentId);

        // ===========================
        // CLOSE SESSION FACTORY
        // ===========================

        HibernateUtil.getSessionFactory().close();
    }
}