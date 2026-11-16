package comp3350.kaiwe.persistence.sqlite;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import comp3350.kaiwe.logic.exceptions.NullDeckException;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

/**
 * A default abstract class for SQLite Persistence implementation.
 * Handles the basics of construction and connecting to the database.
 * Individual implementations are responsible for how to read/write data to the database.
 */
public abstract class PersistenceSQLite<T> {
    private final String dbPath;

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

    /**
     * Create one object of Type T from the information retrieved in the database.
     * @param result the table pulled from the database with the item's information
     * @return an item.
     * @throws SQLException If something goes wrong with the database.
     * @throws EmptyPromptException If a card inside the database has an empty prompt.
     * @throws EmptyAnswerException If a card inside the database has an empty answer.
     */
    protected abstract T constructFromResult(final ResultSet result) throws SQLException, EmptyPromptException, EmptyAnswerException, NullDeckException;

    /** A generic method for running an SQL statement with parameterization
     * @param query the query to run on the Flashcard table.
     * @param parameters the parameterized values for the query
     * @throws SQLException if running the statement doesn't function properly.
     */
    protected void modifyTable(String query, List<String> parameters) throws SQLException {
        final Connection connection = connection(); {
            final PreparedStatement statement = connection.prepareStatement(query);
            for(int i = 0; i < parameters.size(); i++) {
                statement.setString(i+1, parameters.get(i));
            }

            statement.executeQuery();
            statement.close();
        }

    }
}
