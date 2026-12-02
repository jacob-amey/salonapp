
package edu.secourse.salonapp.services;

import edu.secourse.salonapp.models.Appointment;

import java.util.ArrayList;
import java.util.List;

public class AppointmentService {

    private final List<Appointment> appointments = new ArrayList<>();

    // CREATE: Creating an appointment
    public void createAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    // READ: Getting appointments for a user
    public List<Appointment> getAppointments(int userId) {
        List<Appointment> userAppointments = new ArrayList<>();

        for (Appointment appointment : appointments) {
            if (appointment.getCustomerId() == userId) {
                userAppointments.add(appointment);
            }
        }

        return userAppointments;
    }

    // UPDATE: Updating an appointment
    public void updateAppointment(int appointmentId, Appointment updatedAppointment) {

        for (Appointment appointment : appointments) {
            if (appointment.getAppointmentId() == appointmentId) {

                int index = appointments.indexOf(appointment);

                appointments.set(index, updatedAppointment);

                return;
            }
        }
    }

    // DELETE: Cancelling an appointment
    public void deleteAppointment(int appointmentId) {

        for (Appointment appointment : appointments) {
            if (appointment.getAppointmentId() == appointmentId) {

                appointments.remove(appointment);

                return;
            }
        }
    }
}
