package comp3350.kaiwe.persistence.interfaces;

import java.sql.SQLException;

import comp3350.kaiwe.logic.exceptions.NullDeckException;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

public interface IUserPersistence {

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
    public User getOneUser(String username) throws SQLException, EmptyPromptException, EmptyAnswerException, NullDeckException;

    /**
     * Adds one User into the database.
     * @param user the user to add into the table.
     * @throws SQLException if the running statement doesn't function properly.
     */
    public void addUser(User user) throws SQLException;
}
