package model;

import java.sql.Timestamp;

/**
 * Plain data-transfer object representing a single line item of a booking's detail view.
 */
@SuppressWarnings("PMD.DataClass")
public class BookingDetailItem {
    /** Ticket identifier for this line item. */
    private int ticketId;
    /** Identifier of the related event. */
    private int eventId;
    /** Title of the related event. */
    private String eventTitle;
    /** Date and time of the related event. */
    private Timestamp eventDate;
    /** Number of tickets in this line item. */
    private int quantity;
    /** Price per ticket. */
    private double unitPrice;

    /**
     * Creates an empty booking detail item.
     */
    public BookingDetailItem() {
        // No initialization required.
    }

    /**
     * Creates a booking detail item with all fields populated.
     *
     * @param ticketId the ticket identifier
     * @param eventId the event identifier
     * @param eventTitle the event title
     * @param eventDate the event date and time
     * @param quantity the ticket quantity
     * @param unitPrice the price per ticket
     */
    public BookingDetailItem(final int ticketId, final int eventId, final String eventTitle,
                             final Timestamp eventDate, final int quantity, final double unitPrice) {
        this.ticketId = ticketId;
        this.eventId = eventId;
        this.eventTitle = eventTitle;
        this.eventDate = eventDate;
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
     * Returns the event title.
     * @return the event title
     */
    public String getEventTitle() { return eventTitle; }

    /**
     * Sets the event title.
     * @param eventTitle the event title
     */
    public void setEventTitle(final String eventTitle) { this.eventTitle = eventTitle; }

    /**
     * Returns the event date.
     * @return the event date
     */
    public Timestamp getEventDate() { return eventDate; }

    /**
     * Sets the event date.
     * @param eventDate the event date
     */
    public void setEventDate(final Timestamp eventDate) { this.eventDate = eventDate; }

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
