package comp3350.kaiwe.persistence;

import comp3350.kaiwe.model.FlashCard;

public class FlashCardPersistenceStub implements IFlashCardPersistence {
    private FlashCard card;

    public FlashCardPersistenceStub() {
        this.card = new FlashCard("What is the powerhouse of the cell?", "Mitochondria");
    }

    public FlashCardPersistenceStub(FlashCard card) {
        this.card = card;
    }

    @Override
    public FlashCard getCard() {
        return card;
    }

    @Override
    public void saveCard(FlashCard card) {
        this.card = card;
    }
}