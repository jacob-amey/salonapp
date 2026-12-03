package edu.secourse.salonapp.models;

/**
 * Represents a salon client who can be associated with an appointment.
 * Identity and contact details are inherited from {@link User}.
 */
public class Customer extends User {

    /**
     * Creates a customer whose ID can be assigned later with {@link User#setId(String)}.
     *
     * @param name        the customer's full name
     * @param email       the customer's email address
     * @param phoneNumber the customer's phone number
     * @throws IllegalArgumentException if any contact detail fails User validation
     */
    public Customer(String name, String email, String phoneNumber) {
        super(name, email, phoneNumber);
    }

    /**
     * Creates a customer with an assigned user ID.
     *
     * @param id          the customer's user ID
     * @param name        the customer's full name
     * @param email       the customer's email address
     * @param phoneNumber the customer's phone number
     * @throws IllegalArgumentException if the ID or any contact detail fails User validation
     */
    public Customer(String id, String name, String email, String phoneNumber) {
        super(id, name, email, phoneNumber);
    }

    /**
     * Returns this user's role.
     *
     * @return the role name {@code "Customer"}
     */
    @Override
    public String getRole() {
        return "Customer";
    }
}