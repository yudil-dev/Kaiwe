package comp3350.kaiwe.objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.logic.exceptions.NullDeckException;

public class DeckTest {
    private Deck deck;
    private FlashCard card1;
    private FlashCard card2;
    private FlashCard card3;

    @BeforeEach
    void setUp() throws Exception {
        deck = new Deck("Biology");

        card1 = new FlashCard("Prompt 1", "Answer 1");
        card2 = new FlashCard("Prompt 2", "Answer 2");
        card3 = new FlashCard("Prompt 3", "Answer 3");

        deck.addCard(card1);
        deck.addCard(card2);
        deck.addCard(card3);
    }

    @Test
    @DisplayName("getTotalCardCount returns the correct total number of cards in the deck")
    void testGetTotalCardCount() {
        assertEquals(3, deck.getTotalCardCount());
    }

    @Test
    @DisplayName("Deck name and initial card are properly initialized")
    void testInitialState() throws NullDeckException {
        assertEquals("Biology", deck.getName());
        assertNotNull(deck.getCurrCard());
        assertEquals(card1, deck.getCurrCard());
    }
}
