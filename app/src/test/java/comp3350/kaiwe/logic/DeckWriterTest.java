package comp3350.kaiwe.logic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class DeckWriterTest {

    private Deck deck;
    private DeckWriter test;

    @BeforeEach
    public void setup() {
        this.deck = new Deck("Testing Deck");
        this.test = new DeckWriter(this.deck);
    }

    @Test
    @DisplayName("Adding a card to a deck fails when the card has an empty prompt.")
    public void addCardPromptFail() {
        assertThrows(EmptyPromptException.class, () ->
                test.addCard("", "Answer", 0)
        );
    }

    @Test
    @DisplayName("Adding a card to a deck fails when the card has an empty answer.")
    public void addCardAnswerFail() {
        assertThrows(EmptyAnswerException.class, () ->
                test.addCard("Prompt", "", 0)
        );
    }


    @Test
    @DisplayName("Adding a card to a deck succeeds with valid inputs.")
    public void addCardSuccess() throws EmptyAnswerException, EmptyPromptException{
        test.addCard("What is the Answer to Life, the Universe, and Everything?", "Forty-Two", 0);
        assert(!deck.getCards().isEmpty());
    }
}