package comp3350.kaiwe.persistence.stubs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;



public class FlashCardPersistenceStub implements IFlashCardPersistence {

    private List<FlashCard> data;

    public FlashCardPersistenceStub() {
        data = new ArrayList<FlashCard>();

        try {
            data.add(new FlashCard("What organelle is known as the powerhouse of the cell?", "Mitochondria", 0));
            data.add(new FlashCard("Which organelle is responsible for synthesizing proteins?", "Ribosome", 1));
            data.add(new FlashCard("What organelle contains digestive enzymes to break down waste?", "Lysosome", 2));
            data.add(new FlashCard("Which organelle modifies, sorts, and packages proteins for secretion?", "Golgi apparatus", 3));
            data.add(new FlashCard("What rigid layer outside the plasma membrane provides structure to plant cells?", "Cell wall", 4));
            data.add(new FlashCard("Where does photosynthesis take place inside plant cells?", "Chloroplast", 5));
        } catch (EmptyPromptException | EmptyAnswerException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<FlashCard> getCardsFromDeck(int deckID) {
        return data;
    }

    @Override
    public void deleteFlashCard(FlashCard fc) {
        data.remove(fc);
    }

    @Override
    public void updateFlashCard(FlashCard fc) throws EmptyAnswerException, EmptyPromptException {
        int index = data.indexOf(fc);
        data.get(index).setPrompt(fc.getPrompt());
        data.get(index).setAnswer(fc.getAnswer());
    }

    @Override
    public void saveFlashCard(Deck currDeck, FlashCard fc) {
        data.add(fc);
    }
}
