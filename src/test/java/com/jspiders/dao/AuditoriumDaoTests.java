package com.jspiders.dao;

import com.jspiders.entity.AuditoriumEntity;

public class AuditoriumDaoTests {
    public static void main(String[] args) {
//        addAuditoriumTest();
//        getAuditoriumTest();
        updateAuditoriumTest();
    }
    public static void addAuditoriumTest(){
        System.out.println("Testing ADD AUDITORIUM");
        AuditoriumDaoImpl auditoriumDao = new AuditoriumDaoImpl();
        try{
            AuditoriumEntity auditoriumEntity = new AuditoriumEntity();
            auditoriumEntity.setName("Auditorium 1");
            auditoriumEntity.setSeatCols(20);
            auditoriumEntity.setSeatRows(30);

            auditoriumDao.addAuditorium(auditoriumEntity);
            System.out.println("✅ ADD AUDITORIUM Test PASSED");
        }
        catch(Exception e){
            System.err.println("❌ ADD AUDITORIUM TEST FAILED");
            e.printStackTrace();
        }
    }
    public static void getAuditoriumTest(){
        System.out.println("Testing GET AUDITORIUM");
        AuditoriumDaoImpl auditoriumDao = new AuditoriumDaoImpl();
        try{
            auditoriumDao.getAuditorium(1l);
            System.out.println("✅ GET AUDITORIUM Test PASSED");
        }
        catch(Exception e){
            System.err.println("❌ GET AUDITORIUM TEST FAILED");
        }
    }
    public static void updateAuditoriumTest(){
        System.out.println("Testing UPDATE AUDITORIUM");
        AuditoriumDaoImpl auditoriumDao = new AuditoriumDaoImpl();
        try{
            auditoriumDao.updateAuditorium(1l);
            System.out.println("✅ UPDATE AUDITORIUM Test PASSED");
        }
        catch(Exception e){
            System.err.println("❌ UPDATE AUDITORIUM TEST FAILED");
        }
    }
    public static void deleteAuditoriumTest(){
        System.out.println("Testing ADD AUDITORIUM");
        AuditoriumDaoImpl auditoriumDao = new AuditoriumDaoImpl();
        try{
            auditoriumDao.deleteAuditorium(1l);
            System.out.println("✅ DELETE AUDITORIUM Test PASSED");
        }
        catch(Exception e){
            System.err.println("❌ DELETE AUDITORIUM TEST FAILED");
        }
    }
}
