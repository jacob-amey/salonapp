package edu.secourse.salonapp.models;

/**
 * Represents a system administrator in the salon application, extending {@link User}
 * with administrative role privileges.
 */
public class Admin extends User {

    /**
     * Constructs a new {@code Admin} with a generated user ID and the specified contact details.
     *
     * @param name        the administrator's full name
     * @param email       the administrator's email address
     * @param phoneNumber the administrator's phone number
     * @throws IllegalArgumentException if a contact field fails {@link User} validation
     */
    public Admin(String name, String email, String phoneNumber) {
        super(name, email, phoneNumber);
    }

    /**
     * Constructs an {@code Admin} with a preassigned user ID and the specified contact details.
     *
     * @param id          the administrator's user ID
     * @param name        the administrator's full name
     * @param email       the administrator's email address
     * @param phoneNumber the administrator's phone number
     * @throws IllegalArgumentException if the ID or a contact field fails {@link User} validation
     */
    public Admin(String id, String name, String email, String phoneNumber) {
        super(id, name, email, phoneNumber);
    }

    /**
     * Returns the role identifier for this user.
     *
     * @return the string {@code "Admin"}
     */
    @Override
    public String getRole() {
        return "Admin";
    }
}