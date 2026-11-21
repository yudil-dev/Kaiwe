package comp3350.kaiwe.persistence;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.exceptions.InvalidDeckException;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;
import comp3350.kaiwe.persistence.stubs.DeckPersistenceStub;

public class UserPersistenceFake implements IUserPersistence{
    Map<String, User> stubUsers;

    public UserPersistenceFake() throws InvalidDeckException, EmptyPromptException, EmptyAnswerException {
        this.stubUsers = new HashMap<>();
        createStubUsers();
    }
    private void createStubUsers() throws InvalidDeckException, EmptyPromptException, EmptyAnswerException {
        User admin = new User("admin", "admin");
        IDeckPersistence deckPersistenceStub;
        deckPersistenceStub = new DeckPersistenceStub();

        List<Deck> allDecks = deckPersistenceStub.getDecksForUser("admin");

        for(int i = 0; i < allDecks.size(); i++) {
            admin.addDeck(allDecks.get(i));
        }
        admin.setCurrDeck(allDecks.get(0));

        stubUsers.put(admin.getUsername(), admin);
    }

    @Override
    public void saveUser(User user) {
        if (user != null && user.getUsername() != null) {
            stubUsers.put(user.getUsername().toLowerCase(), user);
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
}
