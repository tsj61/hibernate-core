package org.example.practice.service;

import org.example.practice.TransactionHelper;
import org.example.practice.entity.Profile;
import org.example.practice.entity.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {

    private final SessionFactory sessionFactory;
    private final TransactionHelper transactionHelper;

    @Autowired
    public ProfileService(
            SessionFactory sessionFactory,
            TransactionHelper transactionHelper
    ) {
        this.sessionFactory = sessionFactory;
        this.transactionHelper = transactionHelper;
    }

    public Profile saveProfile(Profile profile) {
        return transactionHelper.executeInTransaction(session -> {
            Student student = session.get(Student.class, profile.getStudent().getId());
            profile.setStudent(student);
            session.persist(profile);
            return profile;
        });
    }

    public Profile findById(Long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.find(Profile.class, id);
        }
    }

    public Profile findByStudentId(Long studentId) {
        try (Session session = sessionFactory.openSession()) {
            return session
                    .createQuery("select p from Profile p where p.student.id=:studentId", Profile.class)
                    .setParameter("studentId", studentId)
                    .getSingleResult();
        }
    }

    public void deleteProfile(Long id) {
        transactionHelper.executeInTransaction(session -> {
            Profile profileForRemove = session.get(Profile.class, id);
            session.remove(profileForRemove);
        });
    }

}
