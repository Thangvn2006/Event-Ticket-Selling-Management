package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Booking;
import model.BookingDetailItem;

/**
 * Data-access object for reading and creating bookings.
 */
public class BookingDAO extends DBContext {

    /** Column name for the booking identifier. */
    private static final String COL_BOOKING_ID = "BookingId";
    /** Column name for the user identifier. */
    private static final String COL_USER_ID = "UserId";
    /** Column name for the booking date. */
    private static final String COL_BOOKING_DATE = "BookingDate";
    /** Column name for the total amount. */
    private static final String COL_TOTAL_AMOUNT = "TotalAmount";
    /** Column name for the booking status. */
    private static final String COL_STATUS = "Status";
    /** PMD suppression key for the required per-row model instantiation. */
    private static final String SUPPRESS_LOOP = "PMD.AvoidInstantiatingObjectsInLoops";

    /**
     * Creates the DAO using the shared default database connection.
     */
    public BookingDAO() {
        super();
    }

    /**
     * Creates the DAO using the supplied database connection.
     *
     * @param connection the database connection to use
     */
    public BookingDAO(final Connection connection) {
        super();
        this.connection = connection;
    }

    /**
     * Returns all bookings that belong to the given user, newest first.
     *
     * @param userId the user identifier
     * @return the list of bookings
     */
    @SuppressWarnings(SUPPRESS_LOOP)
    // A new model instance per DB row is required.
    public List<Booking> getBookingsByUserId(final int userId) {
        final List<Booking> list = new ArrayList<>();
        final String sql = "SELECT * FROM Bookings WHERE UserId = ? ORDER BY BookingDate DESC";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, userId);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    final Booking b = new Booking();
                    b.setBookingId(rs.getInt(COL_BOOKING_ID));
                    b.setUserId(rs.getInt(COL_USER_ID));
                    b.setBookingDate(rs.getTimestamp(COL_BOOKING_DATE));
                    b.setTotalAmount(rs.getDouble(COL_TOTAL_AMOUNT));
                    b.setStatus(rs.getString(COL_STATUS));
                    list.add(b);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(BookingDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }

