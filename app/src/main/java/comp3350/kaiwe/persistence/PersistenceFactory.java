package comp3350.kaiwe.persistence;

import android.content.Context;

import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;
import comp3350.kaiwe.persistence.sqlite.DeckPersistenceSQLite;
import comp3350.kaiwe.persistence.sqlite.FlashCardPersistenceSQLite;
import comp3350.kaiwe.persistence.sqlite.UserPersistenceSQLite;
import comp3350.kaiwe.persistence.stubs.DeckPersistenceStub;
import comp3350.kaiwe.persistence.stubs.FlashCardPersistenceStub;
import comp3350.kaiwe.persistence.stubs.UserPersistenceStub;

/**
 * Single place that decides which persistence implementation the app uses.
 * Flip {@link #USE_STUBS} to switch the whole app between the in-memory stubs
 * and the real SQLite database.
 */
public class PersistenceFactory {

    /** true = in-memory stubs ("fake db"), false = SQLite ("real db"). */
    private static final boolean USE_STUBS = false;

    private final IFlashCardPersistence flashCardPersistence;
    private final IDeckPersistence deckPersistence;
    private final IUserPersistence userPersistence;

    public PersistenceFactory(Context context) {
        if (USE_STUBS) {
            flashCardPersistence = new FlashCardPersistenceStub();
            deckPersistence = new DeckPersistenceStub(flashCardPersistence);
            userPersistence = new UserPersistenceStub(deckPersistence);
        } else {
            flashCardPersistence = new FlashCardPersistenceSQLite(context);
            deckPersistence = new DeckPersistenceSQLite(context, flashCardPersistence);
            userPersistence = new UserPersistenceSQLite(context, deckPersistence);
        }
    }

    public IFlashCardPersistence getFlashCardPersistence() {
        return flashCardPersistence;
    }

    public IDeckPersistence getDeckPersistence() {
        return deckPersistence;
    }

    public IUserPersistence getUserPersistence() {
        return userPersistence;
    }
}
