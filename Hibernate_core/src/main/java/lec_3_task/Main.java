package lec_3_task;

import lec_3_task.model.Teacher;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Teacher.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Teacher t = new Teacher();
        t.setName("Ahmed");
        t.setAge(18);
        t.setAddress("Cairo");
        session.save(t);

        tx.commit();
        session.close();
        factory.close();
    }
}