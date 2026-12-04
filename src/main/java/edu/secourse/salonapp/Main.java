package edu.secourse.salonapp;

import edu.secourse.salonapp.controllers.AppointmentController;
import edu.secourse.salonapp.controllers.UserController;
import edu.secourse.salonapp.services.AppointmentService;
import edu.secourse.salonapp.services.UserService;

import java.util.NoSuchElementException;
import java.util.Scanner;

/** Starts the SalonApp console. */
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            UserService users = new UserService();
            UserController userMenu = new UserController(users, scanner);
            AppointmentController appointmentMenu =
                    new AppointmentController(new AppointmentService(users), scanner);

            while (true) {
                System.out.print("\n1. Users\n2. Appointments\n0. Exit\nChoose an option: ");
                try {
                    switch (scanner.nextLine().trim()) {
                        case "1" -> userMenu.run();
                        case "2" -> appointmentMenu.run();
                        case "0" -> { return; }
                        default -> System.out.println("Invalid option.");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        } catch (NoSuchElementException e) {
            // End the session when console input closes.
        }
    }
}