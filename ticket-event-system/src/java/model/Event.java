package model;

import java.util.Date;

/**
 * Plain data-transfer object representing an event.
 */
@SuppressWarnings("PMD.DataClass")
public class Event {
    /** Unique event identifier. */
    private int eventId;
    /** Title of the event. */
    private String title;
    /** Description of the event. */
    private String description;
    /** Scheduled date of the event. */
    private Date eventDate;
    /** Identifier of the venue hosting the event. */
    private int venueId;
    /** Identifier of the event category. */
    private int categoryId;
    /** Ticket price for the event. */
    private double price;
    /** Current status of the event. */
    private String status;

    /**
     * Creates an empty event.
     */
    public Event() {
        // No initialization required.
    }

    /**
     * Creates an event with all fields populated.
     *
     * @param eventId the event identifier
     * @param title the event title
     * @param description the event description
     * @param eventDate the event date
     * @param venueId the venue identifier
     * @param categoryId the category identifier
     * @param price the ticket price
     * @param status the event status
     */
    public Event(final int eventId, final String title, final String description, final Date eventDate,
                 final int venueId, final int categoryId, final double price, final String status) {
        this.eventId = eventId;
        this.title = title;
        this.description = description;
        this.eventDate = eventDate;
        this.venueId = venueId;
        this.categoryId = categoryId;
        this.price = price;
        this.status = status;
    }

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
    public String getTitle() { return title; }

    /**
     * Sets the event title.
     * @param title the event title
     */
    public void setTitle(final String title) { this.title = title; }

    /**
     * Returns the event description.
     * @return the event description
     */
    public String getDescription() { return description; }

    /**
     * Sets the event description.
     * @param description the event description
     */
    public void setDescription(final String description) { this.description = description; }

    /**
     * Returns the event date.
     * @return the event date
     */
    public Date getEventDate() { return eventDate; }

    /**
     * Sets the event date.
     * @param eventDate the event date
     */
    public void setEventDate(final Date eventDate) { this.eventDate = eventDate; }

    /**
     * Returns the venue identifier.
     * @return the venue identifier
     */
    public int getVenueId() { return venueId; }

    /**
     * Sets the venue identifier.
     * @param venueId the venue identifier
     */
    public void setVenueId(final int venueId) { this.venueId = venueId; }

    /**
     * Returns the category identifier.
     * @return the category identifier
     */
    public int getCategoryId() { return categoryId; }

    /**
     * Sets the category identifier.
     * @param categoryId the category identifier
     */
    public void setCategoryId(final int categoryId) { this.categoryId = categoryId; }

    /**
     * Returns the ticket price.
     * @return the ticket price
     */
    public double getPrice() { return price; }

    /**
     * Sets the ticket price.
     * @param price the ticket price
     */
    public void setPrice(final double price) { this.price = price; }

    /**
     * Returns the event status.
     * @return the event status
     */
    public String getStatus() { return status; }

    /**
     * Sets the event status.
     * @param status the event status
     */
    public void setStatus(final String status) { this.status = status; }
}
