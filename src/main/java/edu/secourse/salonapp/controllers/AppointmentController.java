package edu.secourse.salonapp.controllers;


import edu.secourse.salonapp.services.AppointmentService;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class AppointmentController {
    private final AppointmentService service;
    private final Scanner scanner;

    public AppointmentController(AppointmentService service, Scanner scanner){
        this.service = service;
        this.scanner = scanner;
    }

    public void run() {
        boolean running = true;
        while(running){
            System.out.println("\n---- Appointment Menu ----");
            System.out.println("1. Get all appointments for a user");
            System.out.println("2. Create appointment");
            System.out.println("3. Cancel appointment");
            System.out.println("4. Modify appointment");
            System.out.println("0. Back");
            switch (readLine("Choose an option: ")){
                case "1" -> listForUser();
                case "2" -> createAppointment();
                case "3" -> cancelAppointment();
                case "4" -> modifyAppointment();
                case "0" -> running = false;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    public void listForUser() {
        String userId = readRequired("User ID: ");
        service.getAppointmentsForUser(userId).forEach(System.out::println);
    }

    public void createAppointment() {
        String customerId = readRequired("Customer ID: ");
        String stylistId = readRequired("Stylist ID: ");
        LocalDateTime when = readDateTime("Date/Time (yyyy-MM-dd HH:mm): ");
        String date = when.toString();
        boolean created = service.createAppointment(customerId, stylistId,date);
        if(created){
            System.out.println("The appointment was successfully created.");
        }else{
            System.out.println("The appointment was not created.");
        }
    }

    public void cancelAppointment() {
        String appointmentId = readID("Appointment ID: ");
        boolean cancelled = service.cancelAppointment(appointmentId);
        if(cancelled){
            System.out.println("The appointment was successfully cancelled.");
        }else{
            System.out.println("The appointment was not cancelled.");
        }
    }

    public void modifyAppointment() {
        String appointmentId = readID("Appointment ID: ");
        LocalDateTime when = readDateTime("New date/time (yyyy-MM-dd HH:mm): ");
        String date = when.toString();
        boolean modify = service.modifyAppointment(appointmentId, date);
        if(modify){
            System.out.println("The appointment was successfully modified.");
        }else{
            System.out.println("The appointment was not modified.");
        }
    }

    private String readID(String prompt){
        String id = readRequired(prompt);
        boolean validID = service.checkByAppointmentId(id);
        while(!validID){
            System.out.println("Invalid ID. Please enter it again.");
            id = readRequired(prompt);
            validID = service.checkByAppointmentId(id);
        }
        return id;
    }

    private String readLine(String prompt){
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private String readRequired(String prompt){
        String value;
        do { 
            value = readLine(prompt);
            if(value.isEmpty()) System.out.println("This field is required.");
        } while (value.isEmpty());

        return value;
    }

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
