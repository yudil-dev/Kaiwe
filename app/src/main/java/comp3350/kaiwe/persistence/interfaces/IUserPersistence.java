package comp3350.kaiwe.persistence.interfaces;

import java.sql.SQLException;

import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

public interface IUserPersistence {

    /**
     * Retrieves one user from the database.
     *
     * @param username name of the user to retrieve.
     * @return Specified user stored in the database.
     * @throws EmptyPromptException If the user has any cards with an empty prompt.
     * @throws EmptyAnswerException If the user has any cards with an empty answer.
     */
    User getOneUser(String username) throws EmptyPromptException, EmptyAnswerException;

    /**
     * Adds one User into the database.
     * @param user the user to add into the table.
     * @throws SQLException if the running statement doesn't function properly.
     */
    void addUser(User user) throws SQLException;
}
