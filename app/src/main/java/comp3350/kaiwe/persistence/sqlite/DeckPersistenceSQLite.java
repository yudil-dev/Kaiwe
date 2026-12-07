package comp3350.kaiwe.persistence.sqlite;

import android.content.Context;
import android.database.Cursor;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;

public class DeckPersistenceSQLite extends PersistenceSQLite implements IDeckPersistence {
    final static String READ_QUERY = "select * from decks where owner=?";
    final static String ADD_QUERY = "insert into decks(name, owner) values (?, ?) returning id";
    final static String UPDATE_QUERY =
            "UPDATE decks SET name=? WHERE id=?";

    final static String DELETE_QUERY =
            "DELETE FROM decks WHERE id=?";

    // Point any user whose selected deck is being deleted at their first remaining deck
    final static String RESELECT_QUERY =
            "UPDATE users SET currSelectedDeckIndex = " +
                    "(SELECT id FROM decks WHERE owner = users.username AND id <> ? ORDER BY id LIMIT 1) " +
                    "WHERE currSelectedDeckIndex = ?";

    final static String DELETE_CARDS_QUERY =
            "DELETE FROM cards WHERE deck_id=?";

    final private FlashCardPersistenceSQLite getCards;

    public DeckPersistenceSQLite(Context ctx) {
        super(ctx);
        getCards = new FlashCardPersistenceSQLite(ctx);
    }

    public DeckPersistenceSQLite(SupportSQLiteOpenHelper helper) {
        super(helper);
        getCards = new FlashCardPersistenceSQLite(helper);
    }

    @Override
    public List<Deck> getDecksForUser(String username) throws EmptyPromptException, EmptyAnswerException {
        SupportSQLiteDatabase db = getReadableDatabase();
        String[] parameters = {username};
        Cursor cursor = db.query(READ_QUERY, parameters);
        final List<Deck> result = new ArrayList<>();

        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String name = cursor.getString(1);

            Deck curr = new Deck(id, name);

            List<FlashCard> allCards = getCards.getCardsFromDeck(id);
            for(int i = 0; i < allCards.size() ; i++) {
                curr.addCard(allCards.get(i));
            }

            result.add(curr);
        }

        return result;
    }

    @Override
    public int saveDeck(User currUser, Deck deck) {
        String[] parameters = new String[2];
        parameters[0] = deck.getName();
        parameters[1] = currUser.getUsername();

        // Sets the deck of the ID after it's saved to the database
        // Ensures there are no ID "Collisions" with live DMO objects.
        deck.setID(exec(ADD_QUERY, parameters));
        return deck.getID();
    }

    @Override
    public void updateDeck(Deck deck) {
        SupportSQLiteDatabase db = getWritableDatabase();

        String[] parameters = {
                deck.getName(),
                String.valueOf(deck.getID())
        };

        db.execSQL(UPDATE_QUERY, parameters);
    }

    @Override
    public void deleteDeck(Deck deck) {
        SupportSQLiteDatabase db = getWritableDatabase();

        String[] parameters = {
                String.valueOf(deck.getID())
        };

        // Keep the saved deck selection valid and don't leave orphaned cards behind
        // (SQLite foreign keys aren't enforced here, so don't rely on ON DELETE CASCADE)
        db.execSQL(RESELECT_QUERY, new Object[]{deck.getID(), deck.getID()});
        db.execSQL(DELETE_CARDS_QUERY, parameters);
        db.execSQL(DELETE_QUERY, parameters);
    }
}
