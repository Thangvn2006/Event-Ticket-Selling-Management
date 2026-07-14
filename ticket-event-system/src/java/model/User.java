package model;

/**
 * Plain data-transfer object representing an application user.
 */
@SuppressWarnings("PMD.DataClass")
public class User {
    /** Unique user identifier. */
    private int userId;
    /** Login username. */
    private String username;
    /** Account password. */
    private String password;
    /** Full display name of the user. */
    private String fullName;
    /** Email address of the user. */
    private String email;
    /** Identifier of the user's role. */
    private int roleId;
    /** Whether the account is active. */
    private boolean active;

    /**
     * Creates an empty user.
     */
    public User() {
        // No initialization required.
    }

    /**
     * Creates a user with all fields populated.
     *
     * @param userId the user identifier
     * @param username the login username
     * @param password the account password
     * @param fullName the full display name
     * @param email the email address
     * @param roleId the role identifier
     * @param active whether the account is active
     */
    public User(final int userId, final String username, final String password, final String fullName,
                final String email, final int roleId, final boolean active) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email;
        this.roleId = roleId;
        this.active = active;
    }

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
     * Returns the username.
     * @return the username
     */
    public String getUsername() { return username; }

    /**
     * Sets the username.
     * @param username the username
     */
    public void setUsername(final String username) { this.username = username; }

    /**
     * Returns the password.
     * @return the password
     */
    public String getPassword() { return password; }

    /**
     * Sets the password.
     * @param password the password
     */
    public void setPassword(final String password) { this.password = password; }

    /**
     * Returns the full name.
     * @return the full name
     */
    public String getFullName() { return fullName; }

    /**
     * Sets the full name.
     * @param fullName the full name
     */
    public void setFullName(final String fullName) { this.fullName = fullName; }

    /**
     * Returns the email address.
     * @return the email address
     */
    public String getEmail() { return email; }

    /**
     * Sets the email address.
     * @param email the email address
     */
    public void setEmail(final String email) { this.email = email; }

    /**
     * Returns the role identifier.
     * @return the role identifier
     */
    public int getRoleId() { return roleId; }

    /**
     * Sets the role identifier.
     * @param roleId the role identifier
     */
    public void setRoleId(final int roleId) { this.roleId = roleId; }

    /**
     * Returns whether the account is active.
     * @return true if the account is active
     */
    public boolean isActive() { return active; }

    /**
     * Sets whether the account is active.
     * @param active whether the account is active
     */
    public void setActive(final boolean active) { this.active = active; }
}
