package org.example.practice.service;

import org.example.practice.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final SessionFactory sessionFactory;

    @Autowired
    public StudentService(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Student saveStudent(Student student) {
        Session session = sessionFactory.openSession();

        session.beginTransaction();
        session.persist(student);
        session.getTransaction().commit();

        session.close();
        return student;
    }

    public void deleteStudent(Long id) {
        Session session = sessionFactory.openSession();

        session.beginTransaction();
        Student studentForRemove = session.get(Student.class, id);
        session.remove(studentForRemove);
        session.getTransaction().commit();

        session.close();
    }

    public Student getById(Long id) {
        Session session = sessionFactory.openSession();

        Student student = session.get(Student.class, id);

        session.close();
        return student;
    }

    public List<Student> findAll() {
        Session session = sessionFactory.openSession();

        List<Student> students = session
                .createQuery("select s from Student s", Student.class)
                .list();

        session.close();
        return students;
    }

    public Student updateStudent(Student student) {
        Session session = sessionFactory.openSession();

        session.beginTransaction();
        session.merge(student);
        session.getTransaction().commit();

        session.close();
        return student;
    }


}
