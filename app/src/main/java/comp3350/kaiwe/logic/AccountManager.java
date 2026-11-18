package comp3350.kaiwe.logic;

import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;
import comp3350.kaiwe.logic.exceptions.UsernameInUseException;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.IUserPersistence;
import comp3350.kaiwe.presentation.CreateAccountController;

public class AccountManager {
    IUserPersistence persistence;
    CreateAccountController createAccountController;

    public AccountManager(IUserPersistence persistence) {
        this.persistence = persistence;
    }

    /**
     * @param createAccountController a Controller for the Create Account  display
     */
    public void setCreateAccountController(CreateAccountController createAccountController) {
        this.createAccountController = createAccountController;
    }

    public User createAccount(String username, String password)
            throws EmptyFieldsException, UsernameInUseException {

        if (
                username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty()
        )
        {
            throw new EmptyFieldsException();
        }

        username = username.toLowerCase();

        if (persistence.getByUsername(username) != null) {
            throw new UsernameInUseException();
        }

        User createdUser = new User(username, password);

        persistence.saveUser(createdUser);

        return createdUser;
    }
}
