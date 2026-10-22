package comp3350.kaiwe.logic;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.category.Science;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

public class AccessFlashCardTest {

    private Deck deck;
    private AccessFlashCards test;

    @Before
    public void setup() {
        this.deck = new Deck("Testing Deck", new Science());
        this.test = new AccessFlashCards(this.deck);
    }

    @Test
    public void addCardPromptFail() {
        try{
            test.addCard("", "Answer");
            fail("Card was added to the deck without throwing an exception.");
        } catch(EmptyPromptException epe) {
            System.out.println("Card creation correctly throws exception for empty prompt");
        } catch(EmptyAnswerException eae) {
            fail("Card creation was incorrectly passed in an empty answer");
        }
    }

    @Test
    public void addCardAnswerFail() {
        try{
            test.addCard("Prompt", "");
            fail("Card was added to the deck without throwing an exception.");
        } catch(EmptyPromptException epe) {
            fail("Card creation was incorrectly passed in an empty prompt");
        } catch(EmptyAnswerException eae) {
            System.out.println("Card creation correctly throws exception for empty answer");
        }
    }

    @Test
    public void addCardSuccess() {
        try {
            test.addCard("What is the Answer to Life, the Universe, and Everything?", "Forty-Two");
            assert(!deck.getCards().isEmpty());
        } catch(EmptyPromptException epe) {
            fail("Prompt was incorrectly passed into card construction.");
        } catch(EmptyAnswerException eae) {
            fail("Answer was incorrectly passed into card construction.");
        }
    }
}