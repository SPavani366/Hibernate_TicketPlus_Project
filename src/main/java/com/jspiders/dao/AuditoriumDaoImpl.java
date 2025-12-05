package com.jspiders.dao;

import com.jspiders.config.DBConfig;
import com.jspiders.entity.AuditoriumEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class AuditoriumDaoImpl implements AuditoriumDao {

    @Override
    public void addAuditorium(AuditoriumEntity auditoriumEntity) {
        System.out.println("Adding Auditorium");

        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        session.persist(auditoriumEntity);

        transaction.commit();
        session.close();
        System.out.println("Session closed");
    }

    @Override
    public AuditoriumEntity getAuditorium(Long audiId) {
        System.out.println("Finding Auditorium");

        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        AuditoriumEntity auditoriumEntity = session.find(AuditoriumEntity.class, audiId);
//        System.out.println(auditoriumEntity);

        transaction.commit();
        session.close();
        System.out.println("Session closed");
        return auditoriumEntity;
    }

    @Override
    public void updateAuditorium(long audiId) {
        System.out.println("Updating Auditorium");
        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        AuditoriumEntity auditoriumEntity = session.find(AuditoriumEntity.class, audiId);
        auditoriumEntity.setName("AUDI-1");

        session.merge(auditoriumEntity);
        transaction.commit();
        session.close();
        System.out.println("Session closed");
    }

    @Override
    public void deleteAuditorium(Long audiId) {
        System.out.println("Deleting Auditorium");

        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        AuditoriumEntity auditoriumEntity = session.find(AuditoriumEntity.class, audiId);
        session.remove(auditoriumEntity);

        transaction.commit();
        session.close();
        System.out.println("Session closed");
    }
    public List<AuditoriumEntity> getAllAuditorium() {
        System.out.println("Finding All Auditoriums");

        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        List<AuditoriumEntity> auditoriumEntities = session.createQuery("from AuditoriumEntity").list();

        transaction.commit();
        session.close();
        System.out.println("Session closed");
        return  auditoriumEntities;
    }
}
