package comp3350.kaiwe.objects;

import org.junit.Test;
import static org.junit.Assert.*;

import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

public class FlashCardTest {

    @Test
    public void retrievePrompt() {
        try {
            FlashCard card = new FlashCard("What is the Answer to the Ultimate Question of Life, the Universe, and Everything?", "dummy");
            assertEquals("What is the Answer to the Ultimate Question of Life, the Universe, and Everything?", card.getPrompt());
        } catch(EmptyPromptException epe) {
            fail("Prompt was not passed-in correctly.");
        } catch(EmptyAnswerException eae) {
            fail("Answer was not passed-in correctly.");
        }
    }

    @Test
    public void retrieveAnswer() {
        try {
            FlashCard card = new FlashCard("dummy", "Forty-Two");
            assertEquals("Forty-Two", card.getAnswer());
        }catch(EmptyPromptException epe) {
            fail("Prompt was not passed-in correctly.");
        } catch(EmptyAnswerException eae) {
            fail("Answer was not passed-in correctly.");
        }
    }
}
