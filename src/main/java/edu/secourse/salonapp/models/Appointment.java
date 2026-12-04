package edu.secourse.salonapp.models;

/**
 * Holds all the information for a single appointment.
 */
public class Appointment {

	/** The appointment's ID. */
	private int id;

	/** The customer associated with the appointment. */
	private Customer customer;

	/** The stylist assigned to the appointment. */
	private Stylist stylist;

	/** The appointment date. */
	private String date;

	/** The cancellation status of the appointment. */
	private boolean cancelled;

	/**
	 * Creates a new appointment with the given information.
	 *
	 * @param id the appointment ID
	 * @param customer the customer making the appointment
	 * @param stylist the stylist assigned to the appointment
	 * @param date the appointment date
	 */
	public Appointment(int id, Customer customer, Stylist stylist, String date) {

		// Stores the information passed into the constructor
		this.id = id;
		this.customer = customer;
		this.stylist = stylist;
		this.date = date;

		// Every appointment starts as active
		this.cancelled = false;
	}

	/**
	 * Gets the appointment ID.
	 *
	 * @return the appointment ID
	 */
	public int getId() {
		return id;
	}

	/**
	 * Gets the customer.
	 *
	 * @return the appointment's customer
	 */
	public Customer getCustomer() {
		return customer;
	}

	/**
	 * Gets the stylist.
	 *
	 * @return the appointment's stylist
	 */
	public Stylist getStylist() {
		return stylist;
	}

	/**
	 * Gets the appointment date.
	 *
	 * @return the appointment date
	 */
	public String getDate() {
		return date;
	}

	/**
	 * Checks if the appointment is cancelled.
	 *
	 * @return true if cancelled, false otherwise
	 */
	public boolean isCancelled() {
		return cancelled;
	}

	/**
	 * Changes the appointment date.
	 *
	 * @param date the new appointment date
	 */
	public void setDate(String date) {
		this.date = date;
	}

	/**
	 * Changes the stylist assigned to the appointment.
	 *
	 * @param stylist the new stylist
	 */
	public void setStylist(Stylist stylist) {
		this.stylist = stylist;
	}

	/**
	 * Cancels the appointment by setting its cancellation status to true.
	 */
	public void cancel() {
		cancelled = true;
	}

	/**
	 * Returns a formatted string containing the appointment information.
	 *
	 * @return the appointment ID, date, customer, stylist, and status
	 */
	@Override
	public String toString() {
		return "#" + id + " | " + date.replace('T', ' ') + " | "
				+ customer.getName() + " with " + stylist.getName()
				+ (cancelled ? " | Cancelled" : " | Active");
	}
}