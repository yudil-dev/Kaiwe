package comp3350.kaiwe.persistence.sqlite;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class PersistenceSQLite {
    private final String dbPath;

    public PersistenceSQLite(final String dbPath) {
        this.dbPath = dbPath;
    }

    protected Connection connection() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:c:" + dbPath);
    }
}
