package comp3350.kaiwe.presentation;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import comp3350.kaiwe.R;

public class AccountLoginActivity extends AppCompatActivity {
    private Fragment loginFragment;
    private Fragment createAccountFragment;
    private Fragment activeFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_account_login);

        this.loginFragment = new LoginFragment();
        this.createAccountFragment = new CreateAccountFragment();

        getSupportFragmentManager()
                .beginTransaction()
                .add(R.id.account_login_container,
                        this.createAccountFragment, "createAccount")
                .hide(createAccountFragment)
                .add(R.id.account_login_container,
                        this.loginFragment, "login")
                .commit();

        activeFragment = this.loginFragment;

    }

    //Toggles to create Account
    public void switchToCreateAccount(){
        getSupportFragmentManager()
                .beginTransaction()
                .hide(activeFragment)
                .show(this.createAccountFragment)
                .commit();
        this.activeFragment = this.createAccountFragment;
    }

    //Toggles to Login
    public void switchToLogin(){
        getSupportFragmentManager()
                .beginTransaction()
                .hide(activeFragment)
                .show(this.loginFragment)
                .commit();
        this.activeFragment = this.loginFragment;
    }

    public void switchToApp() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}
