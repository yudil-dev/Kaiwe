package comp3350.kaiwe.persistence.stubs;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.IDeckPersistence;

/**
 * In-memory stub implementation of {@link IDeckPersistence} providing sample seed data
 * for testing and demonstration purposes without requiring a database connection.
 */
public class DeckPersistenceStub implements IDeckPersistence {
    List<Deck> result;

    /**
     * Initializes the persistence stub and populates it with a default "Biology" deck.
     *
     */
    public DeckPersistenceStub() throws EmptyAnswerException, EmptyPromptException {
        Deck deck = new Deck("Biology");
        deck.addCard(new FlashCard("What organelle is known as the powerhouse of the cell?", "Mitochondria"));
        deck.addCard(new FlashCard("Which organelle is responsible for synthesizing proteins?", "Ribosome"));
        deck.addCard(new FlashCard("What organelle contains digestive enzymes to break down waste?", "Lysosome"));
        deck.addCard(new FlashCard("Which organelle modifies, sorts, and packages proteins for secretion?", "Golgi apparatus"));
        deck.addCard(new FlashCard("What rigid layer outside the plasma membrane provides structure to plant cells?", "Cell wall"));
        deck.addCard(new FlashCard("Where does photosynthesis take place inside plant cells?", "Chloroplast"));

        result = new ArrayList<Deck>();
        result.add(deck);
    }

    public List<Deck> getDecksForUser(String username) {
        return result;
    }
}
