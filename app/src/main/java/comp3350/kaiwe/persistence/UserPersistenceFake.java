package comp3350.kaiwe.persistence;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import comp3350.kaiwe.objects.User;

public class UserPersistenceFake implements IUserPersistence{
    Map<String, User> stubUsers;

    public UserPersistenceFake() {
        this.stubUsers = new HashMap<>();
        createStubUsers();
    }
    private void createStubUsers() {
        stubUsers.put("default", new User("default", "default"));
        stubUsers.put("admin", new User("admin", "admin"));
    }

    @Override
    public void saveUser(User user) {
        if (user != null && user.getUsername() != null) {
            stubUsers.put(user.getUsername().toLowerCase(), user);
        }
    }

    @Override
    public Collection<User> getAll() {
        return stubUsers.values();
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
