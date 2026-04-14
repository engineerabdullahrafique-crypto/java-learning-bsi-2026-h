package utils;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import javax.swing.text.html.parser.Entity;

public class JpaUtil {
    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("PU1");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
