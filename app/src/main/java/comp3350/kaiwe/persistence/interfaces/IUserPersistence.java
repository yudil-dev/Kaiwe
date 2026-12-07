package comp3350.kaiwe.persistence.interfaces;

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
     */
    void saveUser(User user);

    /**
     * Updates the current deck selection id
     * @param deckId the newly selected deck id
     */
    void updateSelectedDeck(int deckId, String username);

    /**
     * @param username the username for the account to read from
     * @return the id of the last selected deck
     */
    int getLastSelectedDeckId(String username);

    /**
     * @param username the username for the account to read from
     * @param newPassword the updated password
     */
    void updatePassword(String username, String newPassword);

    /**
     * updates the user's streak and last login date in persistence.
     * @param user the user whose streak is being updated
     */
    void updateUserStreak(User user);
}
