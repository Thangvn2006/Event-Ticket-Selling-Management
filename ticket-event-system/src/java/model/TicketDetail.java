package model;

/**
 * Plain data-transfer object representing a ticket detail line within a booking.
 */
@SuppressWarnings("PMD.DataClass")
public class TicketDetail {
    /** Unique ticket identifier. */
    private int ticketId;
    /** Identifier of the owning booking. */
    private int bookingId;
    /** Identifier of the related event. */
    private int eventId;
    /** Number of tickets. */
    private int quantity;
    /** Price per ticket. */
    private double unitPrice;

    /**
     * Creates an empty ticket detail.
     */
    public TicketDetail() {
        // No initialization required.
    }

    /**
     * Creates a ticket detail with all fields populated.
     *
     * @param ticketId the ticket identifier
     * @param bookingId the booking identifier
     * @param eventId the event identifier
     * @param quantity the ticket quantity
     * @param unitPrice the price per ticket
     */
    public TicketDetail(final int ticketId, final int bookingId, final int eventId,
                        final int quantity, final double unitPrice) {
        this.ticketId = ticketId;
        this.bookingId = bookingId;
        this.eventId = eventId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    /**
     * Returns the ticket identifier.
     * @return the ticket identifier
     */
    public int getTicketId() { return ticketId; }

    /**
     * Sets the ticket identifier.
     * @param ticketId the ticket identifier
     */
    public void setTicketId(final int ticketId) { this.ticketId = ticketId; }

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
     * Returns the event identifier.
     * @return the event identifier
     */
    public int getEventId() { return eventId; }

    /**
     * Sets the event identifier.
     * @param eventId the event identifier
     */
    public void setEventId(final int eventId) { this.eventId = eventId; }

    /**
     * Returns the ticket quantity.
     * @return the ticket quantity
     */
    public int getQuantity() { return quantity; }

    /**
     * Sets the ticket quantity.
     * @param quantity the ticket quantity
     */
    public void setQuantity(final int quantity) { this.quantity = quantity; }

    /**
     * Returns the unit price.
     * @return the unit price
     */
    public double getUnitPrice() { return unitPrice; }

    /**
     * Sets the unit price.
     * @param unitPrice the unit price
     */
    public void setUnitPrice(final double unitPrice) { this.unitPrice = unitPrice; }
}
