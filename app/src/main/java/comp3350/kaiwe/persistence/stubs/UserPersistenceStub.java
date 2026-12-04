package comp3350.kaiwe.persistence.stubs;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;

public class UserPersistenceStub implements IUserPersistence{
    Map<String, User> stubUsers;

    public UserPersistenceStub() {
        this.stubUsers = new HashMap<>();
        createStubUsers();
    }
    private void createStubUsers() {
        User admin = new User("admin", "admin");
        IDeckPersistence deckPersistenceStub;
        deckPersistenceStub = new DeckPersistenceStub();

        List<Deck> allDecks = null;
        try {
            allDecks = deckPersistenceStub.getDecksForUser("admin");
        } catch (EmptyPromptException | EmptyAnswerException e) {
            throw new RuntimeException(e);
        }

        for(int i = 0; i < allDecks.size(); i++) {
            admin.addDeck(allDecks.get(i));
        }
        admin.setLastSelectedDeck(allDecks.get(0));

        stubUsers.put(admin.getUsername(), admin);
    }

    @Override
    public void saveUser(User user) {
        if (user != null && user.getUsername() != null) {
            stubUsers.put(user.getUsername().toLowerCase(), user);
        }
    }

    @Override
    public void updateSelectedDeck(int deckId, String username) {
        User user = stubUsers.get(username.toLowerCase());
        if (user != null && (user.getLastSelectedDeck() == null || user.getLastSelectedDeck().getID() != deckId)) {
            Set<Deck> decks = user.getDecks();
            for (Deck deck : decks) {
                if (deck.getID() == deckId) {
                    user.setLastSelectedDeck(deck);
                }
            }
        }
    }

    @Override
    public int getLastSelectedDeckId(String username) {
        User user = stubUsers.get(username.toLowerCase());
        if (user != null) {
            return user.getLastSelectedDeck().getID();
        }
        return -1;
    }

    @Override
    public void updatePassword(String username, String newPassword) {
        User user = stubUsers.get(username.toLowerCase());
        if (user != null) {
            user.setPassword(newPassword);
        }
    }

    @Override
    public User getOneUser(String username) {

        User user = null;

        if (username != null) {
            user = stubUsers.get(username.toLowerCase());
        }

        return user;
    }

    @Override
    public void updateUserStreak(User user) {
        if (user != null && user.getUsername() != null) {
            stubUsers.put(user.getUsername().toLowerCase(), user);
        }
    }
}
