package com.example.session4practice.controller.dao;

import com.example.session4practice.controller.utilitties.HibernateUtil;
import com.example.session4practice.model.entities.MedicineEntity;
import com.example.session4practice.model.entities.PatientEntity;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PatientDAO {

    public boolean addPatientOrUpdate(PatientEntity patient) {
        try {
            Session session = HibernateUtil.getSession();
            session.merge(patient);
        } catch(Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean removePatient(PatientEntity patient) {
        try {
            Session session = HibernateUtil.getSession();
            session.remove(patient);
        } catch(Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }


    public PatientEntity getPatient(long id) {
        PatientEntity patient = null;

        try {
            Session session = HibernateUtil.getSession();
            patient = session.get(PatientEntity.class,id);
        }catch(Exception e) {
            e.printStackTrace();
        }

        return patient;
    }


    public boolean delete(long id) {
        try {
            Session session = HibernateUtil.getSession();
            Query deleteQuery = session.createQuery("delete from PatientEntity where id=:id", PatientEntity.class);
            int resultStatus = deleteQuery.executeUpdate();

            return true;
        }catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean get(long id) {
        try {
            Session session = HibernateUtil.getSession();
            session.find(PatientEntity.class, id);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public long getPatient() {
        try {
            Session session = HibernateUtil.getSession();

            Query countQuery = session.createQuery("select count(id) from PatientEntity ",PatientEntity.class);
            return ((Long) countQuery.uniqueResult());


        } catch(Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public long getPatientCount() {
        try {
            Session session = HibernateUtil.getSession();

            Query countQuery = session.createQuery("select count(id) from PatientEntity ");
            return ((Long) countQuery.uniqueResult());


        } catch(Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public List<PatientEntity> getPatientPagination(int start, int perPage) {
        try {
            Session session = HibernateUtil.getSession();

            return session.createQuery("from PatientEntity ",PatientEntity.class)
                    .setFirstResult(start)
                    .setMaxResults(perPage)
                    .getResultList();

        } catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public long getPatientId(PatientEntity patient) {
        try {
            Session session = HibernateUtil.getSession();
            Query query = session.createQuery("select id from PatientEntity where personalInfo=:personalInfo" +
                    " and dateOfHospitalization=:dateOfHospitalization and medicalOperations=:medicalOperations and costUntilNow=:costUntilNow");
            query.setParameter("personalInfo",patient.getPersonalInfo());
            query.setParameter("dateOfHospitalization",patient.getDateOfHospitalization());
            query.setParameter("medicalOperations",patient.getMedicalOperations());
            query.setParameter("costUntilNow",patient.getCostUntilNow());

            return ((Long) query.uniqueResult());

        } catch(Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

}
