package lec_4_tasks.task1;

import org.hibernate.SessionFactory;

import org.hibernate.Session;

import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Main {
    public static void main(String[] args) {
  Configuration configuration = new Configuration()
          .addAnnotatedClass(Player.class)
          .configure("hibernate.cfg.xml");
            SessionFactory sessionFactory = configuration.buildSessionFactory();

        Session session = sessionFactory.getCurrentSession();
        Transaction transaction=  session.beginTransaction();

           Player player = new Player(1,"mohamed",20,true);
           session.save(player);
             player.setAge(22);
             player.setName("ali");
             session.update(player);
             session.remove(player);
           Player player2 = new Player(2,"Ahmed",23,true);
           session.save(player2);
           player2.setName("mohamed");
           player2.setStatus(true);
           session.update(player2);
           session.remove(player2);
           Player player3 = new Player(3,"Amin",21,false);

            Player player4 = session.get(Player.class,1);
           System.out.println(player4);

           transaction.commit();

    session.close();
        sessionFactory.close();
    }
}
