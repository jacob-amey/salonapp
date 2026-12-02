package edu.secourse.salonapp.models;
public class Admin extends User {

    /**
     * @param name        the administrator's full name
     * @param email       the administrator's email address
     * @param phoneNumber the administrator's phone number
     * @throws IllegalArgumentException if a contact field fails User validation
     */
    public Admin(String name, String email, String phoneNumber) {
        super(name, email, phoneNumber);
    }

    /**
     * Creates an administrator with a preassigned user ID.
     *
     * @param id          the administrator's user ID
     * @param name        the administrator's full name
     * @param email       the administrator's email address
     * @param phoneNumber the administrator's phone number
     * @throws IllegalArgumentException if the ID or a contact field fails User validation
     */
    public Admin(String id, String name, String email, String phoneNumber) {
        super(id, name, email, phoneNumber);
    }

    @Override
    public String getRole() {
        return "Admin";
    }
}