package com.jspiders.dao;

import com.jspiders.config.DBConfig;
import org.hibernate.Session;

public class SeatDaoImpl implements SeatDao {
    @Override
    public void addSeat() {
        System.out.println("Adding Seat");
        Session session = DBConfig.getSession();
        //Logics
        session.close();
        System.out.println("Session closed");
    }

    @Override
    public void getSeat(Long seatId) {
        System.out.println("Finding Seat");
        Session session = DBConfig.getSession();
        //Logics
        session.close();
        System.out.println("Session closed");
    }

    @Override
    public void updateSeat(Long seatId) {
        System.out.println("Updating Seat");
        Session session = DBConfig.getSession();
        //Logics
        session.close();
        System.out.println("Session closed");
    }

    @Override
    public void deleteSeat(Long seatId) {
        System.out.println("Deleting Seat");
        Session session = DBConfig.getSession();
        //Logics
        session.close();
        System.out.println("Session closed");
    }
}
