package com.jspiders.service;

import com.jspiders.users.AdminServiceImpl;

public class AdminServiceTests {
    public static void main(String[] args) {
//        createMovieTest();
        createShowTest();
    }
    public static void createMovieTest(){
        System.out.println("Test ADMIN-Create movie");
        try{
            AdminServiceImpl adminService = new AdminServiceImpl();
            adminService.createMovie();
            System.out.println("Test ADMIN-Create movie-successful");
        }
        catch(Exception e){
            System.err.println("Test ADMIN-Create movie-failed");
            e.printStackTrace();
        }
    }
    public static void createShowTest(){
        System.out.println("Test ADMIN-Create show");
        try{
            AdminServiceImpl adminService = new AdminServiceImpl();
            adminService.createShow();
            System.out.println("Test ADMIN-Create show-successful");
        }
        catch(Exception e){
            System.err.println("Test ADMIN-Create show-failed");
            e.printStackTrace();
        }
    }
}
