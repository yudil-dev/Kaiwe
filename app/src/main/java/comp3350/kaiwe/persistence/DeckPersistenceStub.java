package comp3350.kaiwe.persistence;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.exceptions.InvalidDeckException;
import comp3350.kaiwe.persistence.exceptions.InvalidFlashCardException;

/**
 * In-memory stub implementation of {@link IDeckPersistence} providing sample seed data
 * for testing and demonstration purposes without requiring a database connection.
 */
public class DeckPersistenceStub implements IDeckPersistence{

    private List<Deck> stubDecks;

    /**
     * Initializes the persistence stub and populates it with a default "Biology" deck.
     *
     * @throws InvalidDeckException if an invalid flashcard causes deck initialization to fail
     */
    public DeckPersistenceStub() throws InvalidDeckException {
        try {
            stubDecks = new ArrayList<>();
            stubDecks.add(fillStubDeck());
            Deck deck2 = new Deck("Test Deck 1");
            deck2.addCard(new FlashCard("Sample Prompt 1", "Sample Answer 1"));
            stubDecks.add(deck2);
        } catch (EmptyAnswerException | EmptyPromptException | InvalidFlashCardException e) {
            throw new InvalidDeckException();
        }
    }

    /**
     * Constructs and returns hardcoded biology flashcard seed data.
     *
     * @return a list of populated {@link FlashCard} objects
     * @throws InvalidFlashCardException if any seed card has an empty prompt or answer
     */
    private Deck fillStubDeck() throws InvalidFlashCardException {
        Deck deck = new Deck("Biology");

        try {
            deck.addCard(new FlashCard("What organelle is known as the powerhouse of the cell?", "Mitochondria"));
            deck.addCard(new FlashCard("Which organelle is responsible for synthesizing proteins?", "Ribosome"));
            deck.addCard(new FlashCard("What organelle contains digestive enzymes to break down waste?", "Lysosome"));
            deck.addCard(new FlashCard("Which organelle modifies, sorts, and packages proteins for secretion?", "Golgi apparatus"));
            deck.addCard(new FlashCard("What rigid layer outside the plasma membrane provides structure to plant cells?", "Cell wall"));
            deck.addCard(new FlashCard("Where does photosynthesis take place inside plant cells?", "Chloroplast"));
        } catch (EmptyAnswerException | EmptyPromptException EAE) {
            throw new InvalidFlashCardException();
        }
        return deck;
    }
    public Deck load() {
        return stubDecks.isEmpty() ? null : stubDecks.get(0);
    }

    @Override
    public List<Deck> loadDecks() {
        return stubDecks;
    }
}
