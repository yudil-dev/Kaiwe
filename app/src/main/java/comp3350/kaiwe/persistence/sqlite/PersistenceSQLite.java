package comp3350.kaiwe.persistence.sqlite;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * A default abstract class for SQLite Persistence implementation.
 * Handles the basics of construction and connecting to the database.
 * Individual implementations are responsible for how to read/write data to the database.
 */
public abstract class PersistenceSQLite {
    protected final String dbPath;

    public PersistenceSQLite(final String dbPath) {
        this.dbPath = dbPath;
    }

    /**
     * Creates a connection to the SQLite Database.
     * @return Connection to the database.
     * @throws SQLException When a critical error occurs while connecting to the database.
     */
    protected Connection connection() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:c:" + dbPath);
    }
}
