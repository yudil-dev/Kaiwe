package comp3350.kaiwe.logic.deck;

import comp3350.kaiwe.logic.exceptions.EmptyDeckNameException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;

/**
 * Logic for manipulating decks.
 */
public class DeckWriter {

    private final User user;
    private IDeckPersistence persistence;
    private IUserPersistence userPersistence;

    public DeckWriter(final User user, IDeckPersistence persistence, IUserPersistence userPersistence) {
        this.user = user;
        this.persistence = persistence;
        this.userPersistence = userPersistence;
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

    /**
     * Renames a deck and persists the change.
     * @param deck Deck to rename.
     * @param name New name of the deck.
     * @throws EmptyDeckNameException if the name is null or blank.
     */
    public void renameDeck(Deck deck, String name) throws EmptyDeckNameException {
        if (name == null || name.trim().isEmpty()) {
            throw new EmptyDeckNameException();
        }
        deck.setName(name.trim());
        persistence.updateDeck(deck);
    }

    /**
     * Deletes a deck from the user and the database. If it was the user's last selected deck,
     * the selection moves to a remaining deck; otherwise the selection is left alone.
     * @param deck Deck to delete.
     */
    public void deleteDeck(Deck deck) {
        user.removeDeck(deck);

        if (deck.equals(user.getLastSelectedDeck())) {
            Deck replacement = user.getDecks().isEmpty() ? null : user.getDecks().iterator().next();
            user.setLastSelectedDeck(replacement);
            if (replacement != null) {
                // Save the new selection before the old deck's row goes away, so the
                // stored selection never points at a deleted deck
                userPersistence.updateSelectedDeck(replacement.getID(), user.getUsername());
            }
        }

        persistence.deleteDeck(deck);
    }
}