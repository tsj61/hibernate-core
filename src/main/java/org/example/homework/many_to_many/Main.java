package org.example.homework.many_to_many;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Main {
    static void main() {
        AnnotationConfigApplicationContext applicationContext =
                new AnnotationConfigApplicationContext("org.example.homework.many_to_many");

        SessionFactory sessionFactory = applicationContext.getBean(SessionFactory.class);

        Student student1 = new Student("student-1");
        Student student2 = new Student("student-2");
        Student student3 = new Student("student-3");

        Course course1 = new Course("course-1");
        Course course2 = new Course("course-2");
        Course course3 = new Course("course-3");

        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(student1);
            session.persist(student2);
            session.persist(student3);
            session.persist(course1);
            session.persist(course2);
            session.persist(course3);
            session.getTransaction().commit();

            session.beginTransaction();
            session.createNativeMutationQuery("""
                                                      insert into student_courses (student_id, course_id)
                                                      values (1, 1);
                                                      insert into student_courses (student_id, course_id)
                                                      values (2, 2);
                                                      insert into student_courses (student_id, course_id)
                                                      values (3, 3);
                                                      """)
                    .execute();
            session.getTransaction().commit();

        }

        try (Session session = sessionFactory.openSession()) {
            List<Course> courses = session
                    .createQuery("select c from Course c", Course.class)
                    .list();

            System.out.println();
        }
    }
}
