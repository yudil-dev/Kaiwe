package comp3350.kaiwe.persistence.stubs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;

/**
 * In-memory stub implementation of {@link IDeckPersistence} providing sample seed data
 * for testing and demonstration purposes without requiring a database connection.
 */
public class DeckPersistenceStub implements IDeckPersistence {

    Map<String, List<Deck>> stubDecks;
    private static int nextID = 1;

    /**
     * Initializes the persistence stub and populates it with a default "Biology" deck.
     *
     */
    public DeckPersistenceStub() {
        Deck deck = new Deck(nextID++, "Biology");
        FlashCardPersistenceStub flashCards= new FlashCardPersistenceStub();
        flashCards.createDefaultCards(deck.getID());

        List<FlashCard> cards = flashCards.getCardsFromDeck(deck.getID());
        for(int i = 0; i < cards.size(); i++) {
            deck.addCard(cards.get(i));
        }

        stubDecks = new HashMap<>();
        stubDecks.put("admin", new ArrayList<>(){ { add(deck);}});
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
    }

    @Override
    public void deleteDeck(Deck deck) {
    }
}
