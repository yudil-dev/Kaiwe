package comp3350.kaiwe.persistence.interfaces;

import java.sql.SQLException;
import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

public interface IFlashCardPersistence {
    /**
     * Retrieves all cards that belong to one deck
     *
     * @param deckName name of the deck to retrieve cards from
     * @return list of all cards inside the specified deck
     * @throws SQLException if something goes wrong with retrieving data from the SQLite Database
     * Note: A00-G00 Sample Project on UMLearn wraps this thrown exception inside another custom exception.
     *       If running into issues with catching and handling this exception, take a closer look at what they did.
     * @throws EmptyPromptException if a returned card has an empty prompt.
     * @throws EmptyAnswerException if a returned card has an empty answer.
     */
    public List<FlashCard> getCardsFromDeck(String deckName) throws SQLException, EmptyPromptException, EmptyAnswerException;

    /**
     * Deletes one flash card from the database.
     *
     * @param fc the flash card to delete from the table.
     * @throws SQLException if running an SQL statement doesn't function properly.
     */
    public void deleteFlashCard(FlashCard fc) throws SQLException;

    /**
     * Modifies one flash card inside the database.
     *
     * @param fc the flash card to modify inside the table
     * @throws SQLException if running an SQL statement doesn't function properly.
     */
    public void updateFlashCard(FlashCard fc) throws SQLException;

    /** Adds one flash card into the database.
     *
     * @param currDeck The deck that the flash card belongs to.
     * @param fc the flash card to add into the table
     * @throws SQLException if running an SQL statement doesn't function properly.
     */
    public void addFlashCard(Deck currDeck, FlashCard fc) throws SQLException;
}