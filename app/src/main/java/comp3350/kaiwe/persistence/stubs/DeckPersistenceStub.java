package comp3350.kaiwe.persistence.stubs;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;
import comp3350.kaiwe.persistence.sqlite.FlashCardPersistenceSQLite;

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
    public DeckPersistenceStub() {
        Deck deck = new Deck(1, "Biology");
        IFlashCardPersistence flashCards= new FlashCardPersistenceStub();

        List<FlashCard> cards = null;
        try {
            cards = flashCards.getCardsFromDeck(1);
        } catch (EmptyPromptException | EmptyAnswerException e) {
            throw new RuntimeException(e);
        }
        for(int i = 0; i < cards.size(); i++) {
            deck.addCard(cards.get(i));
        }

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
