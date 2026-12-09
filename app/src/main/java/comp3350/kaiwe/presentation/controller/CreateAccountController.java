package comp3350.kaiwe.presentation.controller;

import android.view.View;
import android.widget.Button;

import comp3350.kaiwe.logic.user.AccountManager;
import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;
import comp3350.kaiwe.logic.exceptions.UsernameInUseException;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.presentation.model.CreateAccountFragment;

/**
 * CreateAccountController class
 * Responsible for communicating between a model and a manager
 * regarding account creation
 */
public class CreateAccountController {
    private final AccountManager accountManager;
    private final CreateAccountFragment createAccountFragment;

    public CreateAccountController(AccountManager accountManager, CreateAccountFragment createAccountFragment){
        this.accountManager = accountManager;
        this.createAccountFragment = createAccountFragment;
        setUpListeners();
    }

    // Connect all listeners to appropriate responsibilities
    public void setUpListeners(){
        Button createAccountButton = createAccountFragment.getButtonCreateAccount();

        createAccountButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
                try{
                    accountManager.createAccount(createAccountFragment.getEditTextUsername().getText().toString(), createAccountFragment.getEditTextPassword().getText().toString());
                    createAccountFragment.showMessage("Account created successfully");
                    switchToLogin();
                } catch (UsernameInUseException e) {
                    //Sends error messages to display to user
                    createAccountFragment.showMessage("Username already in use!");
                } catch (EmptyFieldsException e) {
                    createAccountFragment.showMessage("Username or password cannot be empty!");
                } catch (EmptyPromptException | EmptyAnswerException e) {
                    // Empty cards should not be persisted; There's been a fatal error.
                    createAccountFragment.showMessage("Unexpected error while making account.");
                }
            }
        });

        Button loginButton = createAccountFragment.getButtonLogin();

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
                switchToLogin();
            }
        });
    }

    public void switchToLogin(){
        this.createAccountFragment.switchToLogin();
    }
}
