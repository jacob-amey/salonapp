package edu.secourse.salonapp.controllers;

import java.util.Scanner;

import edu.secourse.salonapp.services.UserService;

/**
 * Handles console interaction for user management.
 * Validates input format only; business rules live in UserService.
 */
public class UserController {

    private final UserService service;
    private final Scanner scanner;

    /**
     * Creates a controller that uses the given service and console input.
     *
     * @param userService the service that holds user business rules and data
     * @param scanner the scanner used to read the admin's input
     */
    public UserController(UserService userService, Scanner scanner){
        this.service = userService;
        this.scanner = scanner;
    }

    /**
     * Shows the user menu until the admin chooses to go back.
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

    /**
     * Asks for the name, email, password, and role of a new user, then asks the service to create it.
     */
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

    /**
     * Asks for an existing user's ID, then lets the admin update one or all of that user's details.
     * The menu repeats after each change and ends when the admin chooses 0.
     */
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

    /**
     * Asks for an existing user's ID and asks the service to remove that user.
     */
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

    /**
     * Prints a prompt and reads one trimmed line of input.
     *
     * @param prompt the text shown before reading
     * @return the trimmed line the admin typed
     */
    private String readLine(String prompt){
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Reads a line and re-prompts until the admin enters a non-blank value.
     *
     * @param prompt the text shown before reading
     * @return a non-blank line of input
     */
    private String readRequired(String prompt){
        String input;
        do {
            input = readLine(prompt);
            if(input.isEmpty()) System.out.println("This field is required.");
        } while (input.isEmpty());

        return input;
    }

    /**
     * Reads an email and re-prompts until the text contains an @ sign.
     *
     * @param prompt the text shown before reading
     * @return the email text, which contains an @ sign
     */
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

    /**
     * Reads a role and re-prompts until it is admin, customer, or stylist, ignoring case.
     *
     * @param prompt the text shown before reading
     * @return the role in lowercase
     */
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

    /**
     * Prints a success or failure message after an update attempt.
     *
     * @param updated true if the service applied the update
     */
    void updateMessage(boolean updated){
        if (updated) {
            System.out.println("User details updated successfully.");
        } else {
            System.out.println("Failed to update user details.");
        }
    }
}