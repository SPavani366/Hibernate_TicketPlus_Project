package com.jspiders.config;

import org.hibernate.Session;

public class DbConfigTests {
    public static void main(String[] args) {
        testDbConnection();
    }
    public static void testDbConnection(){
        System.out.println("Testing DB Connection");
        try{
            Session session = DBConfig.getSession();
            session.close();
            System.out.println("Session closed");
            DBConfig.shutdown();
            System.out.println("Test DB Passed");
        }
        catch(Exception e){
            System.out.println("Test DB Failed");
            e.printStackTrace();
        }
    }
}
