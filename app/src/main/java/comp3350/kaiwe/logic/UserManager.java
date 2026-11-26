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
        int selectedId = userPersistence.getLastSelectedDeckIndex(user.getUsername());
        Set<Deck> decks = user.getDecks();

        // Ensure the selected deck is that last deck selected
        for (Deck deck : decks) {
            if (deck.getID() == selectedId) {
                user.setCurrDeck(deck);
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

    public Deck getCurrDeck() {
        return user.getCurrDeck();
    }

    public void setCurrDeck(Deck deck) throws DeckNotInUserException{
        if (!user.containsDeck(deck)) {
            throw new DeckNotInUserException();
        }
        user.setCurrDeck(deck);
        userPersistence.updateSelectedDeck(deck.getID(), user.getUsername());
    }

    public ArrayList<Deck> getDecks() {
        return new ArrayList<>(this.user.getDecks());
    }
}
