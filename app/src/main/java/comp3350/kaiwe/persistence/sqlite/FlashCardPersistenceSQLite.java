package comp3350.kaiwe.persistence.sqlite;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.objects.Deck;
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
        final int id = result.getInt("id");

        return new FlashCard(prompt, answer, id);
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

    /** A generic method for running an SQL statement with parameterization
     * @param query the query to run on the Flashcard table.
     * @param parameters the parameterized values for the query
     * @throws SQLException if running the statement doesn't function properly.
     */
    private void modifyTable(String query, List<String> parameters) throws SQLException {
        final Connection connection = connection(); {
            final PreparedStatement statement = connection.prepareStatement(query);
            for(int i = 0; i < parameters.size(); i++) {
                statement.setString(i+1, parameters.get(i));
            }

            statement.executeQuery();
            statement.close();
        }

    }

    /** Deletes one flash card from the database.
     *
     * @param fc the flash card to delete from the table.
     * @throws SQLException if running the statement doesn't function properly.
     */
    public void deleteFlashCard(FlashCard fc) throws SQLException {
        final ArrayList<String> parameters = new ArrayList<>();

        parameters.add(Integer.toString(fc.getID()));

        final String query = "delete from cards where id=?";
        modifyTable(query, parameters);
    }

    /** Modifies one flash card inside the database.
     *
     * @param fc the flash card to modify inside the table
     * @throws SQLException if running the statement doesn't function properly.
     */
    public void editFlashCard(FlashCard fc) throws SQLException {
        final ArrayList<String> parameters = new ArrayList<>();

        parameters.add(fc.getPrompt());
        parameters.add(fc.getAnswer());
        parameters.add(Integer.toString(fc.getID()));

        final String query = "update cards set (prompt, answer) = (?, ?) where id =?";
        modifyTable(query, parameters);
    }

    /** Adds one flash card into the database.
     *
     * @param currDeck The deck that the flash card belongs to.
     * @param fc the flash card to add into the table
     * @throws SQLException if running the statement doesn't function properly.
     */
    public void addFlashCard(Deck currDeck, FlashCard fc) throws SQLException {
        final ArrayList<String> parameters = new ArrayList<>();
        parameters.add(fc.getPrompt());
        parameters.add(fc.getAnswer());
        parameters.add(currDeck.getName());

        final String query = "insert into cards(prompt, answer, deck) values (?, ?, ?)";
        modifyTable(query, parameters);
    }
}