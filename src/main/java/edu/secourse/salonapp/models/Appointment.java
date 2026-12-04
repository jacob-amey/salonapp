package edu.secourse.salonapp.models;

/**
 * Represents a salon appointment linking a {@link Customer} and a {@link Stylist}
 * at a scheduled date and time.
 */
public class Appointment {

	// declares all the variables needed

	/** The unique identifier for the appointment. */
	private int id;

	/** The customer who booked the appointment. */
	private Customer customer;

	/** The stylist assigned to the appointment. */
	private Stylist stylist;

	/** The scheduled date and time of the appointment (expected in ISO-8601 format with 'T'). */
	private String date;

	/** Indicates whether the appointment has been cancelled. */
	private boolean cancelled;

	/**
	 * Constructs a new active {@code Appointment} with the specified details.
	 *
	 * @param id       the unique identifier for the appointment
	 * @param customer the {@link Customer} booking the appointment
	 * @param stylist  the {@link Stylist} assigned to the appointment
	 * @param date     the scheduled date and time string (e.g., {@code "2026-05-10T14:30"})
	 */
	public Appointment(int id, Customer customer, Stylist stylist, String date) {

		// takes info passed into constructor + stores it in appointment's variables
		this.id = id;
		this.customer = customer;
		this.stylist = stylist;
		this.date = date;

		// every appointment starts out not cancelled yet
		this.cancelled = false;
	}

	// getter methods to allow other classes to retrieve info

	/**
	 * Returns the unique identifier of this appointment.
	 *
	 * @return the appointment ID
	 */
	public int getId() {
		return id;
	}

	/**
	 * Returns the customer associated with this appointment.
	 *
	 * @return the {@link Customer}
	 */
	public Customer getCustomer() {
		return customer;
	}

	/**
	 * Returns the stylist assigned to this appointment.
	 *
	 * @return the {@link Stylist}
	 */
	public Stylist getStylist() {
		return stylist;
	}

	/**
	 * Returns the scheduled date and time of this appointment.
	 *
	 * @return the date string
	 */
	public String getDate() {
		return date;
	}

	/**
	 * Checks whether this appointment has been cancelled.
	 *
	 * @return {@code true} if the appointment is cancelled; {@code false} otherwise
	 */
	public boolean isCancelled() {
		return cancelled;
	}

	// setter methods that allow classes to change aspects of the appointment

	/**
	 * Updates the scheduled date and time of this appointment.
	 *
	 * @param date the new date and time string
	 */
	public void setDate(String date) {
		this.date = date;
	}

	/**
	 * Reassigns this appointment to a different stylist.
	 *
	 * @param stylist the new {@link Stylist}
	 */
	public void setStylist(Stylist stylist) {
		this.stylist = stylist;
	}

	/**
	 * Marks this appointment as cancelled.
	 */
	public void cancel() {
		cancelled = true;
	}

	/**
	 * Returns a formatted summary string of the appointment details, including
	 * ID, date/time (with {@code 'T'} replaced by a space), customer name, stylist name,
	 * and current status ({@code Active} or {@code Cancelled}).
	 *
	 * @return a pipe-delimited string representation of this appointment
	 */
	@Override
	public String toString() {
		return "#" + id + " | " + date.replace('T', ' ') + " | "
				+ customer.getName() + " with " + stylist.getName()
				+ (cancelled ? " | Cancelled" : " | Active");
	}
}