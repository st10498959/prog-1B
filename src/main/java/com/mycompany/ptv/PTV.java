/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ptv;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class PTV {
    // Displaying the welcome message
    public static void main(String[] args) {
        System.out.println("=============================");
        System.out.println("    LATEST SERIES 2026");
        System.out.println("=============================");
        
        // the user must press 1 to launch menu or exit with any key
        Scanner Ptv = new Scanner(System.in);
        System.out.println("\nPress 1 to launch menu or press any key to exit");
        
        String choice = Ptv.nextLine();
        
        if ("1".equals(choice)) {
            // initialise the login and start the process
            Login auth = new Login();
            if (auth.login()){
                // if the login is sucessful then display the series menu
                SeriesMenu menu = new SeriesMenu();
                menu.displayMenu();
            } else {
                System.out.println("Login failed. Exit application");
            }
            auth.closeScanner();
        } else {
            System.out.println("Thank you for using this application. Now byebye!!!");
        }
        Ptv.close();
    }
}

    

