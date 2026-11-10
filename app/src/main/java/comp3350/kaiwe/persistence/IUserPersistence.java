package comp3350.kaiwe.persistence;

import java.util.Collection;

import comp3350.kaiwe.objects.User;

public interface IUserPersistence {
    public void saveUser(User user);
    public User getByUsername(String username);
}
