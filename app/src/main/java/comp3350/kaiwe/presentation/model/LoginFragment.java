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
import comp3350.kaiwe.presentation.controller.LoginController;


/**
 * LoginFragment
 * Responsible for the current state of the view of user login
 */
public class LoginFragment extends Fragment {

    private LoginController loginController;
    private Button buttonLogin;
    private Button buttonCreateAccount;
    private AppManager appManager;
    private EditText editTextUsername;
    private EditText editTextPassword;


    public LoginFragment(){
        super(R.layout.fragment_login);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // set instance vars
        this.appManager = (AppManager) requireContext().getApplicationContext();
        this.buttonLogin = view.findViewById(R.id.buttonLogin);
        this.buttonCreateAccount = view.findViewById(R.id.buttonCreateAccount);
        this.editTextUsername = view.findViewById(R.id.editTextUsername);
        this.editTextPassword = view.findViewById(R.id.editTextPassword);
        this.loginController = new LoginController(appManager.getLoginManager(), this);
    }

    public Button getButtonCreateAccount() {
        return buttonCreateAccount;
    }

    public Button getButtonLogin() {
        return buttonLogin;
    }

    public EditText getEditTextUsername() {
        return editTextUsername;
    }

    public EditText getEditTextPassword() {
        return editTextPassword;
    }


    /**
     * Transfer to Create Account Screen
     */
    public void switchToCreateAccount() {
        this.editTextUsername.setText("");
        this.editTextPassword.setText("");
        ((AccountLoginActivity) requireActivity()).switchToCreateAccount();
    }

    /**
     * Transfers to the kaiwe home screen(practice tab)
     */
    public void switchToApp() {
        ((AccountLoginActivity) requireActivity()).switchToApp();
    }

    /**
     * Shows the user the relevant issue to be addressed.
     * @param message to be shown to the user
     */
    public void showMessage(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }
}
