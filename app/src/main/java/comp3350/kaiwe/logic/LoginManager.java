package comp3350.kaiwe.logic;

import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;
import comp3350.kaiwe.logic.exceptions.InvalidCredentialsException;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;
import comp3350.kaiwe.presentation.controller.LoginController;

public class LoginManager {

    User user;
    IUserPersistence persistence;
    LoginController loginController;

    public LoginManager(IUserPersistence persistence) {
        this.persistence = persistence;
        this.user = null;
    }

    /**
     * @param loginController a Controller for the login display
     */
    public void setLoginController(LoginController loginController){
        this.loginController = loginController;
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
    }

    public User getUser() {
        return user;
    }
}
