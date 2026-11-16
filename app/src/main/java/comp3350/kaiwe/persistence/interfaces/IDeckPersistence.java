package comp3350.kaiwe.persistence.interfaces;

import java.sql.SQLException;
import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

public interface IDeckPersistence {

   /**
     * Retrieves all decks that belong to one user in a database.
     *
     * @param username name of the user to retrieve cards from
     * @return list of all decks that belong to the specified user
     * @throws SQLException if something goes wrong with retrieving data from the SQLite Database
     * Note: A00-G00 Sample Project on UMLearn wraps this thrown exception inside another custom exception.
     *       If running into issues with catching and handling this exception, take a closer look at what they did.
     * @throws EmptyPromptException if a returned deck has any cards with an empty prompt.
     * @throws EmptyAnswerException if a returned deck has any cards with an empty answer.
     */
    List<Deck> getDecksForUser(String username) throws SQLException, EmptyPromptException, EmptyAnswerException;

    /**
     * Adds one deck into a database.
     *
     * @param currUser The user that the deck belongs to.
     * @param deck the deck to add into the table.
     * @throws SQLException if running the statement doesn't function properly.
     */
    void addDeck(User currUser, Deck deck) throws SQLException;
}