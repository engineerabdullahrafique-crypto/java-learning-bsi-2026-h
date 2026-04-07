package utils;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateDB {

    private static SessionFactory factory;

    static {
        try {
            Configuration config = new Configuration();
            config.configure("hibernate.cfg.xml");

            factory = config.buildSessionFactory();

        } catch (Throwable ex) {
            System.err.println("Failed to create SessionFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static Session getSession() {
        return factory.openSession();
    }

    public static void shutdown() {
        if (factory != null) {
            factory.close();
        }
    }
}