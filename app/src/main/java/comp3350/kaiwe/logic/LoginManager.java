package comp3350.kaiwe.logic;

import comp3350.kaiwe.logic.exceptions.UserNotFoundException;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.IUserPersistence;

public class LoginManager {

    User user;
    IUserPersistence persistence;

    LoginManager(IUserPersistence persistence) {
        this.persistence = persistence;
        this.user = null;
    }

    public void loginUser(String username, String password) throws UserNotFoundException{

        if (persistence.getByUsername(username) == null) {
            throw new UserNotFoundException();
        }

        this.user = persistence.getByUsername(username);
    }

    public User getUser() {
        return user;
    }
}
