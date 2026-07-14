package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Category;

/**
 * Data-access object for reading event categories.
 */
public class CategoryDAO extends DBContext {

    /**
     * Creates the DAO using the shared default database connection.
     */
    public CategoryDAO() {
        super();
    }

    /**
     * Creates the DAO using the supplied database connection.
     *
     * @param connection the database connection to use
     */
    public CategoryDAO(final Connection connection) {
        super();
        this.connection = connection;
    }

    /**
     * Returns all categories stored in the database.
     *
     * @return the list of categories
     */
    @SuppressWarnings("PMD.AvoidInstantiatingObjectsInLoops")
    // A new model instance per DB row is required.
    public List<Category> getAllCategories() {
        final List<Category> list = new ArrayList<>();
        final String sql = "SELECT * FROM Categories";
        try (PreparedStatement st = connection.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                final Category c = new Category();
                c.setCategoryId(rs.getInt("CategoryId"));
                c.setCategoryName(rs.getString("CategoryName"));
                list.add(c);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CategoryDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }
}
