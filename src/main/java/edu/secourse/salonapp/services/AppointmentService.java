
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
    public List<Appointment> getAppointments(Customer customer) {
        List<Appointment> userAppointments = new ArrayList<>();

        for (Appointment appointment : appointments) {

            if (appointment.getCustomer() != null &&
                    userId != null &&
                    userId.equals(appointment.getCustomer().getId())) {

                userAppointments.add(appointment);
            }
        }

        return userAppointments;
    }

    // UPDATE: Updating an appointment
    public void updateAppointment(int appointmentId, Appointment updatedAppointment) {

        for (Appointment appointment : appointments) {
            if (appointment.getId() == appointmentId) {

                appointment.setDate(updatedAppontment.getDate());

                appointments.setStylist(updatedAppointment.getStylist());

                return;
            }
        }
    }

    // DELETE: Cancelling an appointment
    public void deleteAppointment(int appointmentId) {

        for (Appointment appointment : appointments) {
            if (appointment.getAppointmentId() == appointmentId) {

                appointments.cancel(appointment);

                return;
            }
        }
    }
}
