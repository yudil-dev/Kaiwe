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

    public String getPrompt() {
        return flashCard.getPrompt();
    }

    public String getAnswer() {
        return flashCard.getAnswer();
    }

    public void setPrompt(String prompt) throws EmptyPromptException { this.flashCard.setPrompt(prompt); }

    public void setAnswer(String answer) throws EmptyAnswerException { this.flashCard.setAnswer(answer); }

    public FlashCard getCard() { return this.flashCard; }

}
