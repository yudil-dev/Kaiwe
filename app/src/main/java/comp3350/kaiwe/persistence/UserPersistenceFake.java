package comp3350.kaiwe.persistence;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.exceptions.InvalidDeckException;

public class UserPersistenceFake implements IUserPersistence{
    Map<String, User> stubUsers;

    public UserPersistenceFake() throws InvalidDeckException{
        this.stubUsers = new HashMap<>();
        createStubUsers();
    }
    private void createStubUsers() throws InvalidDeckException{
        User admin = new User("admin", "admin");
        IDeckPersistence deckPersistenceStub;
        deckPersistenceStub = new DeckPersistenceStub();
        admin.addDeck(deckPersistenceStub.load());
        admin.setCurrDeck(deckPersistenceStub.load());
        stubUsers.put("default", new User("default", "default"));

        stubUsers.put(admin.getUsername(), admin);
    }

    @Override
    public void saveUser(User user) {
        if (user != null && user.getUsername() != null) {
            stubUsers.put(user.getUsername().toLowerCase(), user);
        }
    }

    @Override
    public User getByUsername(String username) {

        User user = null;

        if (username != null) {
            user = stubUsers.get(username.toLowerCase());
        }

        return user;
    }
}
