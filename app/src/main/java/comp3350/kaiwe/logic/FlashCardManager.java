package comp3350.kaiwe.logic;

import comp3350.kaiwe.objects.FlashCard;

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

}
