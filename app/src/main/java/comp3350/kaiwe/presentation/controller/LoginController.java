package comp3350.kaiwe.presentation.controller;


import android.view.View;
import android.widget.Button;

import comp3350.kaiwe.logic.user.LoginManager;
import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;
import comp3350.kaiwe.logic.exceptions.InvalidCredentialsException;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.presentation.model.LoginFragment;

/**
 * LoginController class
 * Responsible for communicating between a model and a manager
 * regarding user Login
 */
public class LoginController {
    private final LoginManager loginManager;
    private final LoginFragment loginFragment;

    public LoginController(LoginManager loginManager, LoginFragment loginFragment){
        this.loginManager = loginManager;
        this.loginFragment = loginFragment;
        setUpListeners();
    }

    // Connect all listeners to appropriate responsibilities
    public void setUpListeners(){
        Button loginButton = loginFragment.getButtonLogin();

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    loginManager.loginUser(loginFragment.getEditTextUsername().getText().toString(), loginFragment.getEditTextPassword().getText().toString());
                    loginFragment.showMessage("Login successful");
                    loginFragment.switchToApp();
                } catch (InvalidCredentialsException e) {
                    //Sends error messages to display to user
                    loginFragment.showMessage("Invalid Credentials! Try again");
                } catch (EmptyFieldsException e) {
                    loginFragment.showMessage("Username or password cannot be empty!");
                } catch (EmptyPromptException | EmptyAnswerException e) {
                    loginFragment.showMessage("An unexpected error occurred while logging in.");
                }
            }
        });


        Button createAccountButton = loginFragment.getButtonCreateAccount();

        createAccountButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
                switchToCreateAccount();
            }
        });
    }

    public void switchToCreateAccount(){
        this.loginFragment.switchToCreateAccount();
    }
}
