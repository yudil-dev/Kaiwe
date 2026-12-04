package comp3350.kaiwe.logic;

import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;
import comp3350.kaiwe.logic.exceptions.InvalidCredentialsException;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;

public class LoginManager {

    private User user;
    IUserPersistence persistence;

    public LoginManager(IUserPersistence persistence) {
        this.persistence = persistence;
        this.user = null;
    }

    public void loginUser(String username, String password) throws
            InvalidCredentialsException, EmptyFieldsException, EmptyPromptException, EmptyAnswerException {

        if (
                username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty()
        )
        {
            throw new EmptyFieldsException();
        }

        User foundUser = persistence.getOneUser(username.trim().toLowerCase());

        if (
                foundUser == null ||
                !password.equals(foundUser.getPassword())
        )
        {
            throw new InvalidCredentialsException();
        }

        this.user = foundUser;

        // check + update streak on successful login
        UserManager userManager = new UserManager(foundUser, persistence);
        StreakTracker streakTracker = new StreakTracker(userManager);
        streakTracker.checkStreak();
    }

    public User getUser() {
        return user;
    }

    public void logout() {
        this.user = null;
    }
}
