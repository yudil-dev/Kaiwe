package comp3350.kaiwe.presentation.model;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.presentation.ErrorMessageHelper;
import comp3350.kaiwe.R;
import comp3350.kaiwe.logic.user.UserManager;
import comp3350.kaiwe.presentation.controller.AccountManagementController;

/**
 * AccountManagementFragment
 * Responsible for the current state of the view of account management
 */

public class AccountManagementFragment extends Fragment {

    private Button buttonLogout;
    private Button buttonUpdateAccountDetails;
    private EditText editTextCurrentPassword;
    private EditText editTextNewPassword;
    private EditText editTextConfirmNewPassword;

    public AccountManagementFragment(){super(R.layout.fragment_account_management);}

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // set instance vars
        this.buttonLogout = view.findViewById(R.id.buttonLogout);
        this.buttonUpdateAccountDetails = view.findViewById(R.id.buttonUpdateAccountDetails);
        this.editTextCurrentPassword = view.findViewById(R.id.editTextCurrentPassword);
        this.editTextNewPassword = view.findViewById(R.id.editTextNewPassword);
        this.editTextConfirmNewPassword = view.findViewById(R.id.editTextConfirmNewPassword);

        // Set up controller
        AppManager appManager = (AppManager) requireContext().getApplicationContext();
        try {
            UserManager um = appManager.getSessionManager().getUserManager();
            new AccountManagementController(appManager.getLoginManager(), um, this);

            TextView usernameText =  view.findViewById(R.id.textViewCurrentUsername);
            usernameText.setText(um.getUsername());
        } catch (UserNotLoggedInException e) {
            ErrorMessageHelper.displayError(requireContext(), "No User Logged In!");
        }
    }

    public Button getButtonLogout() {
        return buttonLogout;
    }

    public Button getButtonUpdateAccountDetails() {
        return buttonUpdateAccountDetails;
    }

    public EditText getEditTextCurrentPassword() {
        return editTextCurrentPassword;
    }

    public EditText getEditTextConfirmNewPassword() {
        return editTextConfirmNewPassword;
    }

    public EditText getEditTextNewPassword() {
        return editTextNewPassword;
    }

    public MainActivity getMainActivity() {
        return (MainActivity) requireActivity();
    }

    /**
     * Shows the user the relevant issue to be addressed.
     * @param message to be shown to the user
     */
    public void showMessage(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }

    /*
    Reset all fields relating to passwords
     */
    public void clearPasswordFields() {
        this.editTextConfirmNewPassword.setText("");
        this.editTextCurrentPassword.setText("");
        this.editTextNewPassword.setText("");
    }
}