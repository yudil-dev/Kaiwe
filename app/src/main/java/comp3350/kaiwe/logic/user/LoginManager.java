package comp3350.kaiwe.logic.user;

import comp3350.kaiwe.logic.StreakTracker;
import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;
import comp3350.kaiwe.logic.exceptions.InvalidCredentialsException;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;

/**
 * LoginManager
 * Looks after logging in and out a user
 */

public class LoginManager {

    private User user;
    IUserPersistence persistence;

    public LoginManager(IUserPersistence persistence) {
        this.persistence = persistence;
        this.user = null;
    }

    /**
     *
     * @param username given username
     * @param password given password
     * @throws InvalidCredentialsException if no account match is found
     * @throws EmptyFieldsException if nothing was provided
     * @throws EmptyPromptException if flash card prompt loading doesn't work
     * @throws EmptyAnswerException if flash card answer loading doesn't work
     */
    public void loginUser(String username, String password) throws
            InvalidCredentialsException, EmptyFieldsException, EmptyPromptException, EmptyAnswerException {

        // Validate user information
        AccountAttributeHelper.verifyAccountAttributeValidity(username);
        AccountAttributeHelper.verifyAccountAttributeValidity(password);

        User foundUser = persistence.getOneUser(username.trim().toLowerCase());

        if (foundUser == null || !password.equals(foundUser.getPassword())) {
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
