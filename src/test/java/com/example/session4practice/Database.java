package com.example.session4practice;

import com.example.session4practice.controller.dao.DoctorDAO;
import com.example.session4practice.model.entities.DoctorEntity;
import com.example.session4practice.model.entities.PersonalInfoEntity;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.junit.jupiter.api.Test;

import java.util.Date;

public class Database {

    @Test
    public void save() {
        Configuration configuration = new Configuration();
        configuration.configure();

        SessionFactory sessionFactory = configuration.buildSessionFactory();

        Session session = sessionFactory.openSession();
        Transaction ta = session.beginTransaction();

        session.persist(new PersonalInfoEntity("name",20,new Date()));
        ta.commit();
    }
}
