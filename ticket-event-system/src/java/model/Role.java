package model;

/**
 * Plain data-transfer object representing a user role.
 */
@SuppressWarnings("PMD.DataClass")
public class Role {
    /** Unique role identifier. */
    private int roleId;
    /** Display name of the role. */
    private String roleName;

    /**
     * Creates an empty role.
     */
    public Role() {
        // No initialization required.
    }

    /**
     * Creates a role with all fields populated.
     *
     * @param roleId the role identifier
     * @param roleName the role name
     */
    public Role(final int roleId, final String roleName) {
        this.roleId = roleId;
        this.roleName = roleName;
    }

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
     * Returns the role name.
     * @return the role name
     */
    public String getRoleName() { return roleName; }

    /**
     * Sets the role name.
     * @param roleName the role name
     */
    public void setRoleName(final String roleName) { this.roleName = roleName; }
}
