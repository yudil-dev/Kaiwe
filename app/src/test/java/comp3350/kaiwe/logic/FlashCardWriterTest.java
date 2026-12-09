package comp3350.kaiwe.logic;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.logic.deck.FlashCardWriter;
import comp3350.kaiwe.logic.exceptions.EmptyDeckNameException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

public class FlashCardWriterTest {

    private Deck deck;
    private FlashCardWriter writer;

    @BeforeEach
    public void setup() throws Exception{
        this.deck = new Deck(1, "Testing Deck");

        this.deck.addCard(new FlashCard("Prompt 1", "Answer 1", 1));
        this.deck.addCard(new FlashCard("Prompt 2", "Answer 2", 2));
        this.deck.addCard(new FlashCard("Prompt 3", "Answer 3", 3));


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
    @DisplayName("Editing a card in a deck succeeds with valid inputs.")
    public void testRemoveCard() throws EmptyAnswerException, EmptyPromptException {
        FlashCard card =  this.deck.getCards().get(0);

        assertTrue(this.deck.getCards().contains(card));
        
        this.writer.removeCard(0);
        Assertions.assertFalse(this.deck.getCards().contains(card));
    }

    @Test
    @DisplayName("Changing Deck Name to Invalid Name")
    public void testSetInvalidDeckNameThrowsException() {
        assertThrows(EmptyDeckNameException.class,() -> writer.updateDeckName(""));
        assertThrows(EmptyDeckNameException.class,() -> writer.updateDeckName(null));
    }

    @Test
    @DisplayName("Change Deck Name to Valid Name, Verify deckname gets changed")
    public void testSetDeckName() throws EmptyDeckNameException{
        final String UPDATED_NAME = "New Name";
        writer.updateDeckName(UPDATED_NAME);
        assertEquals(UPDATED_NAME, deck.getName());

    }
}