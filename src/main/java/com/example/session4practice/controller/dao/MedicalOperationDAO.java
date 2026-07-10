package com.example.session4practice.controller.dao;

import com.example.session4practice.controller.utilitties.HibernateUtil;
import com.example.session4practice.model.entities.MedicalOperationEntity;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MedicalOperationDAO {

    public boolean addMedicalOperation(MedicalOperationEntity medicalOperation) {
        try {
            Session session = HibernateUtil.getSession();
            session.persist(medicalOperation);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }


    public boolean updateMedicalOperation(MedicalOperationEntity medicalOperation) {
        try {
            Session session = HibernateUtil.getSession();
            session.merge(medicalOperation);
        } catch (Exception e) {
            e.printStackTrace();
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean delete(MedicalOperationEntity medicalOperation) {
        try {
            Session session = HibernateUtil.getSession();
            session.remove(medicalOperation);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean delete(long id) {
        try {
            Session session = HibernateUtil.getSession();
            Query deleteQuery = session.createQuery("delete from MedicalOperationEntity where id=:id",MedicalOperationEntity.class);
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
            session.find(MedicalOperationEntity.class, id);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public long getMedicalOperationsCount() {
        try {
            Session session = HibernateUtil.getSession();

            Query countQuery = session.createQuery("select count(id) from MedicalOperationEntity ");
            return ((Long) countQuery.uniqueResult());


        } catch(Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public List<MedicalOperationEntity> getDoctorPagination(int start, int perPage) {
        try {
            Session session = HibernateUtil.getSession();

             return session.createQuery("from MedicalOperationEntity ",MedicalOperationEntity.class)
                     .setFirstResult(start)
                     .setMaxResults(perPage)
                     .getResultList();

        } catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public long getMedicalOperationId(MedicalOperationEntity medicalOperation) {
        try {
            Session session = HibernateUtil.getSession();
            Query query = session.createQuery("select id from MedicalOperationEntity where name=:name and description=:description " +
                    "and description=:description and date=:date and cost=:cost");
            return ((Long) query.uniqueResult());

        } catch(Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

}
