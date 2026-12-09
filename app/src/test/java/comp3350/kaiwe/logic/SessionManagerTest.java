package comp3350.kaiwe.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.logic.deck.DeckPracticeManager;
import comp3350.kaiwe.logic.exceptions.CannotDeleteLastDeckException;
import comp3350.kaiwe.logic.exceptions.DeckNotInUserException;
import comp3350.kaiwe.logic.exceptions.EmptyDeckNameException;
import comp3350.kaiwe.logic.exceptions.UserDeckNotSelectedException;
import comp3350.kaiwe.logic.user.LoginManager;
import comp3350.kaiwe.logic.user.UserManager;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;

public class SessionManagerTest {

    private LoginManager loginManager;
    private IUserPersistence userPersistence;
    private IDeckPersistence deckPersistence;
    private IFlashCardPersistence flashCardPersistence;

    private User user;
    private Deck deckA;
    private Deck deckB;

    private SessionManager sessionManager;

    @BeforeEach
    public void setup() {
        loginManager = mock(LoginManager.class); // getUser() returns null until logIn() is called
        userPersistence = mock(IUserPersistence.class);
        deckPersistence = mock(IDeckPersistence.class);
        flashCardPersistence = mock(IFlashCardPersistence.class);

        user = new User("tester", "4");
        deckA = new Deck(1, "Deck A");
        deckB = new Deck(2, "Deck B");

        sessionManager = new SessionManager(loginManager, userPersistence, deckPersistence, flashCardPersistence);
    }

    /** Makes the test user the logged-in user, with no decks. */
    private void logIn() {
        when(loginManager.getUser()).thenReturn(user);
    }

    /** Logs in the test user with two decks, deck A being the one currently managed. */
    private void logInWithTwoDecks() {
        logIn();
        user.addDeck(deckA);
        user.addDeck(deckB);
        user.setCurrManageDeckSelected(deckA);
    }


    @Test
    @DisplayName("selectDeck makes the given deck the one being managed")
    public void selectDeckSuccessful() throws Exception {
        logInWithTwoDecks();

        sessionManager.selectDeck(deckB);

        assertSame(deckB, user.getCurrManageDeckSelected());
    }

    @Test
    @DisplayName("selectDeck rejects a deck the user doesn't own and leaves the selection unchanged")
    public void selectDeckNotOwnedByUser() {
        logInWithTwoDecks();

        assertThrows(DeckNotInUserException.class,
                () -> sessionManager.selectDeck(new Deck(99, "Someone else's deck")));

        assertSame(deckA, user.getCurrManageDeckSelected());
    }

    @Test
    @DisplayName("selectDeck rejects a null deck and leaves the selection unchanged")
    public void selectDeckNull() {
        logInWithTwoDecks();

        assertThrows(DeckNotInUserException.class, () -> sessionManager.selectDeck(null));

        assertSame(deckA, user.getCurrManageDeckSelected());
    }

    @Test
    @DisplayName("selectDeck fails when nobody is logged in")
    public void selectDeckNotLoggedIn() {
        assertThrows(UserNotLoggedInException.class, () -> sessionManager.selectDeck(deckA));
    }


    @Test
    @DisplayName("getCurrFlashCardReader reads the deck currently being managed")
    public void getReaderSuccessful() throws Exception {
        logInWithTwoDecks();

        assertEquals("Deck A", sessionManager.getCurrFlashCardReader().getDeckName());
    }

    @Test
    @DisplayName("getCurrFlashCardReader fails when nobody is logged in")
    public void getReaderNotLoggedIn() {
        assertThrows(UserNotLoggedInException.class, () -> sessionManager.getCurrFlashCardReader());
    }

    @Test
    @DisplayName("getCurrFlashCardReader fails when no deck is being managed")
    public void getReaderNoDeckSelected() {
        logIn();

        assertThrows(UserDeckNotSelectedException.class, () -> sessionManager.getCurrFlashCardReader());
    }


    @Test
    @DisplayName("getCurrFlashCardWriter writes to the deck currently being managed")
    public void getWriterSuccessful() throws Exception {
        logInWithTwoDecks();

        sessionManager.getCurrFlashCardWriter().addCard("prompt", "answer", 5);

        assertEquals(1, deckA.getCards().size());
        assertEquals(0, deckB.getCards().size());
    }

    @Test
    @DisplayName("getCurrFlashCardWriter fails when nobody is logged in")
    public void getWriterNotLoggedIn() {
        assertThrows(UserNotLoggedInException.class, () -> sessionManager.getCurrFlashCardWriter());
    }

    @Test
    @DisplayName("getCurrFlashCardWriter fails when no deck is being managed")
    public void getWriterNoDeckSelected() {
        logIn();

        assertThrows(UserDeckNotSelectedException.class, () -> sessionManager.getCurrFlashCardWriter());
    }


    @Test
    @DisplayName("getCurrDeckWriter returns a writer that adds decks to the logged-in user")
    public void getDeckWriterSuccessful() throws Exception {
        logInWithTwoDecks();

        sessionManager.getCurrDeckWriter().addDeck("Deck C");

        assertEquals(3, user.getDecks().size());
    }

    @Test
    @DisplayName("getCurrDeckWriter fails when nobody is logged in")
    public void getDeckWriterNotLoggedIn() {
        assertThrows(UserNotLoggedInException.class, () -> sessionManager.getCurrDeckWriter());
    }

    @Test
    @DisplayName("getCurrDeckWriter fails when no deck is being managed")
    public void getDeckWriterNoDeckSelected() {
        logIn();

        assertThrows(UserDeckNotSelectedException.class, () -> sessionManager.getCurrDeckWriter());
    }


