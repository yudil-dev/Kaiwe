package comp3350.kaiwe.logic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccessFlashCardTest {

    private Deck deck;
    private AccessFlashCards test;

    @BeforeEach
    public void setup() {
        this.deck = new Deck("Testing Deck");
        this.test = new AccessFlashCards(this.deck);
    }

    @Test
    @DisplayName("Adding a card to a deck fails when the card has an empty prompt.")
    public void addCardPromptFail() {
        assertThrows(EmptyPromptException.class, () ->
                test.addCard("", "Answer")
        );
    }

    @Test
    @DisplayName("Adding a card to a deck fails when the card has an empty answer.")
    public void addCardAnswerFail() {
        assertThrows(EmptyAnswerException.class, () ->
                test.addCard("Prompt", "")
        );
    }


    @Test
    @DisplayName("Adding a card to a deck succeeds with valid inputs.")
    public void addCardSuccess() throws EmptyAnswerException, EmptyPromptException{
        test.addCard("What is the Answer to Life, the Universe, and Everything?", "Forty-Two");
        assert(!deck.getCards().isEmpty());

    }
}