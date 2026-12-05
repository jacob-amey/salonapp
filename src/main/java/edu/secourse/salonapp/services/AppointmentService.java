package edu.secourse.salonapp.services;

import java.util.ArrayList;
import java.util.List;

import edu.secourse.salonapp.models.Appointment;
import edu.secourse.salonapp.models.Customer;
import edu.secourse.salonapp.models.Stylist;

public class AppointmentService {

    private final List<Appointment> appointments = new ArrayList<>();
    private final UserService users;
    private int nextId = 1;

    public AppointmentService(UserService users) {
        this.users = users;
    }

    // CREATE: Creating an appointment
    private void createAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    public boolean createAppointment(String customerId, String stylistId, String date) {
        if (!(users.getUser(customerId) instanceof Customer customer)
                || !(users.getUser(stylistId) instanceof Stylist stylist)) {
            return false;
        }
        createAppointment(new Appointment(nextId++, customer, stylist, date));
        return true;
    }

    // READ: Getting appointments for a user
    public List<Appointment> getAppointmentsForUser(String userId) {
        List<Appointment> userAppointments = new ArrayList<>();

        for (Appointment appointment : appointments) {
            if (appointment.getCustomer().getId().equals(userId)
                    || appointment.getStylist().getId().equals(userId)) {
                userAppointments.add(appointment);
            }
        }

        return userAppointments;
    }
    /** {@return a snapshot of all appointments, including cancelled ones} */
    public List<Appointment> getAppointments() {
        return List.copyOf(appointments);
    }

    public boolean checkByAppointmentId(String id) {
        return findActiveAppointment(id) != null;
    }

    // UPDATE: Updating an appointment
    public boolean modifyAppointment(String appointmentId, String date) {
        Appointment appointment = findActiveAppointment(appointmentId);
        if (appointment == null) {
            return false;
        }
        appointment.setDate(date);
        return true;
    }

    // DELETE: Cancelling an appointment
    public boolean cancelAppointment(String appointmentId) {
        Appointment appointment = findActiveAppointment(appointmentId);
        if (appointment == null) {
            return false;
        }
        appointment.cancel();
        return true;
    }

    private Appointment findActiveAppointment(String id) {
        for (Appointment appointment : appointments) {
            if (Integer.toString(appointment.getId()).equals(id) && !appointment.isCancelled()) {
                return appointment;
            }
        }
        return null;
    }
}