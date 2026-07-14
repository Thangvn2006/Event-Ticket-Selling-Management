package dal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Base data-access class that opens and holds a shared JDBC connection to the
 * ticket system database. DAO classes extend this class to reuse the connection.
 */
public class DBContext {
    /** Shared database connection used by all DAO subclasses. */
    protected Connection connection;

    /**
     * Opens the database connection using the configured driver and credentials.
     */
    public DBContext() {
        try {
            final String user = "sa";
            final String pass = "123";
            final String url = "jdbc:sqlserver://localhost:1433;databaseName=TicketSystemDB;encrypt=false";
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            connection = DriverManager.getConnection(url, user, pass);
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(DBContext.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
