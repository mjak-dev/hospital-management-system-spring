package com.example.session4practice.controller.utilitties;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory factory;

    static {
        org.hibernate.cfg.Configuration configuration = new Configuration();
        configuration.configure();

        factory = configuration.buildSessionFactory();
    }

    private HibernateUtil() {

    }

    public static Session getSession() {

        return factory.openSession();
    }


}
