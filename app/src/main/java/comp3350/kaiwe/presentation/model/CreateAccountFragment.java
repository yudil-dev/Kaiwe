package comp3350.kaiwe.presentation.model;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.presentation.controller.CreateAccountController;

/**
 * CreateAccountFragment
 * Responsible for the current state of the view of  account creation
 */
public class CreateAccountFragment extends Fragment {

    private CreateAccountController createAccountController;
    private Button buttonLogin;
    private Button buttonCreateAccount;
    private AppManager appManager;
    private EditText editTextUsername;
    private EditText editTextPassword;

    public CreateAccountFragment(){
        super(R.layout.fragment_create_account);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // set instance vars
        this.appManager = (AppManager) requireContext().getApplicationContext();
        // These ids are named 2 because the first ones seen are on the login page
        this.buttonLogin = view.findViewById(R.id.buttonLogin2);
        this.buttonCreateAccount = view.findViewById(R.id.buttonCreateAccount2);
        this.editTextUsername = view.findViewById(R.id.editTextUsername2);
        this.editTextPassword = view.findViewById(R.id.editTextPassword2);

        this.createAccountController = new CreateAccountController(appManager.getAccountManager(), this);
    }

    public Button getButtonLogin() {
        return buttonLogin;
    }

    public Button getButtonCreateAccount() {
        return buttonCreateAccount;
    }

    public EditText getEditTextUsername() {
        return editTextUsername;
    }

    public EditText getEditTextPassword() {
        return editTextPassword;
    }

    /**
     * Transfer to Login Screen
     */
    public void switchToLogin() {
        this.editTextUsername.setText("");
        this.editTextPassword.setText("");
        ((AccountLoginActivity) requireActivity()).switchToLogin();
    }

    /**
     * Shows the user the relevant issue to be addressed.
     * @param message to be shown to the user
     */
    public void showMessage(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }
}