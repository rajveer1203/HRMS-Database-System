package util.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * JdbcConnection
 *
 * Helper class to get JDBC connection.
 *
 * Modifications:
 *   04/20/2024 - jhui    - Created
 *   05/2025    - rskhurana - Updated credentials for HRMS schema
 */
public class JdbcConnection {
    static Connection _myConnection;

    public JdbcConnection() {
        super();
    }

    public static Connection getConnection() {
        if (_myConnection == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                String sourceURL = "jdbc:mysql://localhost/hrms";
                String user     = "root";
                String password = "password";
                _myConnection = DriverManager.getConnection(sourceURL, user, password);
                System.out.println("Connected to HRMS database.");
            } catch (ClassNotFoundException cnfe) {
                System.err.println(cnfe);
            } catch (SQLException sqle) {
                System.err.println(sqle);
            }
        }
        return _myConnection;
    }

    void resetConnection() {
        if (_myConnection != null) {
            try {
                _myConnection.close();
            } catch (SQLException se) {
                System.out.println("Error while closing connection: " + se.toString());
            }
        }
        _myConnection = null;
    }
}
