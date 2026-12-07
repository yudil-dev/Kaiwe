package comp3350.kaiwe.persistence.stubs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;

/**
 * In-memory stub implementation of {@link IDeckPersistence} providing sample seed data
 * for testing and demonstration purposes without requiring a database connection.
 */
public class DeckPersistenceStub implements IDeckPersistence {

    Map<String, List<Deck>> stubDecks;
    private static int nextID = 2;
    private IFlashCardPersistence flashCardPersistence;

    /**
     * Initializes the persistence stub and populates it with a default "Biology" deck.
     *
     */
    public DeckPersistenceStub(IFlashCardPersistence flashCardPersistence) throws EmptyPromptException, EmptyAnswerException {
        stubDecks = new HashMap<>();
        this.flashCardPersistence = flashCardPersistence;
        createDefaultDeck(flashCardPersistence);
    }

    private void createDefaultDeck(IFlashCardPersistence flashCardPersistence) {
        Deck deck = new Deck(1, "Biology");
        this.stubDecks.put("admin", new ArrayList<>(){ { add(deck);}});
        List<FlashCard> cards = flashCardPersistence.getCardsFromDeck(deck.getID());
        for(int i = 0; i < cards.size(); i++) {
            deck.addCard(cards.get(i));
        }
    }

    public List<Deck> getDecksForUser(String username) {
        return stubDecks.get(username);
    }

    public int saveDeck(User currUser, Deck deck) {
        System.out.println("Deck successfully saved!");
        deck.setID(nextID++);
        List<Deck> decks = stubDecks.get(currUser.getUsername());
        if (decks != null) {
            decks.add(deck);
        }
        return deck.getID();
    }

    @Override
    public void updateDeck(Deck deck) {
        for (List<Deck> decks : this.stubDecks.values()) {
            for (Deck d : decks) {
                if (d.getID() == deck.getID()) {
                    decks.remove(d);
                    decks.add(deck);
                }
            }
        }
    }

    @Override
    public void deleteDeck(Deck deck) {
        for (FlashCard fc : deck.getCards()) {
            this.flashCardPersistence.deleteFlashCard(fc);
        }
        for (List<Deck> decks : this.stubDecks.values()) {
            for (Deck d : decks) {
                if (d.getID() == deck.getID()) {
                    decks.remove(d);
                }
            }
        }
    }
}
