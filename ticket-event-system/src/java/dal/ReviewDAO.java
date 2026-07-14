package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Review;

/**
 * Data-access object for reading event reviews.
 */
public class ReviewDAO extends DBContext {

    /**
     * Creates the DAO using the shared default database connection.
     */
    public ReviewDAO() {
        super();
    }

    /**
     * Creates the DAO using the supplied database connection.
     *
     * @param connection the database connection to use
     */
    public ReviewDAO(final Connection connection) {
        super();
        this.connection = connection;
    }

    /**
     * Returns all reviews for the given event, newest first.
     *
     * @param eventId the event identifier
     * @return the list of reviews
     */
    @SuppressWarnings("PMD.AvoidInstantiatingObjectsInLoops")
    // A new model instance per DB row is required.
    public List<Review> getReviewsByEventId(final int eventId) {
        final List<Review> list = new ArrayList<>();
        final String sql = "SELECT * FROM Reviews WHERE EventId = ? ORDER BY ReviewDate DESC";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, eventId);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    final Review r = new Review();
                    r.setReviewId(rs.getInt("ReviewId"));
                    r.setUserId(rs.getInt("UserId"));
                    r.setEventId(rs.getInt("EventId"));
                    r.setRating(rs.getInt("Rating"));
                    r.setComment(rs.getString("Comment"));
                    r.setReviewDate(rs.getTimestamp("ReviewDate"));
                    list.add(r);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(ReviewDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }
}
