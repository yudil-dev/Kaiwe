package comp3350.kaiwe.logic;

import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

/**
 * Manages access and interactions for a single active {@link FlashCard}.
 */
public class FlashCardManager {

    FlashCard flashCard;

    public FlashCardManager(FlashCard flashCard) {
        this.flashCard = flashCard;
    }

    public FlashCardManager(String prompt, String answer) throws EmptyPromptException, EmptyAnswerException {
        this.flashCard = new FlashCard(prompt, answer);
    }

    public String getPrompt() {
        return flashCard.getPrompt();
    }

    public String getAnswer() {
        return flashCard.getAnswer();
    }

    public FlashCard getCard() { return this.flashCard; }

}
