package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.User;

/**
 * Data-access object for authenticating and maintaining users.
 */
public class UserDAO extends DBContext {

    /**
     * Creates the DAO using the shared default database connection.
     */
    public UserDAO() {
        super();
    }

    /**
     * Creates the DAO using the supplied database connection.
     *
     * @param connection the database connection to use
     */
    public UserDAO(final Connection connection) {
        super();
        this.connection = connection;
    }

    /**
     * Authenticates a user by username and password.
     *
     * @param user the username
     * @param pass the password
     * @return the matching user, or {@code null} if the credentials are invalid
     */
    public User login(final String user, final String pass) {
        final String sql = "SELECT * FROM Users WHERE Username = ? AND Password = ?";
        User u = null;
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, user);
            st.setString(2, pass);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    u = new User();
                    u.setUserId(rs.getInt("UserId"));
                    u.setUsername(rs.getString("Username"));
                    u.setFullName(rs.getString("FullName"));
                    u.setEmail(rs.getString("Email"));
                    u.setRoleId(rs.getInt("RoleId"));
                    u.setActive(rs.getBoolean("IsActive"));
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(UserDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return u;
    }

    /**
     * Updates the display name and email of a user.
     *
     * @param u the user carrying the updated values
     */
    public void updateUser(final User u) {
        final String sql = "UPDATE Users SET FullName = ?, Email = ? WHERE UserId = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, u.getFullName());
            st.setString(2, u.getEmail());
            st.setInt(3, u.getUserId());
            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(UserDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Returns the user with the given identifier.
     *
     * @param id the user identifier
     * @return the user, or {@code null} if not found
     */
    public User getUserById(final int id) {
        final String sql = "SELECT * FROM Users WHERE UserId = ?";
        User u = null;
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, id);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    u = new User();
                    u.setUserId(rs.getInt("UserId"));
                    u.setUsername(rs.getString("Username"));
                    u.setFullName(rs.getString("FullName"));
                    u.setEmail(rs.getString("Email"));
                    u.setRoleId(rs.getInt("RoleId"));
                    u.setActive(rs.getBoolean("IsActive"));
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(UserDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return u;
    }

    /**
     * Registers a new customer account.
     *
     * @param username the username
     * @param password the password
     * @param fullName the display name
     * @param email the email address
     * @return {@code true} if the account was created
     */
    @SuppressWarnings("PMD.UseObjectForClearerAPI")
    public boolean register(final String username, final String password, final String fullName, final String email) {
        final String sql = "INSERT INTO Users (Username, Password, FullName, Email, RoleId, IsActive) VALUES (?, ?, ?, ?, 2, 1)";
        boolean success = false;
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, username);
            st.setString(2, password);
            st.setString(3, fullName);
            st.setString(4, email);
            success = st.executeUpdate() > 0;
        } catch (SQLException ex) {
            Logger.getLogger(UserDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return success;
    }

    /**
     * Checks whether a username already exists.
     *
     * @param username the username to look up
     * @return {@code true} if a user with that username exists
     */
    public boolean checkExists(final String username) {
        final String sql = "SELECT * FROM Users WHERE Username = ?";
        boolean exists = false;
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, username);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    exists = true;
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(UserDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return exists;
    }

    /**
     * Counts the total number of users.
     *
     * @return the number of users
     */
    public int getTotalUsers() {
        final String sql = "SELECT COUNT(*) FROM Users";
        int total = 0;
        try (PreparedStatement st = connection.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (SQLException ex) {
            Logger.getLogger(UserDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return total;
    }

    /**
     * Returns all users, newest first.
     *
     * @return the list of users
     */
    @SuppressWarnings("PMD.AvoidInstantiatingObjectsInLoops")
    // A new model instance per DB row is required.
    public List<User> getAllUsers() {
        final List<User> users = new ArrayList<>();
        final String sql = "SELECT UserId, Username, FullName, Email, RoleId, IsActive FROM Users ORDER BY UserId DESC";
        try (PreparedStatement st = connection.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                final User u = new User();
                u.setUserId(rs.getInt("UserId"));
                u.setUsername(rs.getString("Username"));
                u.setFullName(rs.getString("FullName"));
                u.setEmail(rs.getString("Email"));
                u.setRoleId(rs.getInt("RoleId"));
                u.setActive(rs.getBoolean("IsActive"));
                users.add(u);
            }
        } catch (SQLException ex) {
            Logger.getLogger(UserDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return users;
    }

    /**
     * Inserts a new user with the given role.
     *
     * @param u the user to insert
     */
    public void addUser(final User u) {
        final String sql = "INSERT INTO Users (Username, Password, FullName, Email, RoleId, IsActive) VALUES (?, ?, ?, ?, ?, 1)";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, u.getUsername());
            st.setString(2, u.getPassword());
            st.setString(3, u.getFullName());
            st.setString(4, u.getEmail());
            st.setInt(5, u.getRoleId());
            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(UserDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Updates a user's name, email and role from the admin panel.
     *
     * @param u the user carrying the updated values
     */
    public void updateUserByAdmin(final User u) {
        final String sql = "UPDATE Users SET FullName = ?, Email = ?, RoleId = ? WHERE UserId = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, u.getFullName());
            st.setString(2, u.getEmail());
            st.setInt(3, u.getRoleId());
            st.setInt(4, u.getUserId());
            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(UserDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Enables or disables a user account.
     *
     * @param userId the user identifier
     * @param active {@code true} to activate, {@code false} to deactivate
     */
    public void setUserActive(final int userId, final boolean active) {
        final String sql = "UPDATE Users SET IsActive = ? WHERE UserId = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setBoolean(1, active);
            st.setInt(2, userId);
            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(UserDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
