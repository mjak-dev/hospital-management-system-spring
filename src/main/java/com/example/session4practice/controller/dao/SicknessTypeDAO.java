package com.example.session4practice.controller.dao;

import com.example.session4practice.controller.utilitties.HibernateUtil;
import com.example.session4practice.model.entities.SicknessTypeEntity;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class SicknessTypeDAO {

    public boolean addSicknessType(SicknessTypeEntity sicknessType) {
        try {
            Session session = HibernateUtil.getSession();
            session.persist(sicknessType);

            return true;
        } catch(Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean removeSicknessType(SicknessTypeEntity sicknessType) {
        try{
            Session session = HibernateUtil.getSession();
            session.remove(sicknessType);

            return true;
        } catch(Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateSicknessType(SicknessTypeEntity sicknessType) {
        try {
            Session session = HibernateUtil.getSession();
            return session.merge(sicknessType) != null;
        } catch(Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public SicknessTypeEntity getSicknessType(long id) {
        SicknessTypeEntity sicknessType = null;

        try {
            Session session = HibernateUtil.getSession();
            sicknessType = session.get(SicknessTypeEntity.class,id);
        }catch(Exception e) {
            e.printStackTrace();
        }

        return sicknessType;
    }


    public boolean deleteSicknessType(int id) {
        try {
            Session session = HibernateUtil.getSession();

            String removeByIdHql = "delete SicknessTypeEntity where id=:id";
            Query query = session.createQuery(removeByIdHql, SicknessTypeEntity.class);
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

    public SicknessTypeEntity getSicknessType(SicknessTypeEntity sicknessType) {
        try {
            Session session = HibernateUtil.getSession();

            SicknessTypeEntity sicknessTypeEntity = session.createQuery("from SicknessTypeEntity d where name=:name and description=:description", SicknessTypeEntity.class)
                    .setParameter(":name", sicknessType.getName())
                    .setParameter(":description", sicknessType.getDescription())
                    .uniqueResult();

            return sicknessTypeEntity;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public long getSicknessTypeId(SicknessTypeEntity sicknessType) {
        try {
            Session session = HibernateUtil.getSession();

            long id = (Long) session.createQuery("select d.id from SicknessTypeEntity d where name=:name and description=:description")
                    .setParameter("name",sicknessType.getName())
                    .setParameter("description",sicknessType.getDescription())
                    .uniqueResult();

            return id;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public List<SicknessTypeEntity> getSicknessTypePagination(int startIndex, int perPage) {
        try {
            Session session = HibernateUtil.getSession();
            Query query = session.createQuery("from SicknessTypeEntity ",SicknessTypeEntity.class);
            query.setFirstResult(startIndex);
            query.setMaxResults(perPage);
            List<SicknessTypeEntity> sicknessTypes = query.getResultList();

            return sicknessTypes;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<SicknessTypeEntity> getAll() {
        List<SicknessTypeEntity> sicknessTypes = new ArrayList<>();
        int from = 0;
        int perPage = 10;
        while(from < getSicknessTypeCount()) {
            sicknessTypes.addAll(getSicknessTypePagination(from,perPage));

            from += perPage;
        }

        return sicknessTypes;
    }

    public long getSicknessTypeCount() {
        try {
            Session session = HibernateUtil.getSession();
            Query query = session.createQuery("select count(id) from SicknessTypeEntity ",SicknessTypeEntity.class);
            Long count = ((Long) query.uniqueResult());

            return count.longValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

}
