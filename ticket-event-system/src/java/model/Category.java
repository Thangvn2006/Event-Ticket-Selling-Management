package model;

/**
 * Plain data-transfer object representing an event category.
 */
@SuppressWarnings("PMD.DataClass")
public class Category {
    /** Unique category identifier. */
    private int categoryId;
    /** Display name of the category. */
    private String categoryName;

    /**
     * Creates an empty category.
     */
    public Category() {
        // No initialization required.
    }

    /**
     * Creates a category with all fields populated.
     *
     * @param categoryId the category identifier
     * @param categoryName the category name
     */
    public Category(final int categoryId, final String categoryName) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
    }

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
     * Returns the category name.
     * @return the category name
     */
    public String getCategoryName() { return categoryName; }

    /**
     * Sets the category name.
     * @param categoryName the category name
     */
    public void setCategoryName(final String categoryName) { this.categoryName = categoryName; }
}
