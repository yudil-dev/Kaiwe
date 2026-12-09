package comp3350.kaiwe.presentation.controller;

import android.widget.Button;

import comp3350.kaiwe.logic.user.LoginManager;
import comp3350.kaiwe.logic.user.UserManager;
import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;
import comp3350.kaiwe.logic.exceptions.PasswordMismatchException;
import comp3350.kaiwe.logic.exceptions.PasswordsConfirmationDifferException;
import comp3350.kaiwe.logic.exceptions.ReusedPasswordException;
import comp3350.kaiwe.presentation.model.AccountManagementFragment;
import comp3350.kaiwe.presentation.model.MainActivity;

/**
 * AccountManagementController
 * A controller that looks after communication between the UI and related logic classes
 */

public class AccountManagementController {

    private LoginManager loginManager;
    private UserManager userManager;
    private AccountManagementFragment accountManagementFragment;

    public AccountManagementController(LoginManager loginManager, UserManager userManager, AccountManagementFragment accountManagementFragment) {
        this.loginManager = loginManager;
        this.userManager = userManager;
        this.accountManagementFragment = accountManagementFragment;
        setUpListeners();
    }

    public void setUpListeners() {

        Button logoutButton = this.accountManagementFragment.getButtonLogout();
        Button changePasswordButton = this.accountManagementFragment.getButtonUpdateAccountDetails();

        logoutButton.setOnClickListener(l -> logout(accountManagementFragment.getMainActivity()));
        changePasswordButton.setOnClickListener(l -> changePassword());
    }

    // Logout the current user
    public void logout(MainActivity activity) {
        this.loginManager.logout();
        activity.transferToLogin();
    }

    /**
     * Passes responsibility for password changing to a logic class, and alerts the model
     * of any validity issues
     */
    public void changePassword() {
        try {
            this.userManager.updatePassword(this.accountManagementFragment.getEditTextCurrentPassword().getText().toString()
                    , this.accountManagementFragment.getEditTextNewPassword().getText().toString()
                    , this.accountManagementFragment.getEditTextConfirmNewPassword().getText().toString());

            this.accountManagementFragment.clearPasswordFields();
            this.accountManagementFragment.showMessage("Account password updated!");
        } catch (PasswordMismatchException e) {
            this.accountManagementFragment.showMessage("Current password input does not match account password");
        } catch (EmptyFieldsException e) {
            this.accountManagementFragment.showMessage("Account password cannot be blank or empty");
        } catch (ReusedPasswordException e) {
            this.accountManagementFragment.showMessage("New account password cannot be the same as the old password");
        } catch (PasswordsConfirmationDifferException e) {
            this.accountManagementFragment.showMessage("New password does not match the password confirmation");
        }
    }
}
