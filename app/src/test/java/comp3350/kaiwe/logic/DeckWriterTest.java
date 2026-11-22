package comp3350.kaiwe.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import java.util.Objects;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;

public class DeckWriterTest {

    private User user;
    private DeckWriter writer;
    private IDeckPersistence persistence;

    @BeforeEach
    public void setup() {
        this.user = new User("tester", "4");

        this.persistence = mock(IDeckPersistence.class);
        this.writer = new DeckWriter(this.user, persistence);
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
    @DisplayName("DeckWriter successfully fails to add a deck with an empty name")
    public void deckAddedFail() {

    }
}
