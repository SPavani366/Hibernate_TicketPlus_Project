package com.jspiders.dao;

import com.jspiders.config.DBConfig;
import org.hibernate.Session;

public class paymentDaoImpl implements PaymentDao{
    @Override
    public void addPayment() {
        System.out.println("Adding Payment");
        Session session = DBConfig.getSession();
        //Logics
        session.close();
        System.out.println("Session closed");
    }

    @Override
    public void getPayment(Long paymentId) {
        System.out.println("Finding Payment");
        Session session = DBConfig.getSession();
        //Logics
        session.close();
        System.out.println("Session closed");
    }

    @Override
    public void updatePayment(Long paymentId) {
        System.out.println("Updating Payment");
        Session session = DBConfig.getSession();
        //Logics
        session.close();
        System.out.println("Session closed");
    }

    @Override
    public void deletePayment(Long paymentId) {
        System.out.println("Deleting Payment");
        Session session = DBConfig.getSession();
        //Logics
        session.close();
        System.out.println("Session closed");
    }
}
