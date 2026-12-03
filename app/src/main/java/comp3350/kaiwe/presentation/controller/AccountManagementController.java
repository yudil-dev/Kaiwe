package comp3350.kaiwe.presentation.controller;

import comp3350.kaiwe.logic.LoginManager;
import comp3350.kaiwe.logic.UserManager;
import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;
import comp3350.kaiwe.logic.exceptions.PasswordMismatchException;
import comp3350.kaiwe.logic.exceptions.ReusedPasswordException;
import comp3350.kaiwe.presentation.model.MainActivity;

/**
 * AccountManagementController
 * A controller that looks after communication between the UI and related logic classes
 */

public class AccountManagementController {

    private LoginManager loginManager;
    private UserManager userManager;

    public AccountManagementController(LoginManager loginManager, UserManager userManager) {
        this.loginManager = loginManager;
        this.userManager = userManager;
    }

    public void setUpListeners() {
        // TODO: Implement this method
    }

    public void logout(MainActivity activity) {
        this.loginManager.logout();
        activity.transferToLogin();
    }

    public void changePassword(String oldPassword, String newPassword) throws PasswordMismatchException, EmptyFieldsException, ReusedPasswordException {
        this.userManager.updatePassword(oldPassword, newPassword);
    }
}
