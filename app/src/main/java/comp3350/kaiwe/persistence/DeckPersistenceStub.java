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

    Deck stubDeck;

    /**
     * Initializes the persistence stub and populates it with a default "Biology" deck.
     *
     * @throws InvalidDeckException if an invalid flashcard causes deck initialization to fail
     */
    public DeckPersistenceStub() throws InvalidDeckException {
        stubDeck = new Deck("Biology");
        try {
            fillStubDeck(getStubFlashCards());
        } catch (InvalidFlashCardException e) {
            throw new InvalidDeckException();
        }
    }

    /**
     * Appends a collection of flashcards into the in-memory stub deck.
     *
     * @param flashCards the list of flashcards to add
     */
    private void fillStubDeck(List<FlashCard> flashCards) {
        for (FlashCard flashCard : flashCards) {
            stubDeck.addCard(flashCard);
        }
    }

    /**
     * Constructs and returns hardcoded biology flashcard seed data.
     *
     * @return a list of populated {@link FlashCard} objects
     * @throws InvalidFlashCardException if any seed card has an empty prompt or answer
     */
    private List<FlashCard> getStubFlashCards() throws InvalidFlashCardException {
        ArrayList<FlashCard> flashCards = new ArrayList<>();

        try {
            flashCards.add(new FlashCard("What organelle is known as the powerhouse of the cell?", "Mitochondria"));
            flashCards.add(new FlashCard("Which organelle is responsible for synthesizing proteins?", "Ribosome"));
            flashCards.add(new FlashCard("What organelle contains digestive enzymes to break down waste?", "Lysosome"));
            flashCards.add(new FlashCard("Which organelle modifies, sorts, and packages proteins for secretion?", "Golgi apparatus"));
            flashCards.add(new FlashCard("What rigid layer outside the plasma membrane provides structure to plant cells?", "Cell wall"));
            flashCards.add(new FlashCard("Where does photosynthesis take place inside plant cells?", "Chloroplast"));
        } catch (EmptyAnswerException | EmptyPromptException EAE) {
            throw new InvalidFlashCardException();
        }
        return flashCards;
    }
    public Deck load() {
        return stubDeck;
    }
    public void save() {}
}
