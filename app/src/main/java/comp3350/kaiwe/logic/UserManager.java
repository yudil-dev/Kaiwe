package comp3350.kaiwe.logic;

import java.util.Set;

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
        user.getDecks().add(deck);
    }

    public boolean hasDeck(Deck deck) {
        return user.getDecks().contains(deck);
    }

    public void removeDeck(Deck deck) {
        user.getDecks().remove(deck);
    }
}
