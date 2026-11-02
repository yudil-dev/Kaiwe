package comp3350.kaiwe.logic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.logic.exceptions.DeckIndexOutOfBoundsException;
import comp3350.kaiwe.logic.exceptions.NullDeckException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DeckManagerTest {

    private Deck sampleDeck;
    private FlashCard card1;
    private FlashCard card2;
    private FlashCard card3;

    @BeforeEach
    void setUp() throws Exception {
        sampleDeck = new Deck("Biology");

        card1 = new FlashCard("Prompt 1", "Answer 1");
        card2 = new FlashCard("Prompt 2", "Answer 2");
        card3 = new FlashCard("Prompt 3", "Answer 3");

        sampleDeck.addCard(card1);
        sampleDeck.addCard(card2);
        sampleDeck.addCard(card3);
    }

    @Test
    @DisplayName("Constructor throws NullDeckException when passed a null deck")
    void testConstructorNullDeck() {
        assertThrows(NullDeckException.class, () -> new DeckManager(null));
    }

    @Test
    @DisplayName("Deck name and initial card are properly initialized")
    void testInitialState() throws NullDeckException {
        DeckManager manager = new DeckManager(sampleDeck);

        assertEquals("Biology", manager.getName());
        assertNotNull(manager.getCurrCard());
        assertEquals(card1, manager.getCurrCard());
    }

    @Test
    @DisplayName("getTotalCardCount returns the correct total number of cards in the deck")
    void testGetTotalCardCount() throws NullDeckException {
        DeckManager manager = new DeckManager(sampleDeck);

        assertEquals(3, manager.getTotalCardCount());
    }


}