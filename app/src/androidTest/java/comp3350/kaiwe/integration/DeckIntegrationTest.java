package comp3350.kaiwe.integration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import android.content.Context;

import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;

import comp3350.kaiwe.logic.deck.DeckWriter;
import comp3350.kaiwe.logic.deck.DeckPracticeManager;
import comp3350.kaiwe.logic.deck.FlashCardReader;
import comp3350.kaiwe.logic.deck.FlashCardWriter;
import comp3350.kaiwe.logic.user.UserManager;
import comp3350.kaiwe.logic.exceptions.EmptyDeckNameException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;
import comp3350.kaiwe.persistence.sqlite.DeckPersistenceSQLite;
import comp3350.kaiwe.persistence.sqlite.FlashCardPersistenceSQLite;
import comp3350.kaiwe.persistence.sqlite.PersistenceSQLite;
import comp3350.kaiwe.persistence.sqlite.UserPersistenceSQLite;

/**
 * Integration tests verifying interaction between
 * FlashCardReader, FlashCardWriter and UserPersistenceSQLite, FlashCardPersistenceSQLite.
 */
@RunWith(AndroidJUnit4.class)
public class DeckIntegrationTest {

    private Deck deck;
    private FlashCardReader flashCardReader;
    private FlashCardWriter flashCardWriter;
    private IFlashCardPersistence flashCardPersistence;
    private IUserPersistence userPersistence;
    private IDeckPersistence deckPersistence;
    private SupportSQLiteOpenHelper helper;

    @Before
    public void setUp() throws Exception {
        Context context = ApplicationProvider.getApplicationContext();

        helper = PersistenceSQLite.createHelper(context, true);

        userPersistence = new UserPersistenceSQLite(helper);
        deckPersistence = new DeckPersistenceSQLite(helper);
        User admin = userPersistence.getOneUser("admin");
        deck = admin.getLastSelectedDeck();
        assertNotNull("Admin should have a current deck loaded from SQLite", deck);

        flashCardPersistence = new FlashCardPersistenceSQLite(helper);
        flashCardReader = new FlashCardReader(deck);
        flashCardWriter = new FlashCardWriter(deck, flashCardPersistence);
    }

    @After
    public void tearDown() {
        helper.close();
    }

    @Test
    public void testSQLiteDeckLoadingIntegration() {
        assertNotNull(deck);
        assertEquals("Biology", flashCardReader.getDeckName());
        assertTrue("Biology deck from SQLite should contain initial cards", flashCardReader.getTotalCardCount() >= 6);
    }

    @Test
    public void testAddCard() throws EmptyPromptException, EmptyAnswerException {
        int initialCount = flashCardReader.getTotalCardCount();

        flashCardWriter.addCard("What is the capital of Canada?", "Ottawa", 9999);

        assertEquals(initialCount + 1, flashCardReader.getTotalCardCount());

        List<FlashCard> cardsFromDB = flashCardPersistence.getCardsFromDeck(deck.getID());
        boolean cardFoundInDB = cardsFromDB.stream().anyMatch(c -> "What is the capital of Canada?".equals(c.getPrompt()));
        assertTrue("Added card should be persisted in SQLite cards table", cardFoundInDB);
    }

    @Test
    public void testUpdateCard() throws EmptyPromptException, EmptyAnswerException {
        int editIndex = 0;
        FlashCard targetCard = flashCardReader.getCard(editIndex);

        flashCardWriter.updateCard(editIndex, "Updated Biology Prompt", "Updated Biology Answer");

        assertEquals("Updated Biology Prompt", flashCardReader.getCard(editIndex).getPrompt());
        assertFalse(targetCard.isKnown());

        UserManager um = new UserManager(this.userPersistence.getOneUser("admin"), userPersistence);
        DeckPracticeManager deckPracticeManager = new DeckPracticeManager(um, flashCardPersistence);
        deckPracticeManager.currCardMarkedAsKnown();

        List<FlashCard> cardsFromDB = flashCardPersistence.getCardsFromDeck(deck.getID());
        boolean isUpdatedInDB = cardsFromDB.stream().anyMatch(c ->
                c.getID() == targetCard.getID() && "Updated Biology Prompt".equals(c.getPrompt()));
        assertTrue("Updated card content should be saved in SQLite database", isUpdatedInDB);
        assertTrue(cardsFromDB.get(0).isKnown());
    }

    @Test
    @SuppressWarnings("CallToPrintStackTrace")
    public void testRemoveCard() {
        int initialCount = flashCardReader.getTotalCardCount();
        FlashCard cardToRemove = flashCardReader.getCard(0);

        flashCardWriter.removeCard(0);

        assertEquals(initialCount - 1, flashCardReader.getTotalCardCount());

        try {
            List<FlashCard> cardsFromDB = flashCardPersistence.getCardsFromDeck(deck.getID());
            // stream matches id...
            boolean cardExistsInDB = cardsFromDB.stream().anyMatch(c -> c.getID() == cardToRemove.getID());
            assertFalse("Deleted card should be removed from SQLite database", cardExistsInDB);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testDeckWriter() throws EmptyPromptException, EmptyAnswerException, EmptyDeckNameException {
        DeckWriter deckWriter = new DeckWriter(userPersistence.getOneUser("admin"), deckPersistence, userPersistence);
        deckWriter.addDeck("MyCoolDeck");

        List<Deck> decks = deckPersistence.getDecksForUser("admin");
        boolean nameMatch = false;
        Deck newDeck = null;

        for (Deck deck : decks) {
            if (deck.getName().equals("MyCoolDeck")) {
                nameMatch = true;
                newDeck = deck;
            }
        }

        assertTrue(nameMatch);
        deckWriter.renameDeck(newDeck, "NewlyNamedDeck");

        decks = deckPersistence.getDecksForUser("admin");
        nameMatch = false;

        for (Deck d : decks) {
            if (d.getID() == newDeck.getID() && d.getName().equals("NewlyNamedDeck")) {
                nameMatch = true;
            }
        }

        assertTrue(nameMatch);

        deckWriter.deleteDeck(newDeck);

        decks = deckPersistence.getDecksForUser("admin");
        boolean idMatch = false;

        for (Deck d : decks) {
            if (d.getID() == newDeck.getID()) {
                idMatch = true;
            }
        }

        assertFalse(idMatch);
    }
}
