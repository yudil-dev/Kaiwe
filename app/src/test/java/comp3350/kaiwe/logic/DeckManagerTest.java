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
    @DisplayName("getNextCard advances index sequentially and returns expected cards")
    void testGetNextCardSuccess() throws NullDeckException, DeckIndexOutOfBoundsException {
        DeckManager manager = new DeckManager(sampleDeck);

        FlashCard second = manager.getNextCard();
        assertEquals(card2, second);
        assertEquals(card2, manager.getCurrCard());

        FlashCard third = manager.getNextCard();
        assertEquals(card3, third);
        assertEquals(card3, manager.getCurrCard());
    }

    @Test
    @DisplayName("getNextCard throws DeckIndexOutOfBoundsException at the end of the deck")
    void testGetNextCardBoundaryException() throws NullDeckException, DeckIndexOutOfBoundsException {
        DeckManager manager = new DeckManager(sampleDeck);

        manager.getNextCard(); // Index 1 (card2)
        manager.getNextCard(); // Index 2 (card3 - last card)

        assertThrows(DeckIndexOutOfBoundsException.class, manager::getNextCard);
        assertEquals(card3, manager.getCurrCard());
    }

    @Test
    @DisplayName("getPreviousCard throws DeckIndexOutOfBoundsException at the start of the deck")
    void testGetPreviousCardBoundaryExceptionAtStart() throws NullDeckException {
        DeckManager manager = new DeckManager(sampleDeck);

        assertThrows(DeckIndexOutOfBoundsException.class, manager::getPreviousCard);
        assertEquals(card1, manager.getCurrCard());
    }

    @Test
    @DisplayName("getPreviousCard moves back to the preceding card after advancing")
    void testGetPreviousCardSuccess() throws NullDeckException, DeckIndexOutOfBoundsException {
        DeckManager manager = new DeckManager(sampleDeck);

        manager.getNextCard(); // Move to card2
        assertEquals(card2, manager.getCurrCard());

        FlashCard previous = manager.getPreviousCard(); // Move back to card1
        assertEquals(card1, previous);
        assertEquals(card1, manager.getCurrCard());
    }

    @Test
    @DisplayName("Single card deck cannot move forward or backward")
    void testSingleCardDeckBoundaries() throws Exception {
        Deck singleCardDeck = new Deck("Single Card Deck");
        singleCardDeck.addCard(card1);

        DeckManager manager = new DeckManager(singleCardDeck);

        assertEquals(card1, manager.getCurrCard());
        assertThrows(DeckIndexOutOfBoundsException.class, manager::getNextCard);
        assertThrows(DeckIndexOutOfBoundsException.class, manager::getPreviousCard);
    }

    @Test
    @DisplayName("getTotalCardCount returns the correct total number of cards in the deck")
    void testGetTotalCardCount() throws NullDeckException {
        DeckManager manager = new DeckManager(sampleDeck);

        assertEquals(3, manager.getTotalCardCount());
    }

    @Test
    @DisplayName("getCurrentCardNumber reflects the 1-based index as cards advance and retreat")
    void testGetCurrentCardNumberTracking() throws NullDeckException, DeckIndexOutOfBoundsException {
        DeckManager manager = new DeckManager(sampleDeck);

        // Starts on card 1
        assertEquals(1, manager.getCurrentCardNumber());

        // Advance to card 2
        manager.getNextCard();
        assertEquals(2, manager.getCurrentCardNumber());

        // Advance to card 3
        manager.getNextCard();
        assertEquals(3, manager.getCurrentCardNumber());

        // Step back to card 2
        manager.getPreviousCard();
        assertEquals(2, manager.getCurrentCardNumber());
    }
}