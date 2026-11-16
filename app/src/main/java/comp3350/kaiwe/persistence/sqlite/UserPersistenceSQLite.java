package comp3350.kaiwe.persistence.sqlite;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import comp3350.kaiwe.logic.UserManager;
import comp3350.kaiwe.logic.exceptions.NullDeckException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;


/**
 * Responsible for interactions with the users stored in the database.
 */
public class UserPersistenceSQLite extends PersistenceSQLite<User> implements IUserPersistence {

    final private String dbPath;

    public UserPersistenceSQLite(String dbPath) {
        super(dbPath);
        this.dbPath = dbPath;
    }

    /**
     * Create a user from the information retrieved in the database.
     * @param result the table pulled from the database with one user's information
     * @return a user.
     * @throws SQLException If something goes wrong with the database.
     * @throws EmptyPromptException If any cards of the user have an empty prompt.
     * @throws EmptyAnswerException If any cards of the user have an empty answer.
     * @throws NullDeckException If any of the user's decks aren't initialized properly.
     */
    protected User constructFromResult(final ResultSet result) throws SQLException, EmptyPromptException, EmptyAnswerException, NullDeckException {
        final String username = result.getString("username");
        final String password = result.getString("password");

        User curr = new User(username, password);
        UserManager manager = new UserManager(curr);

        DeckPersistenceSQLite getDecks = new DeckPersistenceSQLite(dbPath);

        for(Deck nextDeck: getDecks.getDecksForUser(username)){
            manager.addDeck(nextDeck);
        }

        return curr;
    }

    /**
     * Retrieves one user from the database.
     *
     * @param username name of the user to retrieve.
     * @return Specified user stored in the database.
     * @throws SQLException if something goes wrong with retrieving data from the SQLite Database
     * Note: A00-G00 Sample Project on UMLearn wraps this thrown exception inside another custom exception.
     *      If running into issues with catching and handling this exception, take a closer look at what they did.
     * @throws EmptyPromptException If the user has any cards with an empty prompt.
     * @throws EmptyAnswerException If the user has any cards with an empty answer.
     * @throws NullDeckException If the user has an improperly initialized deck.
     */
    public User getOneUser(String username) throws SQLException, EmptyPromptException, EmptyAnswerException, NullDeckException {

        final Connection connection = connection(); {
            final PreparedStatement statement = connection.prepareStatement("select * from user where username=?");
            statement.setString(1, username);

            final ResultSet result = statement.executeQuery();

            final User found = constructFromResult(result);
            result.close();
            statement.close();

            return found;
        }
    }

    /**
     * Adds one User into the database.
     * @param user the user to add into the table.
     * @throws SQLException if the running statement doesn't function properly.
     */
    public void addUser(User user) throws SQLException {
        final ArrayList<String> parameters = new ArrayList<>();
        parameters.add(user.getUsername());
        parameters.add(user.getPassword());

        final String query = "insert into users(username, password) values (?, ?)";
        modifyTable(query, parameters);
    }
}