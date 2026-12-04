package org.example.homework.one_to_one;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    static void main() {
        AnnotationConfigApplicationContext applicationContext =
                new AnnotationConfigApplicationContext("org.example.homework.one_to_one");

        SessionFactory sessionFactory = applicationContext.getBean(SessionFactory.class);

        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();

            User user = new User("Иван");
            session.persist(user);

            UserProfile profile = new UserProfile(user);
            session.persist(profile);

            session.getTransaction().commit();
            session.clear();

            UserProfile foundProfile = session.find(UserProfile.class, profile.getId());
            System.out.println(foundProfile);

            session.clear();

            // 4. Получаем пользователя по id и печатаем связанный профиль
            User foundUser = session.find(User.class, user.getId());
            System.out.println("Связанный профиль пользователя: " + foundUser.getUserProfile());

            Transaction tx = session.beginTransaction();
            try {
                session.remove(foundUser);
                tx.commit();
            } catch (Exception e) {
                System.out.println("Ошибка при удалении пользователя раньше профиля: " + e.getMessage());
                if (tx.isActive()) {
                    tx.rollback();
                }
            } finally {
                session.close();
            }

            Session newSession = sessionFactory.openSession();
            newSession.beginTransaction();

            UserProfile profileToDelete = newSession.find(UserProfile.class, profile.getId());
            User userToDelete = newSession.find(User.class, user.getId());

            userToDelete.setUserProfile(null);
            newSession.remove(profileToDelete);
            newSession.remove(userToDelete);

            newSession.getTransaction().commit();
        }
    }
}
