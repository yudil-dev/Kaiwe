package comp3350.kaiwe.logic;

import java.util.ArrayList;
import java.util.Set;

import comp3350.kaiwe.logic.exceptions.DeckNotInUserException;
import comp3350.kaiwe.logic.exceptions.NullDeckException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;

public class UserManager {

    User user;
    IUserPersistence userPersistence;
    public UserManager(User user, IUserPersistence userPersistence) {
        this.user = user;
        this.userPersistence = userPersistence;
        int selectedId = userPersistence.getLastSelectedDeckIndex(user.getUsername());
        Set<Deck> decks = user.getDecks();

        // Ensure the selected deck is that last deck selected
        for (Deck deck : decks) {
            if (deck.getID() == selectedId) {
                user.setLastSelectedDeck(deck);
            }
        }
    }

    public void addDeck(Deck deck) throws NullDeckException{
        if (deck == null) {
            throw new NullDeckException();
        }
        user.addDeck(deck);

    }

    public String getUsername() {
        return this.user.getUsername();
    }

    public boolean hasDeck(Deck deck) {
        return user.containsDeck(deck);
    }

    public void removeDeck(Deck deck) {
        user.removeDeck(deck);
    }

    public Deck getCurrSelectedDeck() {
        return user.getLastSelectedDeck();
    }

    public Deck getCurrManagedDeck() {
        return user.getCurrManageDeckSelected();
    }

    public void setCurrManagedDeck(Deck deck) throws DeckNotInUserException {
        if (!user.containsDeck(deck)) {
            throw new DeckNotInUserException();
        }
        user.setCurrManageDeckSelected(deck);
    }

    public void setCurrSelectedDeck(Deck deck) throws DeckNotInUserException {
        if (!user.containsDeck(deck)) {
            throw new DeckNotInUserException();
        }
        user.setLastSelectedDeck(deck);
        userPersistence.updateSelectedDeck(deck.getID(), user.getUsername());
    }

    public ArrayList<Deck> getDecks() {
        return new ArrayList<>(this.user.getDecks());
    }
}
