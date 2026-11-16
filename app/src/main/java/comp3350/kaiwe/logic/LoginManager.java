package comp3350.kaiwe.logic;

import comp3350.kaiwe.logic.exceptions.InvalidCredentialsException;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.IUserPersistence;

public class LoginManager {

    User user;
    IUserPersistence persistence;

    public LoginManager(IUserPersistence persistence) {
        this.persistence = persistence;
        this.user = null;
    }

    public void loginUser(String username, String password) throws
            InvalidCredentialsException{

        if (
                username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty()
        )
        {
            throw new InvalidCredentialsException();
        }

        User foundUser = persistence.getByUsername(username.trim().toLowerCase());

        if (
                foundUser == null ||
                !password.equals(foundUser.getPassword())
        )
        {
            throw new InvalidCredentialsException();
        }

        this.user = foundUser;
    }

    public User getUser() {
        return user;
    }
}
