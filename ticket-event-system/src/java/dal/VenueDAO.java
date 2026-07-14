package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Venue;

/**
 * Data-access object for reading and maintaining venues.
 */
public class VenueDAO extends DBContext {

    /**
     * Creates the DAO using the shared default database connection.
     */
    public VenueDAO() {
        super();
    }

    /**
     * Creates the DAO using the supplied database connection.
     *
     * @param connection the database connection to use
     */
    public VenueDAO(final Connection connection) {
        super();
        this.connection = connection;
    }

    /**
     * Returns the venue with the given identifier.
     *
     * @param id the venue identifier
     * @return the venue, or {@code null} if not found
     */
    public Venue getVenueById(final int id) {
        final String sql = "SELECT * FROM Venues WHERE VenueId = ?";
        Venue v = null;
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, id);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    v = new Venue();
                    v.setVenueId(rs.getInt("VenueId"));
                    v.setVenueName(rs.getString("VenueName"));
                    v.setAddress(rs.getString("Address"));
                    v.setCapacity(rs.getInt("Capacity"));
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(VenueDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return v;
    }

    /**
     * Returns all venues stored in the database.
     *
     * @return the list of venues
     */
    @SuppressWarnings("PMD.AvoidInstantiatingObjectsInLoops")
    // A new model instance per DB row is required.
    public List<Venue> getAllVenues() {
        final List<Venue> list = new ArrayList<>();
        final String sql = "SELECT * FROM Venues";
        try (PreparedStatement st = connection.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                final Venue v = new Venue();
                v.setVenueId(rs.getInt("VenueId"));
                v.setVenueName(rs.getString("VenueName"));
                v.setAddress(rs.getString("Address"));
                v.setCapacity(rs.getInt("Capacity"));
                list.add(v);
            }
        } catch (SQLException ex) {
            Logger.getLogger(VenueDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }

    /**
     * Inserts a new venue.
     *
     * @param v the venue to insert
     */
    public void addVenue(final Venue v) {
        final String sql = "INSERT INTO Venues (VenueName, Address, Capacity) VALUES (?, ?, ?)";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, v.getVenueName());
            st.setString(2, v.getAddress());
            st.setInt(3, v.getCapacity());
            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(VenueDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Updates an existing venue.
     *
     * @param v the venue carrying the updated values
     */
    public void updateVenue(final Venue v) {
        final String sql = "UPDATE Venues SET VenueName = ?, Address = ?, Capacity = ? WHERE VenueId = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, v.getVenueName());
            st.setString(2, v.getAddress());
            st.setInt(3, v.getCapacity());
            st.setInt(4, v.getVenueId());
            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(VenueDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Deletes the venue with the given identifier.
     *
     * @param venueId the venue identifier
     */
    public void deleteVenue(final int venueId) {
        final String sql = "DELETE FROM Venues WHERE VenueId = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, venueId);
            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(VenueDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
