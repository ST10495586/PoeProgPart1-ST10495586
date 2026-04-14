
package com.mycompany.poepart1;

import java.util.Scanner;

public class PoePart1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Login auth = new Login();

        System.out.println("--- Registration ---");
        System.out.print("First Name: ");
        String fName = sc.nextLine();
        System.out.print("Last Name: ");
        String lName = sc.nextLine();
        System.out.print("Username: ");
        String user = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        // Check registration requirements
        String regMessage = auth.registerUser(user, pass);
        System.out.println(regMessage);

        if (regMessage.contains("successfully captured")) {
            auth.setRegistrationData(fName, lName, user, pass);
            
            System.out.println("\n--- Login ---");
            System.out.print("Enter Username: ");
            String loginUser = sc.nextLine();
            System.out.print("Enter Password: ");
            String loginPass = sc.nextLine();

            boolean success = auth.loginUser(loginUser, loginPass);
            System.out.println(auth.returnLoginStatus(success));
        }
    }
}