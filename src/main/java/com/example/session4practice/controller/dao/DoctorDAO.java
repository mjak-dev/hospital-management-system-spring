package com.example.session4practice.controller.dao;

import com.example.session4practice.controller.utilitties.HibernateUtil;
import com.example.session4practice.model.entities.DoctorEntity;
import com.example.session4practice.model.entities.PersonalInfoEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DoctorDAO {

    public boolean addDoctor(DoctorEntity doctor) {
        try {
            Session session = HibernateUtil.getSession();
            Transaction transaction = session.beginTransaction();
            session.persist(doctor);
            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean updateDoctor(DoctorEntity doctor) {
        try {
            Session session = HibernateUtil.getSession();
            session.merge(doctor);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean deleteDoctor(DoctorEntity doctor) {
        try {
            Session session = HibernateUtil.getSession();
            session.remove(doctor);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean deleteDoctor(int id) {
        try {
            Session session = HibernateUtil.getSession();

            String removeByIdHql = "delete DoctorEntity where id=:id";
            Query query = session.createQuery(removeByIdHql, DoctorEntity.class);
            query.setParameter("id", id);
            int result = query.executeUpdate();

            if (result > 0)
                return true;
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public DoctorEntity getDoctor(long id) {
        Session session = HibernateUtil.getSession();
        DoctorEntity doctor = session.find(DoctorEntity.class, id);

        return doctor;
    }


    public DoctorEntity getDoctor(PersonalInfoEntity doctor) {
        try {
            Session session = HibernateUtil.getSession();

            DoctorEntity doctorEntity = session.createQuery("from DoctorEntity d join d.personalInfo where d.personalInfo=:personalInfo", DoctorEntity.class)
                    .setParameter(":personalInfo", doctor)
                    .uniqueResult();

            return doctorEntity;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public long getDoctorId(DoctorEntity doctor) {
        try {
            Session session = HibernateUtil.getSession();

            long id = (Long) session.createQuery("select d.id from DoctorEntity d join d.personalInfo where d.personalInfo=:personalInfo")
                    .setParameter(":personalInfo", doctor.getPersonalInfo())
                    .uniqueResult();

            return id;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public List<DoctorEntity> getDoctorPagination(int startIndex, int perPage) {
        try {
            Session session = HibernateUtil.getSession();
            Query query = session.createQuery("from DoctorEntity ");
            query.setFirstResult(startIndex);
            query.setMaxResults(perPage);
            List<DoctorEntity> doctors = query.getResultList();

            return doctors;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<DoctorEntity> getAll() {
        List<DoctorEntity> doctors = new ArrayList<>();
        int from = 0;
        int perPage = 10;
        while(from < getDoctorCount()) {
            doctors.addAll(getDoctorPagination(from,perPage));

            from += perPage;
        }

        return doctors;
    }

    public long getDoctorCount() {
        try {
            Session session = HibernateUtil.getSession();
            Query query = session.createQuery("select count(id) from DoctorEntity ");
            Long count = ((Long) query.uniqueResult());

            return count.longValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

}
