package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Event;

/**
 * Data-access object for reading and maintaining events.
 */
public class EventDAO extends DBContext {

    /** Column name for the event identifier. */
    private static final String COL_EVENT_ID = "EventId";
    /** Column name for the event title. */
    private static final String COL_TITLE = "Title";
    /** Column name for the event description. */
    private static final String COL_DESCRIPTION = "Description";
    /** Column name for the event date. */
    private static final String COL_EVENT_DATE = "EventDate";
    /** Column name for the venue identifier. */
    private static final String COL_VENUE_ID = "VenueId";
    /** Column name for the category identifier. */
    private static final String COL_CATEGORY_ID = "CategoryId";
    /** Column name for the ticket price. */
    private static final String COL_PRICE = "Price";

    /**
     * Creates the DAO using the shared default database connection.
     */
    public EventDAO() {
        super();
    }

    /**
     * Creates the DAO using the supplied database connection.
     *
     * @param connection the database connection to use
     */
    public EventDAO(final Connection connection) {
        super();
        this.connection = connection;
    }

    /**
     * Returns all events stored in the database.
     *
     * @return the list of events
     */
    @SuppressWarnings("PMD.AvoidInstantiatingObjectsInLoops")
    // A new model instance per DB row is required.
    public List<Event> getAllEvents() {
        final List<Event> list = new ArrayList<>();
        final String sql = "SELECT * FROM Events";
        try (PreparedStatement st = connection.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                final Event e = new Event();
                e.setEventId(rs.getInt(COL_EVENT_ID));
                e.setTitle(rs.getString(COL_TITLE));
                e.setDescription(rs.getString(COL_DESCRIPTION));
                e.setEventDate(rs.getTimestamp(COL_EVENT_DATE));
                e.setVenueId(rs.getInt(COL_VENUE_ID));
                e.setCategoryId(rs.getInt(COL_CATEGORY_ID));
                e.setPrice(rs.getDouble(COL_PRICE));
                e.setStatus(rs.getString("Status"));
                list.add(e);
            }
        } catch (SQLException ex) {
            Logger.getLogger(EventDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }

    /**
     * Returns the event with the given identifier.
     *
     * @param id the event identifier
     * @return the event, or {@code null} if not found
     */
    public Event getEventById(final int id) {
        final String sql = "SELECT * FROM Events WHERE EventId = ?";
        Event e = null;
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, id);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    e = new Event();
                    e.setEventId(rs.getInt(COL_EVENT_ID));
                    e.setTitle(rs.getString(COL_TITLE));
                    e.setDescription(rs.getString(COL_DESCRIPTION));
                    e.setEventDate(rs.getTimestamp(COL_EVENT_DATE));
                    e.setVenueId(rs.getInt(COL_VENUE_ID));
                    e.setCategoryId(rs.getInt(COL_CATEGORY_ID));
                    e.setPrice(rs.getDouble(COL_PRICE));
                    e.setStatus(rs.getString("Status"));
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(EventDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return e;
    }

    /**
     * Counts the total number of events.
     *
     * @return the number of events
     */
    public int getTotalEvents() {
        final String sql = "SELECT COUNT(*) FROM Events";
        int total = 0;
        try (PreparedStatement st = connection.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (SQLException ex) {
            Logger.getLogger(EventDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return total;
    }

    /**
     * Inserts a new event.
     *
     * @param e the event to insert
     */
    public void addEvent(final Event e) {
        final String sql = "INSERT INTO Events (Title, Description, EventDate, Price, CategoryId, VenueId) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, e.getTitle());
            st.setString(2, e.getDescription());
            st.setTimestamp(3, new java.sql.Timestamp(e.getEventDate().getTime()));
            st.setDouble(4, e.getPrice());
            st.setInt(5, e.getCategoryId());
            st.setInt(6, e.getVenueId());
            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(EventDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Updates an existing event.
     *
     * @param e the event carrying the updated values
     */
    public void updateEvent(final Event e) {
        final String sql = "UPDATE Events SET Title = ?, Description = ?, EventDate = ?, Price = ?, CategoryId = ?, VenueId = ? WHERE EventId = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, e.getTitle());
            st.setString(2, e.getDescription());
            st.setTimestamp(3, new java.sql.Timestamp(e.getEventDate().getTime()));
            st.setDouble(4, e.getPrice());
            st.setInt(5, e.getCategoryId());
            st.setInt(6, e.getVenueId());
            st.setInt(7, e.getEventId());
            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(EventDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Deletes the event with the given identifier.
     *
     * @param id the event identifier
     */
    public void deleteEvent(final int id) {
        final String sql = "DELETE FROM Events WHERE EventId = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, id);
            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(EventDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Searches events whose title contains the given keyword.
     *
     * @param keyword the search keyword
     * @return the list of matching events
     */
    @SuppressWarnings("PMD.AvoidInstantiatingObjectsInLoops")
    // A new model instance per DB row is required.
    public List<Event> searchEvents(final String keyword) {
        final List<Event> list = new ArrayList<>();
        final String sql = "SELECT * FROM Events WHERE Title LIKE ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, "%" + keyword + "%");
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    final Event e = new Event();
                    e.setEventId(rs.getInt(COL_EVENT_ID));
                    e.setTitle(rs.getString(COL_TITLE));
                    e.setDescription(rs.getString(COL_DESCRIPTION));
                    e.setEventDate(rs.getTimestamp(COL_EVENT_DATE));
                    e.setPrice(rs.getDouble(COL_PRICE));
                    e.setCategoryId(rs.getInt(COL_CATEGORY_ID));
                    e.setVenueId(rs.getInt(COL_VENUE_ID));
                    list.add(e);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(EventDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }

    /**
     * Returns all events belonging to the given category.
     *
     * @param catId the category identifier
     * @return the list of events in the category
     */
    @SuppressWarnings("PMD.AvoidInstantiatingObjectsInLoops")
    // A new model instance per DB row is required.
    public List<Event> getEventsByCategory(final int catId) {
        final List<Event> list = new ArrayList<>();
        final String sql = "SELECT * FROM Events WHERE CategoryId = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, catId);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    final Event e = new Event();
                    e.setEventId(rs.getInt(COL_EVENT_ID));
                    e.setTitle(rs.getString(COL_TITLE));
                    e.setDescription(rs.getString(COL_DESCRIPTION));
                    e.setEventDate(rs.getTimestamp(COL_EVENT_DATE));
                    e.setPrice(rs.getDouble(COL_PRICE));
                    e.setCategoryId(rs.getInt(COL_CATEGORY_ID));
                    e.setVenueId(rs.getInt(COL_VENUE_ID));
                    list.add(e);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(EventDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }
}
