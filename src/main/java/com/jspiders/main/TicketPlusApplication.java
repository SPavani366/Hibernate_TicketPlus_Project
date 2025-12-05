package com.jspiders.main;

import com.jspiders.users.AdminServiceImpl;

import java.util.Scanner;

public class TicketPlusApplication {
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println();
        System.out.println("*****************🤗 WELCOME TO TICKETPLUS 🤗**********************");

        System.out.println("Select User Type \n" + "1️⃣ Admin \n" + "2️⃣ Customer \n" + "Any key for Exit");
        Integer user = scanner.nextInt();

        switch(user){
            case 1:
                System.out.println("ADMIN");
                AdminServiceImpl  adminService = new AdminServiceImpl();

                System.out.println("1️⃣ ADD MOVIE \n" + "2️⃣ CREATE SHOW \n" + "Any key for Exit");
                Integer adminOptns = scanner.nextInt();
                switch(adminOptns){
                    case 1:
                        System.out.println("Add Movie");
                        adminService.createMovie();
                        break;
                    case 2:
                        System.out.println("Add Show");
                        adminService.createShow();
                        break;
                    default:
                        System.exit(0);
                }
                break;
            case 2:
                System.out.println("CUSTOMER");
                break;
            default:
                System.exit(0);
        }
        System.out.println("******************🤗 THANKS VISIT AGAIN 🤗*******************");
    }
}