package comp3350.kaiwe.persistence.sqlite;

import android.content.Context;
import android.database.Cursor;

import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;


/**
 * Responsible for interactions with the flashcard table in the database.
 */
public class FlashCardPersistenceSQLite extends PersistenceSQLite implements IFlashCardPersistence {
    final static String READ_QUERY = "select * from cards where deck=?";
    final static String ADD_QUERY = "insert into cards(prompt, answer, deck) values (?, ?, ?)";
    final static String UPDATE_QUERY = "update cards set (prompt, answer) = (?, ?) where id =?";
    final static String DELETE_QUERY = "delete from cards where id=?";

    public FlashCardPersistenceSQLite(Context ctx) {
        super(ctx);
    }

    /**
     * Retrieves all cards that belong to one deck in the database.
     *
     * @param deckName name of the deck to retrieve cards from
     * @return list of all cards inside the specified deck
     * @throws EmptyPromptException if a returned card has an empty prompt.
     * @throws EmptyAnswerException if a returned card has an empty answer.
     */
    public List<FlashCard> getCardsFromDeck(String deckName) throws EmptyPromptException, EmptyAnswerException {

        SupportSQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(READ_QUERY, null);
        final List<FlashCard> result = new ArrayList<>();

        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String prompt = cursor.getString(1);
            String answer = cursor.getString(2);

            FlashCard curr = new FlashCard(prompt, answer, id);

            result.add(curr);
        }

        cursor.close();
        return result;
    }

    /** Deletes one flash card from the database.
     *
     * @param fc the flash card to delete from the table.
     */
    public void deleteFlashCard(FlashCard fc) {
        final String[] parameters = new String[1];
        parameters[0] = Integer.toString(fc.getID());

        exec(DELETE_QUERY, parameters);
    }

    /** Modifies one flash card inside the database.
     *
     * @param fc the flash card to modify inside the table
     */
    public void updateFlashCard(FlashCard fc) {
        final String[] parameters = new String[3];
        parameters[0] = fc.getPrompt();
        parameters[1] = fc.getAnswer();
        parameters[2] = Integer.toString(fc.getID());

        exec(UPDATE_QUERY, parameters);
    }

    /** Adds one flash card into the database.
     *
     * @param currDeck The deck that the flash card belongs to.
     * @param fc the flash card to add into the table
     */
    public void addFlashCard(Deck currDeck, FlashCard fc) {
        final String[] parameters = new String[3];
        parameters[0] = fc.getPrompt();
        parameters[1] = fc.getAnswer();
        parameters[2] = currDeck.getName();

        exec(ADD_QUERY, parameters);
    }
}