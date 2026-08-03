package com.madesh.student_management_hibernate.dao;

import com.madesh.student_management_hibernate.entity.Student;
import com.madesh.student_management_hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class StudentDAO {

    // Save
    public void saveStudent(Student student) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        session.persist(student);

        transaction.commit();
        session.close();

        System.out.println("Student Saved Successfully...");
    }

    // Get by ID
    public Student getStudentById(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Student student = session.get(Student.class, id);

        session.close();

        return student;
    }

    // Get All
    public List<Student> getAllStudents() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Student> students =
                session.createQuery("from Student", Student.class).list();

        session.close();

        return students;
    }

    // Update
    public void updateStudent(Student student) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        session.merge(student);

        transaction.commit();
        session.close();

        System.out.println("Student Updated Successfully...");
    }

    // Delete
    public void deleteStudent(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        Student student = session.get(Student.class, id);

        if (student != null) {
            session.remove(student);
            System.out.println("Student Deleted Successfully...");
        } else {
            System.out.println("Student Not Found.");
        }

        transaction.commit();
        session.close();
    }

}