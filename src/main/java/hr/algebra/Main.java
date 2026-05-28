package hr.algebra;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import javax.sql.DataSource;

public class Main {
    public static void main(String[] args) {

                try {
                    SessionFactory sessionFactory = new Configuration()
                            .configure("hibernate.cfg.xml")
                            .buildSessionFactory();

                    System.out.println("Hibernate spojen na bazu!");

                    Session session = sessionFactory.openSession();
                    System.out.println("Session otvoren!");

                    session.close();
                    sessionFactory.close();

                } catch (Exception e) {
                    System.out.println("Greška pri spajanju:");
                    e.printStackTrace();
                }

    }
    
}
