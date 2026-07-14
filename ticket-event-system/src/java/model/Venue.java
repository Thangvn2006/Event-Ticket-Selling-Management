package model;

/**
 * Plain data-transfer object representing a venue.
 */
@SuppressWarnings("PMD.DataClass")
public class Venue {
    /** Unique venue identifier. */
    private int venueId;
    /** Display name of the venue. */
    private String venueName;
    /** Physical address of the venue. */
    private String address;
    /** Seating capacity of the venue. */
    private int capacity;

    /**
     * Creates an empty venue.
     */
    public Venue() {
        // No initialization required.
    }

    /**
     * Creates a venue with all fields populated.
     *
     * @param venueId the venue identifier
     * @param venueName the venue name
     * @param address the venue address
     * @param capacity the seating capacity
     */
    public Venue(final int venueId, final String venueName, final String address, final int capacity) {
        this.venueId = venueId;
        this.venueName = venueName;
        this.address = address;
        this.capacity = capacity;
    }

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
     * Returns the venue name.
     * @return the venue name
     */
    public String getVenueName() { return venueName; }

    /**
     * Sets the venue name.
     * @param venueName the venue name
     */
    public void setVenueName(final String venueName) { this.venueName = venueName; }

    /**
     * Returns the venue address.
     * @return the venue address
     */
    public String getAddress() { return address; }

    /**
     * Sets the venue address.
     * @param address the venue address
     */
    public void setAddress(final String address) { this.address = address; }

    /**
     * Returns the seating capacity.
     * @return the seating capacity
     */
    public int getCapacity() { return capacity; }

    /**
     * Sets the seating capacity.
     * @param capacity the seating capacity
     */
    public void setCapacity(final int capacity) { this.capacity = capacity; }
}
