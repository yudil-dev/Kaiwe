package comp3350.kaiwe.logic;

import comp3350.kaiwe.model.FlashCard;
import comp3350.kaiwe.model.exceptions.EmptyPromptException;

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
