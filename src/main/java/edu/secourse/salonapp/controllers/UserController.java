package edu.secourse.salonapp.controllers;


import java.util.Scanner;

import edu.secourse.salonapp.services.UserService;

/**
 * Handles console interaction for user management.
 * Validates input format only, business rules live in UserService.
*/
public class UserController {

    private final UserService service;
    private final Scanner scanner;

    public UserController(UserService userService, Scanner scanner){
        this.service = userService;
        this.scanner = scanner;
    }

    /** 
     * Shows the user menu until the admin chooses to go back 
    */

    public void run(){
        boolean running = true;
        while(running){
            System.out.println("\n---- User Menu ----");
            System.out.println("1. Create user");
            System.out.println("2. Update user details");
            System.out.println("3. Remove user");
            System.out.println("0. Back to main menu");
            switch(readLine("Choose an option: ")){
                case "1" -> createUser();
                case "2" -> updateUser();
                case "3" -> removeUser();
                case "0" -> running = false;
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    public void createUser() {
        String name = readRequired("Name: ");
        String email = readEmail("Email: ");
        String password = readRequired("Password: ");
        String role = readRole("Role (admin/customer/stylist): ");
        
        boolean existingUser = service.checkUser(email, role);

        if(existingUser){
            System.out.println("User with this email and role already exists.");
        } else {
            boolean userCreated = service.createUser(name, email, password, role);
            if (userCreated) {
                System.out.println("User created successfully.");
            } else {
                System.out.println("Failed to create user.");
            }
        }
    }

    public void updateUser() {
        String id = readRequired("User ID to update: ");
        boolean existingUser = service.checkUserById(id);
        if(existingUser){
            while(true){
                System.out.println("1. Update name: ");
                System.out.println("2. Update email: ");
                System.out.println("3. Update password: ");
                System.out.println("4. Update role: ");
                System.out.println("5. Update all details: ");
                System.out.println("0. Exit");
                String choice = readLine("Choose an option: ");
                switch (choice){
                    case "1" -> {
                        String name = readRequired("New name: ");
                        boolean updated = service.updateUserName(id, name);
                        updateMessage(updated);
                    }

                    case "2" -> {
                        String email = readEmail("New email: ");
                        boolean updated = service.updateUserEmail(id, email);
                        updateMessage(updated);
                    }

                    case "3" -> {
                        String password = readRequired("New password: ");
                        boolean updated = service.updateUserPassword(id, password);
                        updateMessage(updated);
                    }

                    case "4" -> {
                        String role = readRole("New role (admin/customer/stylist): ");
                        boolean updated = service.updateUserRole(id, role);
                        updateMessage(updated);
                    }

                    case "0" -> {
                        System.out.println("Update cancelled...");
                        return;
                    }

                    case "5" -> {
                        String name = readRequired("New name: ");
                        String email = readEmail("New email: ");
                        String password = readRequired("New password: ");
                        String role = readRole("New role (admin/customer/stylist): ");
                        boolean updated = service.updateUserDetails(id, name, email, password, role);
                        updateMessage(updated);
                    }

                    default -> System.out.println("Invalid option. Please try again.");

                }
            }
        }else{
            System.out.println("User with this ID does not exist.");
        }
    }

    public void removeUser() {
        String id = readRequired("User ID to remove: ");
        boolean existingUser = service.checkUserById(id);
        if(existingUser){
            boolean  removed = service.removeUser(id);
            if (removed) {
                System.out.println("User removed successfully.");
            } else {
                System.out.println("Failed to remove user.");
            }
        }else{
            System.out.println("User with this ID does not exist.");
        }
    }

    private String readLine(String prompt){
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private String readRequired(String prompt){
        String input;
        do {
            input = readLine(prompt);
            if(input.isEmpty()) System.out.println("This field is required.");
        } while (input.isEmpty());

        return input;
    }

    private String readEmail(String prompt){
        String email = readLine(prompt);
        boolean validEmail = email.contains("@");
        while (!validEmail) { 
            System.out.println("Invalid Email. Please enter it again.");
            email = readLine(prompt);
            validEmail = email.contains("@");
        }

        return email;
    }

    private String readRole(String prompt){
        String role = readLine(prompt);
        boolean validRole = role.equalsIgnoreCase("admin") || role.equalsIgnoreCase("customer") || role.equalsIgnoreCase("stylist");
        while (!validRole) { 
            System.out.println("Invalid Role. Please enter it again.");
            role = readLine(prompt);
            validRole = role.equalsIgnoreCase("admin") || role.equalsIgnoreCase("customer") || role.equalsIgnoreCase("stylist");
        }

        return role.toLowerCase();
    }

    void updateMessage(boolean updated){
        if (updated) {
            System.out.println("User details updated successfully.");
        } else {
            System.out.println("Failed to update user details.");
        }
    }
}