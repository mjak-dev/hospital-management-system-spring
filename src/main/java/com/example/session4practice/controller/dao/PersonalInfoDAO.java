package com.example.session4practice.controller.dao;

import com.example.session4practice.controller.utilitties.HibernateUtil;
import com.example.session4practice.model.entities.PersonalInfoEntity;
import org.hibernate.Session;
import org.springframework.stereotype.Component;

@Component
public class PersonalInfoDAO {

    public boolean addPersonalInfo(PersonalInfoEntity personalInfo) {
        try {
            Session session = HibernateUtil.getSession();
            session.merge(personalInfo);
        } catch(Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean updatePersonalInfo(PersonalInfoEntity personalInfo) {
        try {
            Session session  = HibernateUtil.getSession();
            PersonalInfoEntity personalInfoEntity = session.merge(personalInfo);
            return personalInfoEntity != null;
        } catch(Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean removePersonaInfo(PersonalInfoEntity personalInfo) {
        try{
            Session session = HibernateUtil.getSession();
            session.remove(personalInfo);

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public PersonalInfoEntity getPersonalInfo(long id) {
        PersonalInfoEntity personalInfo = null;
        try {
            Session session = HibernateUtil.getSession();
            personalInfo = session.get(PersonalInfoEntity.class,id);
        }catch (Exception e) {
            e.printStackTrace();
        }
        return personalInfo;
    }


}
