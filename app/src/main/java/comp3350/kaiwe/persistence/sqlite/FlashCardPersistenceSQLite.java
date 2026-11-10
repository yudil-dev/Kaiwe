package comp3350.kaiwe.persistence.sqlite;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;


/**
 * Responsible for interactions with the flashcard table in the database.
 */
public class FlashCardPersistenceSQLite extends PersistenceSQLite<FlashCard> {

    public FlashCardPersistenceSQLite(String dbPath) {
        super(dbPath);
    }

    /**
     * Create a flash card from the information retrieved in the database.
     * @param result the table pulled from the database with one flashcard's information
     * @return a flashcard.
     * @throws SQLException If something goes wrong with the database.
     * @throws EmptyPromptException If the card inside the database has an empty prompt.
     * @throws EmptyAnswerException If the card inside the database has an empty answer.
     */
    protected FlashCard constructFromResult(final ResultSet result) throws SQLException, EmptyPromptException, EmptyAnswerException {
        final String prompt = result.getString("prompt");
        final String answer = result.getString("answer");

        return new FlashCard(prompt, answer);
    }

    /**
     * Retrieves all cards that belong to one deck in the database.
     *
     * @param deckName name of the deck to retrieve cards from
     * @return list of all cards inside the specified deck
     * @throws SQLException if something goes wrong with retrieving data from the SQLite Database
     * Note: A00-G00 Sample Project on UMLearn wraps this thrown exception inside another custom exception.
     *       If running into issues with catching and handling this exception, take a closer look at what they did.
     * @throws EmptyPromptException if a returned card has an empty prompt.
     * @throws EmptyAnswerException if a returned card has an empty answer.
     */
    public List<FlashCard> getCardsFromDeck(String deckName) throws SQLException, EmptyPromptException, EmptyAnswerException {
        final List<FlashCard> cards = new ArrayList<>();

        final Connection connection = connection(); {
            final PreparedStatement statement = connection.prepareStatement("select * from cards where deck=?");
            statement.setString(1, deckName);

            final ResultSet result = statement.executeQuery();

            while (result.next()) {
                final FlashCard curr = constructFromResult(result);
                cards.add(curr);
            }
            result.close();
            statement.close();

            return cards;
        }
    }
}