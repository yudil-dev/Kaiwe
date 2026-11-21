package comp3350.kaiwe.logic;

import comp3350.kaiwe.logic.exceptions.DeckNotInUserException;
import comp3350.kaiwe.logic.exceptions.NullDeckException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;

public class UserManager {

    User user;
    public UserManager(User user) {
        this.user = user;
    }

    public void addDeck(Deck deck) throws NullDeckException{
        if (deck == null) {
            throw new NullDeckException();
        }
        user.addDeck(deck);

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
    }
}
