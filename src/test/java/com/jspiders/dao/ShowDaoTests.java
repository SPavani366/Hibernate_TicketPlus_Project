package com.jspiders.dao;

import com.jspiders.entity.AuditoriumEntity;
import com.jspiders.entity.MovieEntity;
import com.jspiders.entity.ShowEntity;
import com.jspiders.enums.ShowStatus;

import java.time.LocalDate;

public class ShowDaoTests {
    public static void main(String[] args) {
//        addShowTest();
//        getShowTest();
//        updateShowTest();
        deleteMovieTest();
    }
    public static void addShowTest(){
        System.out.println("Testing ADD Show");
        try{
            ShowDaoImpl showDaoImpl = new ShowDaoImpl();
            AuditoriumDaoImpl auditoriumDaoImpl = new AuditoriumDaoImpl();
            MovieDaoImpl movieDaoImpl = new MovieDaoImpl();

            ShowEntity showEntity = new ShowEntity();
            showEntity.setShowTime(LocalDate.now());
            showEntity.setEndTime(LocalDate.now());
            showEntity.setStatus(ShowStatus.OPEN);

            MovieEntity movieEntity = movieDaoImpl.getMovie(2l);
            showEntity.setMovie(movieEntity);

            AuditoriumEntity auditoriumEntity = auditoriumDaoImpl.getAuditorium(1l);
            showEntity.setAuditorium(auditoriumEntity);

            showDaoImpl.addShow(showEntity);
            System.out.println("✅ ADD SHOW Test PASSED");
        }
        catch(Exception e){
            System.out.println("❌ ADD SHOW Test FAILED");
            e.printStackTrace();
        }
    }
    public static void getShowTest(){
        System.out.println("Testing GET Show");
        ShowDaoImpl showDaoImpl = new ShowDaoImpl();
        try{
            ShowEntity showEntity = showDaoImpl.getShow(1l);
            System.out.println(showEntity);
            System.out.println("✅ GET SHOW Test PASSED");
        }
        catch(Exception e){
            System.err.println("❌ GET SHOW TEST FAILED");
            e.printStackTrace();
        }
    }
    public static void updateShowTest(){
        System.out.println("Testing UPDATE Show");
        ShowDaoImpl showDaoImpl = new ShowDaoImpl();
        try{
            showDaoImpl.updateShow(1l);
            System.out.println("✅ UPDATE SHOW Test PASSED");
        }
        catch(Exception e){
            System.err.println("❌ UPDATE SHOW TEST FAILED");
            e.printStackTrace();
        }
    }
    public static void deleteMovieTest(){
        System.out.println("Testing DELETE Show");
        ShowDaoImpl showDaoImpl = new ShowDaoImpl();
        try{
            showDaoImpl.deleteShow(1l);
            System.out.println("✅ DELETE SHOW Test PASSED");
        }
        catch(Exception e){
            System.err.println("❌ DELETE SHOW TEST FAILED");
            e.printStackTrace();
        }
    }
}
