package comp3350.kaiwe.persistence;

import comp3350.kaiwe.model.FlashCard;

public interface IFlashCardPersistence {
    FlashCard getCard();
    void saveCard(FlashCard card);
}