package com.jspiders.dao;

import com.jspiders.config.DBConfig;
import com.jspiders.entity.ShowEntity;
import com.jspiders.enums.ShowStatus;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ShowDaoImpl implements ShowDao {
    @Override
    public void addShow(ShowEntity showEntity) {
        System.out.println("Adding Show");

        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        session.persist(showEntity);
        session.close();
        System.out.println("Session closed");
    }

    @Override
    public ShowEntity getShow(Long showId) {
        System.out.println("Finding Show");

        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        ShowEntity showEntity = session.find(ShowEntity.class, showId);

        transaction.commit();
        session.close();
        System.out.println("Session closed");
        return showEntity;
    }

    @Override
    public void updateShow(Long showId) {
        System.out.println("Updating Show");

        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        ShowEntity showEntity = session.find(ShowEntity.class, showId);
        showEntity.setStatus(ShowStatus.COMPLETED);

        session.merge(showEntity);
        transaction.commit();
        session.close();
        System.out.println("Session closed");
    }

    @Override
    public void deleteShow(Long showId) {
        System.out.println("Deleting Show");

        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        ShowEntity showEntity = session.find(ShowEntity.class, showId);

        session.remove(showEntity);
        transaction.commit();
        session.close();
        System.out.println("Session closed");
    }
}
