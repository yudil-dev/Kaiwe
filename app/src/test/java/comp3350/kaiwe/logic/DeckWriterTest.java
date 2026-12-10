package comp3350.kaiwe.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import comp3350.kaiwe.logic.deck.DeckWriter;
import comp3350.kaiwe.logic.exceptions.EmptyDeckNameException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;

public class DeckWriterTest {

    private User user;
    private DeckWriter writer;
    private IDeckPersistence persistence;
    private IUserPersistence userPersistence;

    @BeforeEach
    public void setup() {
        this.user = new User("tester", "4");

        this.persistence = mock(IDeckPersistence.class);
        this.userPersistence = mock(IUserPersistence.class);
        this.writer = new DeckWriter(this.user, persistence, userPersistence);
    }

    @Test
    @DisplayName("Deck Writer successfully adds a deck to the user's list of decks")
    public void deckAddedSuccessful() {
        Deck expected = new Deck(0, "My First Deck!");

        assert(this.user.getDecks().isEmpty());
        assertFalse(this.user.getDecks().contains(expected));

        writer.addDeck("My First Deck!");

        assertEquals(1, this.user.getDecks().size());
        assert((this.user.getDecks().contains(expected)));

    }

    @Test
    @DisplayName("renameDeck changes the deck's name and persists the change")
    public void renameDeckSuccessful() throws EmptyDeckNameException {
        Deck deck = new Deck(1, "Old Name");
        user.addDeck(deck);

        writer.renameDeck(deck, "New Name");

        assertEquals("New Name", deck.getName());
        verify(persistence).updateDeck(deck);
    }

    @Test
    @DisplayName("renameDeck trims surrounding whitespace from the new name")
    public void renameDeckTrimsName() throws EmptyDeckNameException {
        Deck deck = new Deck(1, "Old Name");

        writer.renameDeck(deck, "  Trimmed  ");

        assertEquals("Trimmed", deck.getName());
    }

    @Test
    @DisplayName("renameDeck rejects an empty, blank or null name and leaves the deck untouched")
    public void renameDeckInvalidName() {
        Deck deck = new Deck(1, "Old Name");

        assertThrows(EmptyDeckNameException.class, () -> writer.renameDeck(deck, ""));
        assertThrows(EmptyDeckNameException.class, () -> writer.renameDeck(deck, "   "));
        assertThrows(EmptyDeckNameException.class, () -> writer.renameDeck(deck, null));

        assertEquals("Old Name", deck.getName());
        verify(persistence, never()).updateDeck(any(Deck.class));
    }

    @Test
    @DisplayName("deleteDeck removes the deck from the user and from persistence")
    public void deleteDeckSuccessful() {
        Deck deck1 = new Deck(1, "First");
        Deck deck2 = new Deck(2, "Second");
        user.addDeck(deck1);
        user.addDeck(deck2);

        writer.deleteDeck(deck1);

        assertFalse(user.getDecks().contains(deck1));
        assertTrue(user.getDecks().contains(deck2));
        verify(persistence).deleteDeck(deck1);
    }

    @Test
    @DisplayName("deleteDeck moves the last selected deck to a remaining deck when it was deleted")
    public void deleteDeckReselectsLastSelectedDeck() {
        Deck deck1 = new Deck(1, "First");
        Deck deck2 = new Deck(2, "Second");
        user.addDeck(deck1);
        user.addDeck(deck2);
        user.setLastSelectedDeck(deck1);

        writer.deleteDeck(deck1);

        assertSame(deck2, user.getLastSelectedDeck());
    }

    @Test
    @DisplayName("deleteDeck leaves the last selected deck alone when a different deck was deleted")
    public void deleteDeckKeepsOtherSelection() {
        Deck deck1 = new Deck(1, "First");
        Deck deck2 = new Deck(2, "Second");
        user.addDeck(deck1);
        user.addDeck(deck2);
        user.setLastSelectedDeck(deck2);

        writer.deleteDeck(deck1);

        assertSame(deck2, user.getLastSelectedDeck());
    }

    @Test
    @DisplayName("deleteDeck saves the new selection when the selected deck was deleted")
    public void deleteDeckPersistsNewSelection() {
        Deck deck1 = new Deck(1, "First");
        Deck deck2 = new Deck(2, "Second");
        user.addDeck(deck1);
        user.addDeck(deck2);
        user.setLastSelectedDeck(deck1);

        writer.deleteDeck(deck1);

        verify(userPersistence).updateSelectedDeck(2, "tester");
        verify(userPersistence, never()).updateSelectedDeck(eq(1), anyString());
    }

    @Test
    @DisplayName("deleteDeck doesn't touch the saved selection when a different deck was deleted")
    public void deleteDeckLeavesSavedSelectionAlone() {
        Deck deck1 = new Deck(1, "First");
        Deck deck2 = new Deck(2, "Second");
        user.addDeck(deck1);
        user.addDeck(deck2);
        user.setLastSelectedDeck(deck2);

        writer.deleteDeck(deck1);

        verify(userPersistence, never()).updateSelectedDeck(anyInt(), anyString());
    }

    @Test
    @DisplayName("deleteDeck on the user's only deck clears the selection without failing")
    public void deleteDeckOnlyDeck() {
        Deck deck1 = new Deck(1, "First");
        user.addDeck(deck1);
        user.setLastSelectedDeck(deck1);

        writer.deleteDeck(deck1);

        assertTrue(user.getDecks().isEmpty());
        assertNull(user.getLastSelectedDeck());
        verify(persistence).deleteDeck(deck1);
        verify(userPersistence, never()).updateSelectedDeck(anyInt(), anyString());
    }
}
