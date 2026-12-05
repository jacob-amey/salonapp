package edu.secourse.salonapp.models;

import edu.secourse.salonapp.services.AppointmentService;
import edu.secourse.salonapp.services.UserService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests each user and appointment action */
class SalonAppTest {
    private final UserService users = new UserService();
    private final AppointmentService appointments = new AppointmentService(users);

    @Test
    void createsUser() {
        assertTrue(users.createUser("Jamie", "jamie@example.com", "555-0100", "customer"));
        assertEquals("Jamie", users.getUser("U1").getName());
    }

    @Test
    void updatesUser() {
        addCustomer();
        User details = new User("Jamie Rivera", "rivera@example.com", "555-0199");

        assertTrue(users.updateUser("U1", details));
        User customer = users.getUser("U1");
        assertEquals("Jamie Rivera", customer.getName());
        assertEquals("rivera@example.com", customer.getEmail());
        assertEquals("555-0199", customer.getPhoneNumber());
    }

    @Test
    void removesUser() {
        addCustomer();

        assertTrue(users.deleteUser("U1"));
        assertFalse(users.checkUserById("U1"));
    }

    @Test
    void listsUsers() {
        addCustomer();
        addStylist();

        assertEquals(2, users.getUsers().size());
        assertEquals("U1", users.getUsers().get(0).getId());
        assertEquals("U2", users.getUsers().get(1).getId());
    }

    @Test
    void createsAppointment() {
        addCustomer();
        addStylist();

        assertTrue(appointments.createAppointment("U1", "U2", "2027-01-08T14:30"));
        assertTrue(appointments.checkByAppointmentId("1"));
    }

    @Test
    void listsAppointmentsForUser() {
        addAppointment();

        assertEquals(1, appointments.getAppointmentsForUser("U1").size());
        assertEquals(1, appointments.getAppointmentsForUser("U2").size());
        assertTrue(appointments.getAppointmentsForUser("U99").isEmpty());
    }

    @Test
    void reschedulesAppointment() {
        addAppointment();

        assertTrue(appointments.modifyAppointment("1", "2027-01-09T14:30"));
        assertEquals("2027-01-09T14:30", appointments.getAppointmentsForUser("U1").get(0).getDate());
    }

    @Test
    void cancelsAppointment() {
        addAppointment();

        assertTrue(appointments.cancelAppointment("1"));
        assertTrue(appointments.getAppointmentsForUser("U1").get(0).isCancelled());
    }

    @Test
    void listsAllAppointments() {
        addAppointment();
        appointments.createAppointment("U1", "U2", "2027-01-09T14:30");

        assertEquals(2, appointments.getAppointments().size());
    }

    private void addCustomer() {
        users.createUser("Jamie", "jamie@example.com", "555-0100", "customer");
    }

    private void addStylist() {
        users.createUser("Morgan", "morgan@example.com", "555-0101", "stylist");
    }

    private void addAppointment() {
        addCustomer();
        addStylist();
        appointments.createAppointment("U1", "U2", "2027-01-08T14:30");
    }
}