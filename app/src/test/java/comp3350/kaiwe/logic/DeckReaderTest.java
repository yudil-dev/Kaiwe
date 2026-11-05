package comp3350.kaiwe.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.logic.exceptions.DeckIndexOutOfBoundsException;
import comp3350.kaiwe.logic.exceptions.EmptyDeckException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.presentation.DeckDisplayFragment;

public class DeckReaderTest {
    private Deck deck;
    private DeckReader reader;

    private FlashCard first;
    private FlashCard second;
    private FlashCard third;

    @BeforeEach
    void setUp() throws Exception {
        deck = new Deck("Biology");
        reader = new DeckReader(deck, mock(DeckDisplayFragment.class));

        first = new FlashCard("Prompt 1", "Answer 1");
        second = new FlashCard("Prompt 2", "Answer 2");
        third = new FlashCard("Prompt 3", "Answer 3");

        deck.addCard(first);
        deck.addCard(second);
        deck.addCard(third);
    }

    @Test
    @DisplayName("getNextCard advances index sequentially and returns expected cards")
    void getNextCardSuccess() throws DeckIndexOutOfBoundsException {
        reader.getNextCard();
        assertEquals(second, deck.getCurrCard());

        reader.getNextCard();
        assertEquals(third, deck.getCurrCard());
    }

    @Test
    @DisplayName("getNextCard throws DeckIndexOutOfBoundsException at the end of the deck")
    void getNextCardBoundaryException() throws DeckIndexOutOfBoundsException {

        reader.getNextCard(); // Index 1 (card2)
        reader.getNextCard(); // Index 2 (card3 - last card)

        assertThrows(DeckIndexOutOfBoundsException.class, reader::getNextCard);
        assertEquals(third, deck.getCurrCard());
    }

    @Test
    @DisplayName("getPreviousCard moves back to the preceding card after advancing")
    void getPreviousCardSuccess() throws DeckIndexOutOfBoundsException {
        reader.getNextCard();
        reader.getNextCard();

        reader.getPreviousCard();
        assertEquals(second, deck.getCurrCard());
        reader.getPreviousCard();
        assertEquals(first, deck.getCurrCard());
    }

    @Test
    @DisplayName("getPreviousCard throws DeckIndexOutOfBoundsException at the start of the deck")
    void getPreviousCardBoundaryException() {

        assertThrows(DeckIndexOutOfBoundsException.class, reader::getPreviousCard);
        assertEquals(first, deck.getCurrCard());
    }

    @Test
    @DisplayName("getCurrentCardNumber reflects the 1-based index as cards advance and retreat")
    void getCurrentCardNumberTracking() throws DeckIndexOutOfBoundsException {
        // Starts on card 1
        assertEquals(0, deck.getCurrCardIndex());

        reader.getNextCard();
        assertEquals(1, deck.getCurrCardIndex());

        reader.getNextCard();
        assertEquals(2, deck.getCurrCardIndex());

        reader.getPreviousCard();
        assertEquals(1, deck.getCurrCardIndex());

    }

    @Test
    @DisplayName("removeCurrentCardIndexing ensures that deck indexing is properly updated after removing a card")
    void removeCurrentCardIndexing() {
        // Starts on card index 0
        assertEquals(0, deck.getCurrCardIndex());

        // Increments to 1
        deck.incrementCurrCardIndex();
        reader.removeCurrentCard();

       assertEquals(2, deck.getCards().size());
       assertEquals(0, deck.getCurrCardIndex());

    }

    @Test
    @DisplayName("removeLastCurrentCard ensures that deck indexing and error handling is properly updated after removing the last card")
    void removeLastCurrentCard() throws DeckIndexOutOfBoundsException {

        // Increments to last card
        deck.incrementCurrCardIndex();
        deck.incrementCurrCardIndex();

        // Removes all cards, updating to the next card in the queue
        reader.removeCurrentCard();
        reader.getNextCard();
        reader.removeCurrentCard();
        reader.getNextCard();
        reader.removeCurrentCard();
        assertThrows(EmptyDeckException.class, () -> reader.getNextCard());
        assertThrows(EmptyDeckException.class, () -> reader.getPreviousCard());

        assertEquals(0, deck.getCards().size());
        // Card index shouldn't stay below 0
        assertEquals(0, deck.getCurrCardIndex());
    }

    @Test
    @DisplayName("testDeckAttributes ensures that the deck reader correctly passes along Deck attributes")
    void testDeckAttributes() {

        assertEquals("Biology", reader.getDeckName());
        assertEquals(first, reader.getCurrentCard());
        assertEquals(0, reader.getCurrCardIndex());

        deck.incrementCurrCardIndex();
        deck.incrementCurrCardIndex();

        assertEquals(third, reader.getCurrentCard());
        assertEquals(2, reader.getCurrCardIndex());

        assertEquals(3, reader.getTotalCardCount());
    }

    @Test
    @DisplayName("testDeckResetting ensures that when resetDeck is called, the reader's deck is the deck passed in")
    void testDeckResetting() {

        assertEquals(this.deck, this.reader.getDeck());
        Deck newDeck = new Deck("NewName");
        this.reader.resetDeck(newDeck);

        assertEquals(newDeck, this.reader.getDeck());
    }
}
