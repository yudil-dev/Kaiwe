package comp3350.kaiwe.logic;

import java.util.Collections;
import java.util.Set;

import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.logic.exceptions.DeckNotInUserException;
import comp3350.kaiwe.logic.exceptions.UserDeckNotSelectedException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;

/**
 * Logic for the currently logged-in user's session: which deck is being managed,
 * and handing out the readers/writers that operate on it.
 */
public class SessionManager {

    private final LoginManager loginManager;
    private final IUserPersistence userPersistence;
    private final IDeckPersistence deckPersistence;
    private final IFlashCardPersistence flashCardPersistence;

    public SessionManager(LoginManager loginManager,
                          IUserPersistence userPersistence,
                          IDeckPersistence deckPersistence,
                          IFlashCardPersistence flashCardPersistence) {
        this.loginManager = loginManager;
        this.userPersistence = userPersistence;
        this.deckPersistence = deckPersistence;
        this.flashCardPersistence = flashCardPersistence;
    }

    /**
     * Sets the given deck as the deck currently being managed.
     *
     * @param deck the deck to select
     * @throws UserNotLoggedInException if nobody is logged in
     * @throws DeckNotInUserException   if the deck is null or doesn't belong to the user
     */
    public void selectDeck(Deck deck) throws UserNotLoggedInException, DeckNotInUserException {
        new UserManager(requireUser(), userPersistence).setCurrManagedDeck(deck);
    }

    public FlashCardReader getCurrFlashCardReader()
            throws UserNotLoggedInException, UserDeckNotSelectedException {
        return new FlashCardReader(requireManagedDeck(requireUser()));
    }

    public FlashCardWriter getCurrFlashCardWriter()
            throws UserNotLoggedInException, UserDeckNotSelectedException {
        return new FlashCardWriter(requireManagedDeck(requireUser()), flashCardPersistence);
    }

    public DeckWriter getCurrDeckWriter()
            throws UserNotLoggedInException, UserDeckNotSelectedException {
        User user = requireUser();
        requireManagedDeck(user);
        return new DeckWriter(user, deckPersistence, userPersistence);
    }

    public DeckPracticeManager getDeckPracticeManager() throws UserNotLoggedInException {
        return new DeckPracticeManager(getUserManager(requireUser()), flashCardPersistence);
    }

    /** @return the logged-in user's decks, or an empty set if nobody is logged in */
    public Set<Deck> getDecks() {
        User user = loginManager.getUser();
        return user == null ? Collections.<Deck>emptySet() : user.getDecks();
    }

    /** @return the logged-in user, or null if nobody is logged in */
    public User getUser() {
        return loginManager.getUser();
    }

    public UserManager getUserManager() throws UserNotLoggedInException {
        return getUserManager(requireUser());
    }

    private UserManager getUserManager(User user) {
        return new UserManager(user, userPersistence);
    }

    private User requireUser() throws UserNotLoggedInException {
        User user = loginManager.getUser();
        if (user == null) {
            throw new UserNotLoggedInException();
        }
        return user;
    }

    private Deck requireManagedDeck(User user) throws UserDeckNotSelectedException {
        Deck deck = user.getCurrManageDeckSelected();
        if (deck == null) {
            throw new UserDeckNotSelectedException();
        }
        return deck;
    }
}
