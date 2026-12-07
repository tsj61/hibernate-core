package org.example.practice.service;

import org.example.practice.TransactionHelper;
import org.example.practice.entity.Course;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private final SessionFactory sessionFactory;
    private final TransactionHelper transactionHelper;

    @Autowired
    public CourseService(SessionFactory sessionFactory, TransactionHelper transactionHelper) {
        this.sessionFactory = sessionFactory;
        this.transactionHelper = transactionHelper;
    }

    public Course saveCourse(Course course) {
        return transactionHelper.executeInTransaction(session -> {
            session.persist(course);
            return course;
        });
    }

    public void enrollStudentToCourse(
            Long courseId,
            Long studentId
    ) {
        transactionHelper.executeInTransaction(session -> {
            session.createNativeMutationQuery("""
                                                      insert into student_courses (student_id, course_id)
                                                      values (:studentId, :courseId);
                                                      """)
                    .setParameter("studentId", studentId)
                    .setParameter("courseId", courseId)
                    .execute();
            /*
                Student student = session.get(Student.class, studentId);
                Course course = session.get(Course.class, courseId);
                student.getCourses().add(course);
            */
        });
    }
}
