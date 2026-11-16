package comp3350.kaiwe.persistence.sqlite;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.IDeckPersistence;


/**
 * Responsible for interactions with the decks stored in the database.
 */
public class DeckPersistenceSQLite extends PersistenceSQLite<Deck> implements IDeckPersistence {

    final private String dbPath;

    public DeckPersistenceSQLite(String dbPath) {
        super(dbPath);
        this.dbPath = dbPath;
    }

    /**
     * Create a deck from the information retrieved in the database.
     * @param result the table pulled from the database with one deck's information
     * @return a deck.
     * @throws SQLException If something goes wrong with the database.
     * @throws EmptyPromptException If any cards inside the deck inside the database have an empty prompt.
     * @throws EmptyAnswerException If any cards inside the deck inside the database have an empty answer.
     */
    protected Deck constructFromResult(final ResultSet result) throws SQLException, EmptyPromptException, EmptyAnswerException {
        final String name = result.getString("name");

        Deck curr = new Deck(name);

        FlashCardPersistenceSQLite getCards = new FlashCardPersistenceSQLite(dbPath);

        for(FlashCard nextCard: getCards.getCardsFromDeck(name)){
                curr.addCard(nextCard);
        }

        return curr;
    }

    /**
     * Retrieves all decks that belong to one user in the database.
     *
     * @param username name of the user to retrieve cards from
     * @return list of all decks that belong to the specified user
     * @throws SQLException if something goes wrong with retrieving data from the SQLite Database
     * Note: A00-G00 Sample Project on UMLearn wraps this thrown exception inside another custom exception.
     *       If running into issues with catching and handling this exception, take a closer look at what they did.
     * @throws EmptyPromptException if a returned deck has any cards with an empty prompt.
     * @throws EmptyAnswerException if a returned deck has any cards with an empty answer.
     */
    @Override
    public List<Deck> getDecksForUser(String username) throws SQLException, EmptyPromptException, EmptyAnswerException {
        final List<Deck> decks = new ArrayList<>();

        final Connection connection = connection();
        {
            final PreparedStatement statement = connection.prepareStatement("select * from decks where account=?");
            statement.setString(1, username);

            final ResultSet result = statement.executeQuery();

            while (result.next()) {
                final Deck curr = constructFromResult(result);
                decks.add(curr);
            }
            result.close();
            statement.close();

            return decks;
        }
    }

    /**
     * Adds one deck into the database.
     *
     * @param currUser The user that the deck belongs to.
     * @param d the deck to add into the table.
     * @throws SQLException if running the statement doesn't function properly.
     */
    public void addDeck(User currUser, Deck d) throws SQLException{
        final ArrayList<String> parameters = new ArrayList<>();
        parameters.add(d.getName());
        parameters.add(currUser.getUsername());

        final String query = "insert into decks(name, account) values (?, ?)";
        modifyTable(query, parameters);
    }

}