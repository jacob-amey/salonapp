package edu.secourse.salonapp.controllers;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import edu.secourse.salonapp.services.AppointmentService;

import java.util.List;
import edu.secourse.salonapp.models.Appointment;

/**
 * Handles console interaction for appointment management.
 * Validates input format only; scheduling and business rules live in AppointmentService.
 */
public class AppointmentController {
    private final AppointmentService service;
    private final Scanner scanner;

    /**
     * Creates a controller that uses the given service and console input.
     *
     * @param service the service that holds appointment business rules and data
     * @param scanner the scanner used to read the admin's input
     */
    public AppointmentController(AppointmentService service, Scanner scanner){
        this.service = service;
        this.scanner = scanner;
    }

    /**
     * Shows the appointment menu until the admin chooses to go back.
     */
    public void run() {
        boolean running = true;
        while(running){
            System.out.println("\n---- Appointment Menu ----");
            System.out.println("1. Get all appointments for a user");
            System.out.println("2. Create appointment");
            System.out.println("3. Cancel appointment");
            System.out.println("4. Modify appointment");
            System.out.println("5. List all appointments");
            System.out.println("0. Back");
            switch (readLine("Choose an option: ")){
                case "1" -> listForUser();
                case "2" -> createAppointment();
                case "3" -> cancelAppointment();
                case "4" -> modifyAppointment();
                case "5" -> listAllAppointments();
                case "0" -> running = false;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    /**
     * Asks for a user ID and prints every appointment that belongs to that user.
     */
    public void listForUser() {
        String userId = readRequired("User ID: ");
        service.getAppointmentsForUser(userId).forEach(System.out::println);
    }

    /** Shows all appointments, including cancelled ones. */
    private void listAllAppointments() {
        List<Appointment> appointments = service.getAppointments();
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        for (Appointment appointment : appointments) {
            System.out.println(appointment);
        }
    }
    /**
     * Asks for a customer, a stylist, and a date/time, then asks the service to create the appointment.
     */
    public void createAppointment() {
        String customerId = readRequired("Customer ID: ");
        String stylistId = readRequired("Stylist ID: ");
        LocalDateTime when = readDateTime("Date/Time (yyyy-MM-dd HH:mm): ");
        String date = when.toString();
        boolean created = service.createAppointment(customerId, stylistId, date);
        if(created){
            System.out.println("The appointment was successfully created.");
        }else{
            System.out.println("The appointment was not created.");
        }
    }

    /**
     * Asks for an existing appointment ID and asks the service to cancel that appointment.
     */
    public void cancelAppointment() {
        String appointmentId = readID("Appointment ID (0 to go back): ");
        if (appointmentId.equals("0")) {
            return;
        }
        boolean cancelled = service.cancelAppointment(appointmentId);
        if(cancelled){
            System.out.println("The appointment was successfully cancelled.");
        }else{
            System.out.println("The appointment was not cancelled.");
        }
    }

    /**
     * Asks for an existing appointment ID and a new date/time, then asks the service to modify the appointment.
     */
    public void modifyAppointment() {
        String appointmentId = readID("Appointment ID (0 to go back): ");
        if (appointmentId.equals("0")) {
            return;
        }
        LocalDateTime when = readDateTime("New date/time (yyyy-MM-dd HH:mm): ");
        String date = when.toString();
        boolean modify = service.modifyAppointment(appointmentId, date);
        if(modify){
            System.out.println("The appointment was successfully modified.");
        }else{
            System.out.println("The appointment was not modified.");
        }
    }

    /**
     * Reads an active appointment ID, or accepts 0 to go back.
     *
     * @param prompt the text shown before reading the ID
     * @return an active appointment ID or 0
     */
    private String readID(String prompt){
        String id = readRequired(prompt);
        boolean validID = service.checkByAppointmentId(id);
        while(!validID && !id.equals("0")){
            System.out.println("Invalid or cancelled appointment ID. Please try again.");
            id = readRequired(prompt);
            validID = service.checkByAppointmentId(id);
        }
        return id;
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
        String value;
        do {
            value = readLine(prompt);
            if(value.isEmpty()) System.out.println("This field is required.");
        } while (value.isEmpty());

        return value;
    }

    /**
     * Reads a date and time in the form yyyy-MM-dd HH:mm and re-prompts until it parses.
     *
     * @param prompt the text shown before reading
     * @return the parsed date and time
     */
    private LocalDateTime readDateTime(String prompt){
        while (true) {
            String text = readLine(prompt);

            try {
                return LocalDateTime.parse(text.replace(' ', 'T'));
            } catch (DateTimeParseException e) {
                System.out.println("Use the format yyyy-MM-dd HH:mm, e.g. 2026-12-01 14:30.");
            }
        }
    }
}