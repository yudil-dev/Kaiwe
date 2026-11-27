package comp3350.kaiwe.persistence.stubs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;

public class FlashCardPersistenceStub implements IFlashCardPersistence {

    private Map<Integer, List<FlashCard>> stubCards;
    private static int nextId = 1;

    public FlashCardPersistenceStub() {
        this.stubCards = new HashMap<>();
    }

    public void createDefaultCards(int deckId) {
        List<FlashCard> data = new ArrayList<>();
        try {
            data.add(new FlashCard("What organelle is known as the powerhouse of the cell?", "Mitochondria", nextId++));
            data.add(new FlashCard("Which organelle is responsible for synthesizing proteins?", "Ribosome", nextId++));
            data.add(new FlashCard("What organelle contains digestive enzymes to break down waste?", "Lysosome", nextId++));
            data.add(new FlashCard("Which organelle modifies, sorts, and packages proteins for secretion?", "Golgi apparatus", nextId++));
            data.add(new FlashCard("What rigid layer outside the plasma membrane provides structure to plant cells?", "Cell wall", nextId++));
            data.add(new FlashCard("Where does photosynthesis take place inside plant cells?", "Chloroplast", nextId++));
        } catch (EmptyPromptException | EmptyAnswerException e) {
            throw new RuntimeException(e);
        }

        this.stubCards.put(deckId, data);
    }

    @Override
    public List<FlashCard> getCardsFromDeck(int deckID) {
        return this.stubCards.get(deckID);
    }

    @Override
    public void deleteFlashCard(FlashCard fc) {
        for (List<FlashCard> cards : this.stubCards.values()) {
                cards.remove(fc);
        }
    }

    @Override
    public void updateFlashCard(FlashCard fc) throws EmptyAnswerException, EmptyPromptException {
        for (List<FlashCard> cards : this.stubCards.values()) {
            for (FlashCard card : cards) {
                if (card.getID() == fc.getID()) {
                    card.setAnswer(fc.getAnswer());
                    card.setPrompt(fc.getPrompt());
                }
            }
        }
    }

    @Override
    public int saveFlashCard(Deck currDeck, FlashCard fc) {
        List<FlashCard> cards = this.stubCards.get(currDeck.getID());
        fc.setID(nextId);
        if (cards != null) {
            cards.add(fc);
        }
        else {
            this.stubCards.put(currDeck.getID(), new ArrayList<>(){ { add(fc);}});
        }
        return nextId++;
    }
}
