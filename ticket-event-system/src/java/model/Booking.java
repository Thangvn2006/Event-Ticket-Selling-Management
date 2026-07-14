package model;

import java.sql.Timestamp;

/**
 * Plain data-transfer object representing a booking record.
 */
@SuppressWarnings("PMD.DataClass")
public class Booking {
    /** Unique booking identifier. */
    private int bookingId;
    /** Identifier of the user who made the booking. */
    private int userId;
    /** Date and time the booking was created. */
    private Timestamp bookingDate;
    /** Total monetary amount of the booking. */
    private double totalAmount;
    /** Current status of the booking. */
    private String status;

    /**
     * Creates an empty booking.
     */
    public Booking() {
        // No initialization required.
    }

    /**
     * Creates a booking with all fields populated.
     *
     * @param bookingId the booking identifier
     * @param userId the user identifier
     * @param bookingDate the booking date and time
     * @param totalAmount the total amount
     * @param status the booking status
     */
    public Booking(final int bookingId, final int userId, final Timestamp bookingDate,
                   final double totalAmount, final String status) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.bookingDate = bookingDate;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    /**
     * Returns the booking identifier.
     * @return the booking identifier
     */
    public int getBookingId() { return bookingId; }

    /**
     * Sets the booking identifier.
     * @param bookingId the booking identifier
     */
    public void setBookingId(final int bookingId) { this.bookingId = bookingId; }

    /**
     * Returns the user identifier.
     * @return the user identifier
     */
    public int getUserId() { return userId; }

    /**
     * Sets the user identifier.
     * @param userId the user identifier
     */
    public void setUserId(final int userId) { this.userId = userId; }

    /**
     * Returns the booking date.
     * @return the booking date
     */
    public Timestamp getBookingDate() { return bookingDate; }

    /**
     * Sets the booking date.
     * @param bookingDate the booking date
     */
    public void setBookingDate(final Timestamp bookingDate) { this.bookingDate = bookingDate; }

    /**
     * Returns the total amount.
     * @return the total amount
     */
    public double getTotalAmount() { return totalAmount; }

    /**
     * Sets the total amount.
     * @param totalAmount the total amount
     */
    public void setTotalAmount(final double totalAmount) { this.totalAmount = totalAmount; }

    /**
     * Returns the booking status.
     * @return the booking status
     */
    public String getStatus() { return status; }

    /**
     * Sets the booking status.
     * @param status the booking status
     */
    public void setStatus(final String status) { this.status = status; }
}
