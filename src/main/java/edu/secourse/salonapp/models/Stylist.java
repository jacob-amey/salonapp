package edu.secourse.salonapp.models;

/**
 * Represents a salon stylist who performs services for appointments.
 * Extends {@link User} with a specialty area and availability flag.
 */
public class Stylist extends User {

    private static final String DEFAULT_SPECIALTY = "General";

    private String specialty;
    private boolean available;

    /**
     * Constructs a new {@code Stylist} without an assigned ID.
     * Specialty defaults to {@code "General"} and availability defaults to {@code true}.
     *
     * @param name        the stylist's full name
     * @param email       the stylist's email address
     * @param phoneNumber the stylist's phone number
     * @throws IllegalArgumentException if any base user field fails validation
     */
    public Stylist(String name, String email, String phoneNumber) {
        super(name, email, phoneNumber);
        this.specialty = DEFAULT_SPECIALTY;
        this.available = true;
    }

    /**
     * Constructs a new {@code Stylist} without an assigned ID, specifying specialty and availability.
     *
     * @param name        the stylist's full name
     * @param email       the stylist's email address
     * @param phoneNumber the stylist's phone number
     * @param specialty   the stylist's area of expertise (must not be null or blank)
     * @param available   whether the stylist is currently available for appointments
     * @throws IllegalArgumentException if any field fails validation
     */
    public Stylist(
            String name,
            String email,
            String phoneNumber,
            String specialty,
            boolean available) {
        super(name, email, phoneNumber);
        this.specialty = requireNonBlank(specialty, "Specialty");
        this.available = available;
    }

    /**
     * Constructs a new {@code Stylist} with an explicit ID.
     * Specialty defaults to {@code "General"} and availability defaults to {@code true}.
     *
     * @param id          the unique identifier for the stylist
     * @param name        the stylist's full name
     * @param email       the stylist's email address
     * @param phoneNumber the stylist's phone number
     * @throws IllegalArgumentException if any field fails validation
     */
    public Stylist(String id, String name, String email, String phoneNumber) {
        super(id, name, email, phoneNumber);
        this.specialty = DEFAULT_SPECIALTY;
        this.available = true;
    }

    /**
     * Constructs a new {@code Stylist} with an explicit ID, specialty, and availability status.
     *
     * @param id          the unique identifier for the stylist
     * @param name        the stylist's full name
     * @param email       the stylist's email address
     * @param phoneNumber the stylist's phone number
     * @param specialty   the stylist's area of expertise (must not be null or blank)
     * @param available   whether the stylist is currently available for appointments
     * @throws IllegalArgumentException if any field fails validation
     */
    public Stylist(
            String id,
            String name,
            String email,
            String phoneNumber,
            String specialty,
            boolean available) {
        super(id, name, email, phoneNumber);
        this.specialty = requireNonBlank(specialty, "Specialty");
        this.available = available;
    }

    /**
     * Returns the stylist's area of specialty.
     *
     * @return the specialty
     */
    public String getSpecialty() {
        return specialty;
    }

    /**
     * Updates the stylist's area of specialty.
     *
     * @param specialty the new specialty (must not be null or blank)
     * @throws IllegalArgumentException if {@code specialty} is null or blank
     */
    public void setSpecialty(String specialty) {
        this.specialty = requireNonBlank(specialty, "Specialty");
    }

    /**
     * Returns whether this stylist is available for booking appointments.
     *
     * @return {@code true} if available, {@code false} otherwise
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Updates whether this stylist is available for booking appointments.
     *
     * @param available {@code true} to mark available, {@code false} otherwise
     */
    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String getRole() {
        return "Stylist";
    }

    @Override
    public String toString() {
        return "Stylist{"
                + "id='" + getId() + '\''
                + ", name='" + getName() + '\''
                + ", email='" + getEmail() + '\''
                + ", phoneNumber='" + getPhoneNumber() + '\''
                + ", specialty='" + specialty + '\''
                + ", available=" + available
                + '}';
    }
}
