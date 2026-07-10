package com.example.session4practice.controller.dao;

import com.example.session4practice.controller.utilitties.HibernateUtil;
import com.example.session4practice.model.entities.MedicineEntity;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MedicineDAO {

    public boolean addMedicine(MedicineEntity Medicine) {
        try {
            Session session = HibernateUtil.getSession();
            session.persist(Medicine);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }


    public boolean updateMedicine(MedicineEntity Medicine) {
        try {
            Session session = HibernateUtil.getSession();
            session.merge(Medicine);
        } catch (Exception e) {
            e.printStackTrace();
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean delete(MedicineEntity Medicine) {
        try {
            Session session = HibernateUtil.getSession();
            session.remove(Medicine);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean delete(long id) {
        try {
            Session session = HibernateUtil.getSession();
            Query deleteQuery = session.createQuery("delete from MedicineEntity where id=:id",MedicineEntity.class);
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
            session.find(MedicineEntity.class, id);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public long getMedicine() {
        try {
            Session session = HibernateUtil.getSession();

            Query countQuery = session.createQuery("select count(id) from MedicineEntity ");
            return ((Long) countQuery.uniqueResult());


        } catch(Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public long getMedicineCount() {
        try {
            Session session = HibernateUtil.getSession();

            Query countQuery = session.createQuery("select count(id) from MedicineEntity ");
            return ((Long) countQuery.uniqueResult());


        } catch(Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public List<MedicineEntity> getMedicinePagination(int start, int perPage) {
        try {
            Session session = HibernateUtil.getSession();

            return session.createQuery("from MedicineEntity ",MedicineEntity.class)
                    .setFirstResult(start)
                    .setMaxResults(perPage)
                    .getResultList();

        } catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public long getMedicalOperationId(MedicineEntity medicineEntity) {
        try {
            Session session = HibernateUtil.getSession();
            Query query = session.createQuery("select id from MedicineEntity where name=:name and usage=:usage and cost=:cost",MedicineEntity.class);
            query.setParameter("name",medicineEntity.getName());
            query.setParameter("usage",medicineEntity.getUsage());
            query.setParameter("cost",medicineEntity.getCost());

            return ((Long) query.uniqueResult());

        } catch(Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

}