    @Test
    @DisplayName("getDeckPracticeManager practises the user's last selected deck")
    public void getPracticeManagerSuccessful() throws Exception {
        logInWithTwoDecks();
        user.setLastSelectedDeck(deckB);

        DeckPracticeManager practiceManager = sessionManager.getDeckPracticeManager();

        assertEquals("Deck B", practiceManager.getCurrFlashCardReader().getDeckName());
    }

    @Test
    @DisplayName("getDeckPracticeManager fails when nobody is logged in")
    public void getPracticeManagerNotLoggedIn() {
        assertThrows(UserNotLoggedInException.class, () -> sessionManager.getDeckPracticeManager());
    }


    @Test
    @DisplayName("getDecks returns the logged-in user's decks")
    public void getDecksSuccessful() {
        logInWithTwoDecks();

        assertEquals(2, sessionManager.getDecks().size());
        assertTrue(sessionManager.getDecks().contains(deckA));
        assertTrue(sessionManager.getDecks().contains(deckB));
    }

    @Test
    @DisplayName("getDecks is empty when nobody is logged in")
    public void getDecksNotLoggedIn() {
        assertTrue(sessionManager.getDecks().isEmpty());
    }

    @Test
    @DisplayName("getUser returns the logged-in user, or null when nobody is logged in")
    public void getUser() {
        assertNull(sessionManager.getUser());

        logIn();

        assertSame(user, sessionManager.getUser());
    }

    @Test
    @DisplayName("getUserManager manages the logged-in user")
    public void getUserManagerSuccessful() throws Exception {
        logIn();

        UserManager userManager = sessionManager.getUserManager();

        assertNotNull(userManager);
        assertEquals("tester", userManager.getUsername());
    }

    @Test
    @DisplayName("getUserManager fails when nobody is logged in")
    public void getUserManagerNotLoggedIn() {
        assertThrows(UserNotLoggedInException.class, () -> sessionManager.getUserManager());
    }


    @Test
    @DisplayName("canDeleteCurrentDeck is true only when the user has more than one deck")
    public void canDeleteCurrentDeck() {
        assertFalse(sessionManager.canDeleteCurrentDeck()); // nobody logged in

        logIn();
        assertFalse(sessionManager.canDeleteCurrentDeck()); // no decks

        user.addDeck(deckA);
        assertFalse(sessionManager.canDeleteCurrentDeck()); // one deck

        user.addDeck(deckB);
        assertTrue(sessionManager.canDeleteCurrentDeck());  // two decks
    }


    @Test
    @DisplayName("deleteCurrentDeck deletes the managed deck and switches to a remaining one")
    public void deleteCurrentDeckSuccessful() throws Exception {
        logInWithTwoDecks();

        sessionManager.deleteCurrentDeck();

        verify(deckPersistence).deleteDeck(deckA);
        assertFalse(user.containsDeck(deckA));
        assertTrue(user.containsDeck(deckB));
        assertSame(deckB, user.getCurrManageDeckSelected());
    }

    @Test
    @DisplayName("deleteCurrentDeck refuses to delete the user's only deck")
    public void deleteCurrentDeckLastDeck() {
        logIn();
        user.addDeck(deckA);
        user.setCurrManageDeckSelected(deckA);

        assertThrows(CannotDeleteLastDeckException.class, () -> sessionManager.deleteCurrentDeck());

        verify(deckPersistence, never()).deleteDeck(any());
        assertTrue(user.containsDeck(deckA));
    }

    @Test
    @DisplayName("deleteCurrentDeck fails when nobody is logged in")
    public void deleteCurrentDeckNotLoggedIn() {
        assertThrows(UserNotLoggedInException.class, () -> sessionManager.deleteCurrentDeck());
    }

    @Test
    @DisplayName("deleteCurrentDeck fails when no deck is being managed")
    public void deleteCurrentDeckNoDeckSelected() {
        logIn();

        assertThrows(UserDeckNotSelectedException.class, () -> sessionManager.deleteCurrentDeck());

        verify(deckPersistence, never()).deleteDeck(any());
    }


    @Test
    @DisplayName("renameCurrentDeck renames the managed deck, trimming the name, and persists it")
    public void renameCurrentDeckSuccessful() throws Exception {
        logInWithTwoDecks();

        sessionManager.renameCurrentDeck("  Renamed  ");

        assertEquals("Renamed", deckA.getName());
        assertEquals("Deck B", deckB.getName());
        verify(deckPersistence).updateDeck(deckA);
    }

    @Test
    @DisplayName("renameCurrentDeck rejects an empty, blank or null name and leaves the deck untouched")
    public void renameCurrentDeckInvalidName() {
        logInWithTwoDecks();

        assertThrows(EmptyDeckNameException.class, () -> sessionManager.renameCurrentDeck(""));
        assertThrows(EmptyDeckNameException.class, () -> sessionManager.renameCurrentDeck("   "));
        assertThrows(EmptyDeckNameException.class, () -> sessionManager.renameCurrentDeck(null));

        assertEquals("Deck A", deckA.getName());
        verify(deckPersistence, never()).updateDeck(any());
    }

    @Test
    @DisplayName("renameCurrentDeck fails when nobody is logged in")
    public void renameCurrentDeckNotLoggedIn() {
        assertThrows(UserNotLoggedInException.class, () -> sessionManager.renameCurrentDeck("Name"));
    }

    @Test
    @DisplayName("renameCurrentDeck fails when no deck is being managed")
    public void renameCurrentDeckNoDeckSelected() {
        logIn();

        assertThrows(UserDeckNotSelectedException.class, () -> sessionManager.renameCurrentDeck("Name"));
    }
}