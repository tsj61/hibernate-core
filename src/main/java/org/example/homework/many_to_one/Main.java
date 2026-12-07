package org.example.homework.many_to_one;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Main {

    static void main() {
        AnnotationConfigApplicationContext applicationContext =
                new AnnotationConfigApplicationContext("org.example.homework.many_to_one");

        SessionFactory sessionFactory = applicationContext.getBean(SessionFactory.class);

        Session session = sessionFactory.openSession();

        User user = new User();
        User user2 = new User();
        Post post = new Post(user);
        Post post2 = new Post(user);

        session.beginTransaction();
        session.persist(user);
        session.persist(user2);
        session.persist(post);
        session.persist(post2);
        session.getTransaction().commit();

        session.close();

        session = sessionFactory.openSession();
        List<User> users = session.createQuery("""
                                                       select u from User u
                                                       join fetch u.allUserPosts p
                                                       """, User.class).getResultList();
        session.close();

        System.out.println(users);

        /*
        С EAGER
            Hibernate: select u1_0.id,aup1_0.user_id,aup1_0.id from users u1_0 left join posts aup1_0 on
            u1_0.id=aup1_0.user_id where u1_0.id=?

         С LAZY
            Hibernate: select u1_0.id from users u1_0 where u1_0.id=?
            Exception in thread "main" org.hibernate.LazyInitializationException: Cannot lazily initialize
            collection of role 'org.example.homework.many_to_one.User.allUserPosts' with key '1' (no session)

         С JOIN FETCH
            Hibernate: select u1_0.id,aup1_0.user_id,aup1_0.id from users u1_0 join posts aup1_0 on u1_0
            .id=aup1_0.user_id
         */
    }
}
