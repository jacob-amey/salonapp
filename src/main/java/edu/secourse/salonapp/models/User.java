package edu.secourse.salonapp.models;

import java.util.Objects;

/**
 * Represents a base user in the salon management system.
 * Provides shared identity and contact details inherited by role-specific subclasses
 * such as {@link Stylist}.
 */
public class User {

    private String id;
    private String name;
    private String email;
    private String phoneNumber;

    /**
     * Constructs a new {@code User} without an assigned ID.
     * An ID may later be assigned via {@link #setId(String)} upon registration.
     *
     * @param name        the full name of the user (must not be null or blank)
     * @param email       the email address of the user (must be non-blank and contain {@code @})
     * @param phoneNumber the phone number of the user (must not be null or blank)
     * @throws IllegalArgumentException if any field fails validation
     */
    public User(String name, String email, String phoneNumber) {
        this.name = requireNonBlank(name, "Name");
        this.email = validateEmail(email);
        this.phoneNumber = requireNonBlank(phoneNumber, "Phone number");
    }

    /**
     * Constructs a new {@code User} with an explicit ID.
     *
     * @param id          the unique identifier for the user (must not be null or blank)
     * @param name        the full name of the user (must not be null or blank)
     * @param email       the email address of the user (must be non-blank and contain {@code @})
     * @param phoneNumber the phone number of the user (must not be null or blank)
     * @throws IllegalArgumentException if any field fails validation
     */
    public User(String id, String name, String email, String phoneNumber) {
        this(name, email, phoneNumber);
        this.id = requireNonBlank(id, "User ID");
    }
    
    /**
     * Validates that a string value is neither null nor blank and returns its trimmed form.
     *
     * @param value     the value to validate
     * @param fieldName the name of the field for error reporting
     * @return the trimmed non-blank string
     * @throws IllegalArgumentException if {@code value} is null or blank
     */
    protected static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be null or blank.");
        }
        return value.trim();
    }

    /**
     * Validates that an email address is non-blank and contains an {@code @} symbol.
     *
     * @param email the email address to validate
     * @return the trimmed email address
     * @throws IllegalArgumentException if {@code email} is invalid
     */
    protected static String validateEmail(String email) {
        String trimmed = requireNonBlank(email, "Email");
        int atIndex = trimmed.indexOf('@');
        if (atIndex <= 0 || atIndex == trimmed.length() - 1) {
            throw new IllegalArgumentException("Email must be a valid address containing '@'.");
        }
        return trimmed;
    }

    /**
     * Returns the unique identifier of this user, or {@code null} if not yet assigned.
     *
     * @return the user ID, or {@code null}
     */
    public String getId() {
        return id;
    }

    /**
     * Assigns the unique identifier for this user. Can only be called when no ID is currently set.
     *
     * @param id the unique identifier to assign (must not be null or blank)
     * @throws IllegalStateException    if an ID has already been assigned
     * @throws IllegalArgumentException if {@code id} is null or blank
     */
    public void setId(String id) {
        if (this.id != null) {
            throw new IllegalStateException("User ID has already been assigned and cannot be changed.");
        }
        this.id = requireNonBlank(id, "User ID");
    }

    /**
     * Returns the full name of this user.
     *
     * @return the user's name
     */
    public String getName() {
        return name;
    }

    /**
     * Updates the full name of this user.
     *
     * @param name the new name (must not be null or blank)
     * @throws IllegalArgumentException if {@code name} is null or blank
     */
    public void setName(String name) {
        this.name = requireNonBlank(name, "Name");
    }

    /**
     * Returns the email address of this user.
     *
     * @return the user's email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Updates the email address of this user.
     *
     * @param email the new email address (must be non-blank and contain {@code @})
     * @throws IllegalArgumentException if {@code email} is invalid
     */
    public void setEmail(String email) {
        this.email = validateEmail(email);
    }

    /**
     * Returns the phone number of this user.
     *
     * @return the user's phone number
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Updates the phone number of this user.
     *
     * @param phoneNumber the new phone number (must not be null or blank)
     * @throws IllegalArgumentException if {@code phoneNumber} is null or blank
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = requireNonBlank(phoneNumber, "Phone number");
    }

    /**
     * Returns the role name for this user.
     * Subclasses override this method to identify their specific role.
     *
     * @return the role name
     */
    public String getRole() {
        return "User";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        User other = (User) o;
        if (this.id == null || other.id == null) {
            return false;
        }
        return Objects.equals(this.id, other.id);
    }

    @Override
    public int hashCode() {
        return id != null ? Objects.hash(getClass(), id) : System.identityHashCode(this);
    }

    @Override
    public String toString() {
        return getRole() + "{"
                + "id='" + id + '\''
                + ", name='" + name + '\''
                + ", email='" + email + '\''
                + ", phoneNumber='" + phoneNumber + '\''
                + '}';
    }
}