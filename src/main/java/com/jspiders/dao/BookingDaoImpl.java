package com.jspiders.dao;

import com.jspiders.config.DBConfig;
import org.hibernate.Session;

public class BookingDaoImpl implements BookingDao {
    @Override
    public void addBooking() {
        System.out.println("Adding Booking");
        Session session = DBConfig.getSession();
        //Logics
        session.close();
        System.out.println("Session closed");
    }

    @Override
    public void getBooking(Long bookingId) {
        System.out.println("Finding Booking");
        Session session = DBConfig.getSession();
        //Logics
        session.close();
        System.out.println("Session closed");
    }

    @Override
    public void updateBooking(Long bookingId) {
        System.out.println("Updating Booking");
        Session session = DBConfig.getSession();
        //Logics
        session.close();
        System.out.println("Session closed");
    }

    @Override
    public void deleteBooking(Long bookingId) {
        System.out.println("Deleting Booking");
        Session session = DBConfig.getSession();
        //Logics
        session.close();
        System.out.println("Session closed");
    }
}
