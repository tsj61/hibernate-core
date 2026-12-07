package org.example.practice;

import org.example.practice.entity.Course;
import org.example.practice.entity.Group;
import org.example.practice.entity.Student;
import org.example.practice.service.CourseService;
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
        CourseService courseService = applicationContext.getBean(CourseService.class);

        Group group1 = groupService.saveGroup("1", 1234L);
        Group group2 = groupService.saveGroup("2", 1235L);
        Group group3 = groupService.saveGroup("2", 1236L);

        Student newStudent = studentService.saveStudent(new Student("Vasya", 22, group1));
        Student newStudent2 = studentService.saveStudent(new Student("Boba", 25, group2));
        Student newStudent3 = studentService.saveStudent(new Student("Vanya", 27, group3));

        Course course = courseService.saveCourse(new Course("math-1", "math"));
        Course course2 = courseService.saveCourse(new Course("math-2", "math"));
        Course course3 = courseService.saveCourse(new Course("math-3", "math"));

        courseService.enrollStudentToCourse(course.getId(), newStudent.getId());
        courseService.enrollStudentToCourse(course2.getId(), newStudent2.getId());
        courseService.enrollStudentToCourse(course3.getId(), newStudent3.getId());

        Student student = studentService.getById(2L);
        System.out.println();

        /*
            Hibernate: insert into groups (graduation_year,number) values (?,?)
            Hibernate: insert into groups (graduation_year,number) values (?,?)
            Hibernate: insert into groups (graduation_year,number) values (?,?)
            Hibernate: insert into students (student_age,group_id,student_name) values (?,?,?)
            Hibernate: insert into students (student_age,group_id,student_name) values (?,?,?)
            Hibernate: insert into students (student_age,group_id,student_name) values (?,?,?)
            Hibernate: insert into courses (name,type) values (?,?)
            Hibernate: insert into courses (name,type) values (?,?)
            Hibernate: insert into courses (name,type) values (?,?)
            Hibernate: insert into student_courses (student_id, course_id)
            values (?, ?);

            Hibernate: insert into student_courses (student_id, course_id)
            values (?, ?);

            Hibernate: insert into student_courses (student_id, course_id)
            values (?, ?);

            Hibernate: select s1_0.id,s1_0.student_age,g1_0.id,g1_0.graduation_year,g1_0.number,s1_0
            .student_name,p1_0.id,p1_0.bio,p1_0.last_seen_time,c1_0.student_id,c1_1.id,c1_1.name,c1_1.type
            from students s1_0 left join groups g1_0 on g1_0.id=s1_0.group_id left join profiles p1_0 on
            s1_0.id=p1_0.student_id left join student_courses c1_0 on s1_0.id=c1_0.student_id left join
            courses c1_1 on c1_1.id=c1_0.course_id where s1_0.id=?
            Hibernate: select sl1_0.group_id,sl1_0.id,sl1_0.student_age,sl1_0.student_name,p1_0.id,p1_0
            .bio,p1_0.last_seen_time from students sl1_0 left join profiles p1_0 on sl1_0.id=p1_0
            .student_id where sl1_0.group_id=?
            Hibernate: select s1_0.course_id,s1_1.id,s1_1.student_age,g1_0.id,g1_0.graduation_year,g1_0
            .number,s1_1.student_name,p1_0.id,p1_0.bio,p1_0.last_seen_time from student_courses s1_0 join
            students s1_1 on s1_1.id=s1_0.student_id left join groups g1_0 on g1_0.id=s1_1.group_id left
            join profiles p1_0 on s1_1.id=p1_0.student_id where s1_0.course_id=?
         */

    }
}
