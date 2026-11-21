package comp3350.kaiwe.logic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;


public class FlashCardWriterTest {

    private Deck deck;
    private FlashCardWriter writer;

    @BeforeEach
    public void setup() {
        this.deck = new Deck(1, "Testing Deck");

        try {
            this.deck.addCard(new FlashCard("Prompt 1", "Answer 1", 1));
            this.deck.addCard(new FlashCard("Prompt 2", "Answer 2", 2));
            this.deck.addCard(new FlashCard("Prompt 3", "Answer 3", 3));
        } catch (Exception e) {

        }

        this.writer = new FlashCardWriter(this.deck, mock(IFlashCardPersistence.class));
    }

    @Test
    @DisplayName("Adding a card to a deck fails when the card has an empty prompt.")
    public void addCardPromptFail() {
        assertThrows(EmptyPromptException.class, () ->
                writer.addCard("", "Answer", 4)
        );
    }

    @Test
    @DisplayName("Adding a card to a deck fails when the card has an empty answer.")
    public void addCardAnswerFail() {
        assertThrows(EmptyAnswerException.class, () ->
                writer.addCard("Prompt", "", 4)
        );
    }


    @Test
    @DisplayName("Adding a card to a deck succeeds with valid inputs.")
    public void addCardSuccess() throws EmptyAnswerException, EmptyPromptException{
        writer.addCard("What is the Answer to Life, the Universe, and Everything?", "Forty-Two", 4);
        assertEquals(4, deck.getTotalCardCount());
    }

    @Test
    @DisplayName("Editing a card in a deck fails with invalid inputs.")
    public void editCardFail() {
        assertThrows(EmptyPromptException.class, () ->
                writer.updateCard(0, "", "Forty-Three")
        );
    }

    @Test
    @DisplayName("Editing a card in a deck succeeds with valid inputs.")
    public void editCardSuccess() throws EmptyAnswerException, EmptyPromptException{
        writer.updateCard(0, "What is the Answer to Life, the Universe, and Some Things?", "Forty-Three");
        assertEquals("What is the Answer to Life, the Universe, and Some Things?", deck.getCards().get(0).getPrompt());
        assertEquals("Forty-Three", deck.getCards().get(0).getAnswer());
    }

    @Test
    @DisplayName("markCurrentCardKnown sets the current card's isKnown flag to true without removing it.")
    public void markCurrentCardKnownSuccess() {

        assertFalse(deck.getCurrCard().isKnown());

        writer.markCurrentCardKnown();

        assertTrue(deck.getCurrCard().isKnown());
        assertEquals(3, deck.getTotalCardCount());
    }

    @Test
    @DisplayName("resetDeck resets all cards to unknown, returns index to 0")
    public void resetDeckSuccess() {

        writer.markCurrentCardKnown();
        deck.incrementCurrCardIndex();
        writer.markCurrentCardKnown();

        writer.resetDeck();

        assertEquals(0, deck.getCurrCardIndex());
        for (FlashCard card : deck.getCards()) {
            assertFalse(card.isKnown());
        }
    }


}