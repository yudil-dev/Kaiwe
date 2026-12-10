package comp3350.kaiwe.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import comp3350.kaiwe.logic.deck.DeckPracticeManager;
import comp3350.kaiwe.logic.exceptions.DeckNotInUserException;
import comp3350.kaiwe.logic.exceptions.EmptyDeckException;
import comp3350.kaiwe.logic.user.UserManager;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;
import comp3350.kaiwe.utility.observer.Observer;

class DeckPracticeManagerTest {

    private DeckPracticeManager deckPracticeManager;
    private User user;
    private Deck mainDeck;

    @BeforeEach
    void setUp() {

        this.user = new User("1", "1");
        this.mainDeck = new Deck(1, "1");
        this.user.addDeck(this.mainDeck);
        this.user.setLastSelectedDeck(this.mainDeck);
        UserManager um = new UserManager(this.user, mock(IUserPersistence.class));
        this.deckPracticeManager = new DeckPracticeManager(um, mock(IFlashCardPersistence.class));
    }

    @Test
    @DisplayName("testFlashCardState ensures that the given curr flash card values are correct")
    void testFlashCardState() throws EmptyPromptException, EmptyAnswerException {
        String answer = "My answer";
        String prompt = "My prompt";
        FlashCard fc = new FlashCard(prompt, answer, 1);
        mainDeck.addCard(fc);

        assertEquals(prompt, this.deckPracticeManager.getCurrPrompt());
        assertEquals(answer, this.deckPracticeManager.getCurrAnswer());
    }

    @Test
    @DisplayName("testGetAlLDeckNames ensures that the names given for decks match the decks the user owns")
    void testGetAlLDeckNames() {
        String newName = "Unfinished Tales";
        Deck newDeck = new Deck(30, newName);
        this.user.addDeck(newDeck);

        List<String> names = this.deckPracticeManager.getAllDeckNames();

        assertEquals("1", names.get(0));
        assertEquals(newName, names.get(1));
    }

    @Test
    @DisplayName("testResetDeck ensures that the reset deck method marks all the flashcard as unknown")
    void testResetDeck() throws EmptyPromptException, EmptyAnswerException {

        assertThrows(EmptyDeckException.class, () -> {this.deckPracticeManager.resetDeck();});

        String answer = "My answer";
        String prompt = "My prompt";
        FlashCard fc = new FlashCard(prompt, answer, 1);
        mainDeck.addCard(fc);
        fc.setKnown(true);

        assertTrue(fc.isKnown());

        this.deckPracticeManager.resetDeck();

        assertFalse(fc.isKnown());
    }

    @Test
    @DisplayName("testSelectNewDeck ensures that a newly selected deck is properly updated")
    void testSelectNewDeck() throws DeckNotInUserException {

        Deck newDeck = new Deck(30, "Unfinished Tales");
        this.user.addDeck(newDeck);

        this.deckPracticeManager.selectNewDeck(1);

        assertEquals(newDeck, this.deckPracticeManager.getCurrFlashCardReader().getDeck());
    }

    @Test
    @DisplayName("testMarkedAsKnown ensures that the currently selected card state gets updated when it is known")
    void testMarkedAsKnown() throws EmptyPromptException, EmptyAnswerException {

        String answer = "My answer";
        String prompt = "My prompt";
        FlashCard fc = new FlashCard(prompt, answer, 1);
        mainDeck.addCard(fc);

        assertFalse(fc.isKnown());

        this.deckPracticeManager.currCardMarkedAsKnown();
        assertTrue(fc.isKnown());
    }

    @Test
    @DisplayName("testObservers ensure that added and removed observes get called appropriately")
    void testObservers() {
        Observer o = mock(Observer.class);

        this.deckPracticeManager.registerObserver(o);
        this.deckPracticeManager.notifyObservers();

        verify(o).update();

        this.deckPracticeManager.unregisterObserver(o);
        verify(o, times(1)).update();
    }

    @Test
    @DisplayName("testRenameReflected ensures renaming the practiced deck updates the practice view's deck name")
    void testRenameReflected() {
        assertEquals("1", this.deckPracticeManager.getCurrFlashCardReader().getDeckName());

        this.mainDeck.setName("Renamed");

        assertEquals("Renamed", this.deckPracticeManager.getCurrFlashCardReader().getDeckName());
    }

    @Test
    @DisplayName("testRenameNotifiesObservers ensures observers are told when the practiced deck is renamed")
    void testRenameNotifiesObservers() {
        Observer o = mock(Observer.class);
        this.deckPracticeManager.registerObserver(o);

        this.mainDeck.setName("Renamed");

        verify(o).update();
    }

    @Test
    @DisplayName("testSyncSelectedDeckSwitches ensures the practice deck follows a changed selected deck")
    void testSyncSelectedDeckSwitches() {
        Deck newDeck = new Deck(30, "Unfinished Tales");
        this.user.addDeck(newDeck);
        this.user.setLastSelectedDeck(newDeck);

        this.deckPracticeManager.syncSelectedDeck();

        assertEquals(newDeck, this.deckPracticeManager.getCurrFlashCardReader().getDeck());
        assertEquals("Unfinished Tales", this.deckPracticeManager.getCurrFlashCardReader().getDeckName());
    }

    @Test
    @DisplayName("testSyncSelectedDeckNoChange ensures syncing does nothing when the selected deck is unchanged")
    void testSyncSelectedDeckNoChange() {
        this.deckPracticeManager.syncSelectedDeck();

        assertEquals(this.mainDeck, this.deckPracticeManager.getCurrFlashCardReader().getDeck());
        assertEquals("1", this.deckPracticeManager.getCurrFlashCardReader().getDeckName());
    }

    @Test
    @DisplayName("testSyncSelectedDeckStopsObservingOldDeck ensures the old deck no longer affects the practice view")
    void testSyncSelectedDeckStopsObservingOldDeck() {
        Deck newDeck = new Deck(30, "Unfinished Tales");
        this.user.addDeck(newDeck);
        this.user.setLastSelectedDeck(newDeck);
        this.deckPracticeManager.syncSelectedDeck();

        this.mainDeck.setName("Old deck renamed");

        assertEquals("Unfinished Tales", this.deckPracticeManager.getCurrFlashCardReader().getDeckName());
    }

    @Test
    @DisplayName("testDeckWithCardsKnown ensures the proper flash card is selected is some cards are marked as known")
    void testDeckWithCardsKnown() throws EmptyPromptException, EmptyAnswerException, DeckNotInUserException {
        Deck newDeck = new Deck(40, "MyDeck");
        FlashCard fc = new FlashCard("1", "2", 30);
        FlashCard fc2 = new FlashCard("1", "2", 29);
        newDeck.addCard(fc);
        newDeck.addCard(fc2);
        this.user.addDeck(newDeck);
        fc.setKnown(true);
        this.deckPracticeManager.selectNewDeck(1);
        assertEquals(fc2, this.deckPracticeManager.getCurrFlashCardReader().getCurrentCard());
    }
}
