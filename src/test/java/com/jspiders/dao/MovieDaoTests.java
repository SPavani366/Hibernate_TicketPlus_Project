package com.jspiders.dao;

import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;

import java.util.List;

public class MovieDaoTests {
    public static void main(String[] args) {
//        addMovieTest();
//        getMovieTest();
//        updateMovieTest();
//        deleteMovieTest();
//        getMovieByStatusTest();
        getMovieByTitleTest();
    }
    public static void addMovieTest(){

        System.out.println("Testing ADD Movie");

        MovieDaoImpl movieDao = new MovieDaoImpl();

        try{
            MovieEntity movieEntity = new MovieEntity();
            movieEntity.setTitle("Movie-2");
            movieEntity.setCertification("A");
            movieEntity.setDuration(120);
            movieEntity.setLanguage("TEL");
            movieEntity.setStatus(MovieStatus.AVAILABLE);

            movieDao.addMovie(movieEntity);

            System.out.println("✅ ADD MOVIE Test PASSED");
        }
        catch(Exception e){
            System.err.println("❌ ADD MOVIE TEST FAILED");
            e.printStackTrace();
        }
    }
    public static void getMovieTest(){
        System.out.println("Testing GET Movie");
        MovieDaoImpl movieDao = new MovieDaoImpl();
        try{
            movieDao.getMovie(1l);
            System.out.println("✅ GET MOVIE Test PASSED");
        }
        catch(Exception e){
            System.err.println("❌ GET MOVIE TEST FAILED");
            e.printStackTrace();
        }
    }
    public static void updateMovieTest(){
        System.out.println("Testing UPDATE Movie");
        MovieDaoImpl movieDao = new MovieDaoImpl();
        try{
            movieDao.updateMovie(1l);
            System.out.println("✅ UPDATE MOVIE Test PASSED");
        }
        catch(Exception e){
            System.err.println("❌ UPDATE MOVIE TEST FAILED");
            e.printStackTrace();
        }
    }
    public static void deleteMovieTest(){
        System.out.println("Testing DELETE Movie");
        MovieDaoImpl movieDao = new MovieDaoImpl();
        try{
            movieDao.deleteMovie(1l);
            System.out.println("✅ DELETE MOVIE Test PASSED");
        }
        catch(Exception e){
            System.err.println("❌ DELETE MOVIE TEST FAILED");
            e.printStackTrace();
        }
    }
    public static void getMovieByStatusTest(){
        System.out.println("Testing GET Movie by Status");
        try{
            MovieDaoImpl movieDao = new MovieDaoImpl();
            List<MovieEntity> movieList = movieDao.getMovieByStatus(MovieStatus.AVAILABLE);
            for(MovieEntity movieEntity : movieList){
                System.out.println(movieEntity);
            }
            System.out.println("✅ GET MOVIE By Status Test PASSED");
        }
        catch(Exception e){
            System.err.println("❌ GET MOVIE BY STATUS TEST FAILED");
            e.printStackTrace();
        }
    }
    public static void getMovieByTitleTest(){
        System.out.println("Testing GET Movie by Title");
        try{
            MovieDaoImpl movieDao = new MovieDaoImpl();
            MovieEntity movie= movieDao.getMovieByTitle("Daddy");

            System.out.println(movie);

            System.out.println("✅ GET MOVIE By Title Test PASSED");
        }
        catch(Exception e){
            System.err.println("❌ GET MOVIE BY Title TEST FAILED");
            e.printStackTrace();
        }
    }
}
