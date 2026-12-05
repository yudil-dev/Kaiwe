package comp3350.kaiwe.presentation.model;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;


/**
 * AccountManagementFragment
 * Responsible for the current state of the view of account management
 */
public class AccountManagementFragment extends Fragment {

    private Button buttonLogout;
    private Button buttonUpdateAccountDetails;
    private AppManager appManager;
    private EditText editTextCurrentPassword;
    private EditText editTextNewPassword;
    private EditText editTextConfirmNewPassword;

    public AccountManagementFragment(){super(R.layout.fragment_account_management);}

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // set instance vars
        this.appManager = (AppManager) requireContext().getApplicationContext();
        this.buttonLogout = view.findViewById(R.id.buttonLogout);
        this.buttonUpdateAccountDetails = view.findViewById(R.id.buttonUpdateAccountDetails);
        this.editTextCurrentPassword = view.findViewById(R.id.editTextCurrentPassword);
        this.editTextNewPassword = view.findViewById(R.id.editTextNewPassword);
        this.editTextConfirmNewPassword = view.findViewById(R.id.editTextConfirmNewPassword);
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
}
