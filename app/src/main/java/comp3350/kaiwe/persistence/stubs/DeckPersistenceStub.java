package comp3350.kaiwe.persistence.stubs;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;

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
        Deck deck = new Deck(1, "Biology");
        deck.addCard(new FlashCard("What organelle is known as the powerhouse of the cell?", "Mitochondria", 0));
        deck.addCard(new FlashCard("Which organelle is responsible for synthesizing proteins?", "Ribosome", 1));
        deck.addCard(new FlashCard("What organelle contains digestive enzymes to break down waste?", "Lysosome", 2));
        deck.addCard(new FlashCard("Which organelle modifies, sorts, and packages proteins for secretion?", "Golgi apparatus", 3));
        deck.addCard(new FlashCard("What rigid layer outside the plasma membrane provides structure to plant cells?", "Cell wall", 4));
        deck.addCard(new FlashCard("Where does photosynthesis take place inside plant cells?", "Chloroplast", 5));

        result = new ArrayList<Deck>();
        result.add(deck);
    }

    public List<Deck> getDecksForUser(String username) {
        return result;
    }

    public int saveDeck(User currUser, Deck deck) {
        // Stubs should provide a static loaded set of values each time.
        System.out.println("Deck successfully saved!");
        return deck.getID();
    }
}
