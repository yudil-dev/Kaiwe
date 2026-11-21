package comp3350.kaiwe.objects;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

public class FlashCardTest {
    @Test
    @DisplayName("Retrieves Prompt from a created card.")
    public void retrievePrompt() throws EmptyPromptException, EmptyAnswerException {
        FlashCard card = new FlashCard("What is the Answer to the Ultimate Question of Life, the Universe, and Everything?", "dummy", 1);
        assertEquals("What is the Answer to the Ultimate Question of Life, the Universe, and Everything?", card.getPrompt());
    }

    @Test
    @DisplayName("Retrieves Answer from a created card.")
    public void retrieveAnswer() throws EmptyPromptException, EmptyAnswerException {
        FlashCard card = new FlashCard("dummy", "Forty-Two", 1);
        assertEquals("Forty-Two", card.getAnswer());
    }
}