    /**
     * Counts the total number of bookings.
     *
     * @return the number of bookings
     */
    public int getTotalBookings() {
        final String sql = "SELECT COUNT(*) FROM Bookings";
        int total = 0;
        try (PreparedStatement st = connection.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (SQLException ex) {
            Logger.getLogger(BookingDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return total;
    }

    /**
     * Returns the most recent bookings.
     *
     * @param count the maximum number of bookings to return
     * @return the list of recent bookings
     */
    @SuppressWarnings(SUPPRESS_LOOP)
    // A new model instance per DB row is required.
    public List<Booking> getRecentBookings(final int count) {
        final List<Booking> list = new ArrayList<>();
        final String sql = "SELECT TOP (?) * FROM Bookings ORDER BY BookingDate DESC";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, count);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    final Booking b = new Booking();
                    b.setBookingId(rs.getInt(COL_BOOKING_ID));
                    b.setUserId(rs.getInt(COL_USER_ID));
                    b.setBookingDate(rs.getTimestamp(COL_BOOKING_DATE));
                    b.setTotalAmount(rs.getDouble(COL_TOTAL_AMOUNT));
                    b.setStatus(rs.getString(COL_STATUS));
                    list.add(b);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(BookingDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }

    /**
     * Returns all bookings, newest first.
     *
     * @return the list of all bookings
     */
    @SuppressWarnings(SUPPRESS_LOOP)
    // A new model instance per DB row is required.
    public List<Booking> getAllBookings() {
        final List<Booking> list = new ArrayList<>();
        final String sql = "SELECT * FROM Bookings ORDER BY BookingDate DESC";
        try (PreparedStatement st = connection.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                final Booking b = new Booking();
                b.setBookingId(rs.getInt(COL_BOOKING_ID));
                b.setUserId(rs.getInt(COL_USER_ID));
                b.setBookingDate(rs.getTimestamp(COL_BOOKING_DATE));
                b.setTotalAmount(rs.getDouble(COL_TOTAL_AMOUNT));
                b.setStatus(rs.getString(COL_STATUS));
                list.add(b);
            }
        } catch (SQLException ex) {
            Logger.getLogger(BookingDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }

    /**
     * Returns a booking matching both the booking id and user id.
     *
     * @param bookingId the booking identifier
     * @param userId the user identifier
     * @return the booking, or {@code null} if not found
     */
    public Booking getBookingByIdAndUserId(final int bookingId, final int userId) {
        final String sql = "SELECT * FROM Bookings WHERE BookingId = ? AND UserId = ?";
        Booking b = null;
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, bookingId);
            st.setInt(2, userId);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    b = new Booking();
                    b.setBookingId(rs.getInt(COL_BOOKING_ID));
                    b.setUserId(rs.getInt(COL_USER_ID));
                    b.setBookingDate(rs.getTimestamp(COL_BOOKING_DATE));
                    b.setTotalAmount(rs.getDouble(COL_TOTAL_AMOUNT));
                    b.setStatus(rs.getString(COL_STATUS));
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(BookingDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return b;
    }

    /**
     * Returns the detailed ticket items of a booking owned by the given user.
     *
     * @param bookingId the booking identifier
     * @param userId the user identifier
     * @return the list of booking detail items
     */
    @SuppressWarnings(SUPPRESS_LOOP)
    // A new model instance per DB row is required.
    public List<BookingDetailItem> getBookingDetailItems(final int bookingId, final int userId) {
        final List<BookingDetailItem> items = new ArrayList<>();
        final String sql = "SELECT td.TicketId, td.EventId, td.Quantity, td.UnitPrice, e.Title, e.EventDate "
                + "FROM TicketDetails td "
                + "INNER JOIN Events e ON td.EventId = e.EventId "
                + "INNER JOIN Bookings b ON td.BookingId = b.BookingId "
                + "WHERE td.BookingId = ? AND b.UserId = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, bookingId);
            st.setInt(2, userId);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    final BookingDetailItem item = new BookingDetailItem();
                    item.setTicketId(rs.getInt("TicketId"));
                    item.setEventId(rs.getInt("EventId"));
                    item.setQuantity(rs.getInt("Quantity"));
                    item.setUnitPrice(rs.getDouble("UnitPrice"));
                    item.setEventTitle(rs.getString("Title"));
                    item.setEventDate(rs.getTimestamp("EventDate"));
                    items.add(item);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(BookingDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return items;
    }

    /**
     * Creates a booking together with a single ticket detail in one transaction.
     *
     * @param b the booking carrying the user and total amount
     * @param eventId the event identifier for the ticket detail
     * @param quantity the ticket quantity
     * @param price the unit price
     * @return {@code true} if the booking was created and committed
     */
    public boolean createBooking(final Booking b, final int eventId, final int quantity, final double price) {
        final String sqlBooking = "INSERT INTO Bookings (UserId, BookingDate, TotalAmount, Status) VALUES (?, GETDATE(), ?, 'COMPLETED')";
        final String sqlTicket = "INSERT INTO TicketDetails (BookingId, EventId, Quantity, UnitPrice) VALUES (?, ?, ?, ?)";
        boolean success = false;
        try {
            connection.setAutoCommit(false);
            try (PreparedStatement stB = connection.prepareStatement(sqlBooking, PreparedStatement.RETURN_GENERATED_KEYS)) {
                stB.setInt(1, b.getUserId());
                stB.setDouble(2, b.getTotalAmount());
                stB.executeUpdate();
                try (ResultSet rs = stB.getGeneratedKeys()) {
                    if (rs.next()) {
                        final int bookingId = rs.getInt(1);
                        try (PreparedStatement stT = connection.prepareStatement(sqlTicket)) {
                            stT.setInt(1, bookingId);
                            stT.setInt(2, eventId);
                            stT.setInt(3, quantity);
                            stT.setDouble(4, price);
                            stT.executeUpdate();
                        }
                        connection.commit();
                        success = true;
                    } else {
                        connection.rollback();
                    }
                }
            }
        } catch (SQLException ex) {
            try {
                connection.rollback();
            } catch (SQLException e) {
                Logger.getLogger(BookingDAO.class.getName()).log(Level.SEVERE, null, e);
            }
            Logger.getLogger(BookingDAO.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException ex) {
                Logger.getLogger(BookingDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return success;
    }
}
