package comp3350.kaiwe.persistence.sqlite;

import android.content.Context;
import android.database.Cursor;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.exceptions.InvalidFlashCardException;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;

/**
 * Responsible for interactions with the flashcard table in the database.
 */
public class FlashCardPersistenceSQLite extends PersistenceSQLite implements IFlashCardPersistence {
    final static String READ_QUERY = "select * from cards where deck_id=?";
    final static String ADD_QUERY = "insert into cards(prompt, answer, deck_id, isKnown) values (?, ?, ?, ?) returning id";
    final static String UPDATE_QUERY = "update cards set (prompt, answer, isKnown) = (?, ?, ?) where id =?";
    final static String DELETE_QUERY = "delete from cards where id=?";

    public FlashCardPersistenceSQLite(Context ctx) {
        super(ctx);
    }

    public FlashCardPersistenceSQLite(SupportSQLiteOpenHelper helper) {
        super(helper);
    }

    @Override
    public List<FlashCard> getCardsFromDeck(int deckID) throws InvalidFlashCardException {

        SupportSQLiteDatabase db = getReadableDatabase();

        String[] parameters = {Integer.toString(deckID)};

        Cursor cursor = db.query(READ_QUERY, parameters);
        final List<FlashCard> result = new ArrayList<>();

        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String prompt = cursor.getString(1);
            String answer = cursor.getString(2);
            boolean isKnown = Boolean.parseBoolean(cursor.getString(3));

            try {
                FlashCard curr = new FlashCard(prompt, answer, id);
                curr.setKnown(isKnown);
                result.add(curr);
            } catch (EmptyPromptException | EmptyAnswerException e) {
                throw new InvalidFlashCardException();
            }
        }

        cursor.close();
        return result;
    }

    @Override
    public void deleteFlashCard(FlashCard fc) {
        final String[] parameters = new String[1];
        parameters[0] = Integer.toString(fc.getID());

        exec(DELETE_QUERY, parameters);
    }

    @Override
    public void updateFlashCard(FlashCard fc) {
        final String[] parameters = new String[4];
        parameters[0] = fc.getPrompt();
        parameters[1] = fc.getAnswer();
        parameters[2] = "" + fc.isKnown();
        parameters[3] = Integer.toString(fc.getID());

        exec(UPDATE_QUERY, parameters);
    }

    @Override
    public int saveFlashCard(Deck currDeck, FlashCard fc) {
        final String[] parameters = new String[4];
        parameters[0] = fc.getPrompt();
        parameters[1] = fc.getAnswer();
        parameters[2] = Integer.toString(currDeck.getID());
        parameters[3] = "" + fc.isKnown();

        fc.setID(exec(ADD_QUERY, parameters));
        return fc.getID();
    }
}