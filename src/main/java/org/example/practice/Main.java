package org.example.practice;

import org.example.practice.entity.Group;
import org.example.practice.entity.Student;
import org.example.practice.service.GroupService;
import org.example.practice.service.ProfileService;
import org.example.practice.service.StudentService;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        mainManyToOne();
    }

    private static void mainManyToOne() {
        AnnotationConfigApplicationContext applicationContext =
                new AnnotationConfigApplicationContext("org.example.practice");

        SessionFactory sessionFactory = applicationContext.getBean(SessionFactory.class);

        StudentService studentService = applicationContext.getBean(StudentService.class);
        ProfileService profileService = applicationContext.getBean(ProfileService.class);
        GroupService groupService = applicationContext.getBean(GroupService.class);

        Group group1 = groupService.saveGroup("1", 1234L);
        Group group2 = groupService.saveGroup("2", 1235L);
        Group group3 = groupService.saveGroup("2", 1236L);

        Student newStudent = new Student("Vasya", 22, group1);
        Student newStudent2 = new Student("Boba", 25, group1);
        Student newStudent3 = new Student("Vanya", 27, group2);

        studentService.saveStudent(newStudent);
        studentService.saveStudent(newStudent2);
        studentService.saveStudent(newStudent3);

        System.out.println("--------------------");
        groupService.findAll();

    }
}
