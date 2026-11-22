package comp3350.kaiwe.logic;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;

/**
 * Logic for manipulating decks.
 */
public class DeckWriter {

    private final User user;
    private IDeckPersistence persistence;

    public DeckWriter(final User user, IDeckPersistence persistence) {
        this.user = user;
        this.persistence = persistence;
    }

    /**
     * Adds a card to deck
     * Note: Empty deck name is not possible under standard operation.
     * @param name Name of the deck.
     */
    public Deck addDeck(String name) {
        Deck newDeck = new Deck(-1, name);
        newDeck.setID(persistence.saveDeck(user, newDeck));
        user.addDeck(newDeck);

        return newDeck;
    }
}
