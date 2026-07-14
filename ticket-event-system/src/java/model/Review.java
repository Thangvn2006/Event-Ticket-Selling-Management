package model;

import java.sql.Timestamp;

/**
 * Plain data-transfer object representing a user review for an event.
 */
@SuppressWarnings("PMD.DataClass")
public class Review {
    /** Unique review identifier. */
    private int reviewId;
    /** Identifier of the reviewing user. */
    private int userId;
    /** Identifier of the reviewed event. */
    private int eventId;
    /** Numeric rating value. */
    private int rating;
    /** Free-text review comment. */
    private String comment;
    /** Date and time the review was created. */
    private Timestamp reviewDate;

    /**
     * Creates an empty review.
     */
    public Review() {
        // No initialization required.
    }

    /**
     * Creates a review with all fields populated.
     *
     * @param reviewId the review identifier
     * @param userId the user identifier
     * @param eventId the event identifier
     * @param rating the rating value
     * @param comment the review comment
     * @param reviewDate the review date and time
     */
    public Review(final int reviewId, final int userId, final int eventId, final int rating,
                  final String comment, final Timestamp reviewDate) {
        this.reviewId = reviewId;
        this.userId = userId;
        this.eventId = eventId;
        this.rating = rating;
        this.comment = comment;
        this.reviewDate = reviewDate;
    }

    /**
     * Returns the review identifier.
     * @return the review identifier
     */
    public int getReviewId() { return reviewId; }

    /**
     * Sets the review identifier.
     * @param reviewId the review identifier
     */
    public void setReviewId(final int reviewId) { this.reviewId = reviewId; }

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
     * Returns the rating value.
     * @return the rating value
     */
    public int getRating() { return rating; }

    /**
     * Sets the rating value.
     * @param rating the rating value
     */
    public void setRating(final int rating) { this.rating = rating; }

    /**
     * Returns the review comment.
     * @return the review comment
     */
    public String getComment() { return comment; }

    /**
     * Sets the review comment.
     * @param comment the review comment
     */
    public void setComment(final String comment) { this.comment = comment; }

    /**
     * Returns the review date.
     * @return the review date
     */
    public Timestamp getReviewDate() { return reviewDate; }

    /**
     * Sets the review date.
     * @param reviewDate the review date
     */
    public void setReviewDate(final Timestamp reviewDate) { this.reviewDate = reviewDate; }
}
