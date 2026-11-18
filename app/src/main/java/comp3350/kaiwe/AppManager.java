package comp3350.kaiwe;

import android.app.Application;

import comp3350.kaiwe.exceptions.InvalidAppManagerException;
import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.logic.AccountManager;
import comp3350.kaiwe.logic.DeckReader;
import comp3350.kaiwe.logic.DeckWriter;
import comp3350.kaiwe.logic.LoginManager;
import comp3350.kaiwe.logic.PomodoroTimerManager;

import comp3350.kaiwe.logic.UserManager;
import comp3350.kaiwe.logic.exceptions.InvalidCredentialsException;
import comp3350.kaiwe.persistence.IUserPersistence;
import comp3350.kaiwe.persistence.UserPersistenceFake;
import comp3350.kaiwe.persistence.exceptions.UserDeckNotSelectedException;
import comp3350.kaiwe.presentation.ITimerNotificationDisplay;
import comp3350.kaiwe.presentation.PomodoroNotificationDisplay;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.persistence.IUserPersistence;
import comp3350.kaiwe.persistence.UserPersistenceFake;
import comp3350.kaiwe.presentation.CreateAccountController;
import comp3350.kaiwe.presentation.CreateAccountFragment;
import comp3350.kaiwe.presentation.DeckDisplayFragment;
import comp3350.kaiwe.presentation.LoginController;
import comp3350.kaiwe.presentation.LoginFragment;
import comp3350.kaiwe.presentation.PomodoroTimerCreationFragment;
import comp3350.kaiwe.presentation.PomodoroTimerRunningController;
import comp3350.kaiwe.presentation.PomodoroTimerCreationController;

import comp3350.kaiwe.persistence.exceptions.InvalidDeckException;
import comp3350.kaiwe.presentation.PomodoroTimerRunningFragment;

/**
 * Global application class serving as the single point of initialization
 * and service locator for application-wide dependencies and business managers.
 */
public class AppManager extends Application {

    private IUserPersistence userPersistence;
    private LoginManager loginManager;
    private AccountManager accountManager;
    private InvalidAppManagerException initException;
    private PomodoroTimerManager pomodoroTimerManager;

    /**
     * Initializes the persistence layer and loads default application data
     * into the domain logic layer upon startup.
     */
    @Override
    public void onCreate() {
        super.onCreate();
        try {
            userPersistence = new UserPersistenceFake();
            loginManager = new LoginManager(userPersistence);
            accountManager = new AccountManager(userPersistence);


            pomodoroTimerManager = new PomodoroTimerManager();

            /*
                REMOVE THIS LATER ONCE USER LOGIN IS IMPLEMENTED
                             |
                             |
                             |
                             |
                             \/
            */

            try {
                loginManager.loginUser("admin", "admin");
            } catch (InvalidCredentialsException e){
                System.out.println("Wrong password dumbass");
            }


        } catch ( InvalidDeckException exception) {
            this.initException = new InvalidAppManagerException();
        }
    }

    /**
     * Checks whether an initialization error occurred during application startup.
     *
     * @return true if initialization failed; false otherwise
     */
    public boolean hasInitError() {
        return initException != null;
    }

    /**
     * @param pomodoroTimerRunningFragment the fragment responsible for Pomodoro timer display
     * @return the controller connected to the given model
     */
    public PomodoroTimerRunningController setPomodoroTimerActivity(PomodoroTimerRunningFragment pomodoroTimerRunningFragment) {
        ITimerNotificationDisplay timerNotificationDisplay = new PomodoroNotificationDisplay(pomodoroTimerRunningFragment.requireActivity());
        PomodoroTimerRunningController pomodoroTimerRunningController
                = new PomodoroTimerRunningController(pomodoroTimerManager, pomodoroTimerRunningFragment, timerNotificationDisplay);
        pomodoroTimerManager.setPomodoroTimerController(pomodoroTimerRunningController);
        return pomodoroTimerRunningController;
    }

    /**
     * @param pomodoroTimerCreationFragment the fragment responsible for Pomodoro timer creation display
     * @return the controller connected to the given model
     */
    public PomodoroTimerCreationController setPomodoroTimerCreationActivity(PomodoroTimerCreationFragment pomodoroTimerCreationFragment) {
        PomodoroTimerCreationController pomodoroTimerCreationController =
                new PomodoroTimerCreationController(pomodoroTimerManager, pomodoroTimerCreationFragment);
        pomodoroTimerManager.setPomodoroTimerCreationController(pomodoroTimerCreationController);
        return pomodoroTimerCreationController;
    }

    public LoginManager getLoginManager() {
        return loginManager;
    }

    public AccountManager getAccountManager() {
        return accountManager;
    }

    public DeckReader getCurrDeckReader() throws
            UserNotLoggedInException,
            UserDeckNotSelectedException{

        if (loginManager.getUser() == null) {
            throw new UserNotLoggedInException();
        }

        if (loginManager.getUser().getCurrDeck() == null) {
            throw new UserDeckNotSelectedException();
        }
        UserManager um = new UserManager(loginManager.getUser());
        return new DeckReader(um.getCurrDeck());

    }

    public DeckWriter getCurrDeckWriter() throws
            UserNotLoggedInException, UserDeckNotSelectedException{
        if (loginManager.getUser() == null) {
            throw new UserNotLoggedInException();
        }

        if (loginManager.getUser().getCurrDeck() == null) {
            throw new UserDeckNotSelectedException();
        }

        UserManager um = new UserManager(loginManager.getUser());
        return new DeckWriter(um.getCurrDeck());
    }
    /**
     * @param loginFragment the fragment responsible for Login display
     * @return the controller connected to the given model
     */
    public LoginController setLoginActivity(LoginFragment loginFragment){
        LoginController loginController = new LoginController(loginManager, loginFragment);
        loginManager.setLoginController(loginController);
        return loginController;
    }

    /**
     * @param createAccountFragment the fragment responsible for Create Account display
     * @return the controller connected to the given model
     */
    public CreateAccountController setCreateAccountActivity(CreateAccountFragment createAccountFragment){
        CreateAccountController createAccountController = new CreateAccountController(accountManager, createAccountFragment);
        accountManager.setCreateAccountController(createAccountController);
        return createAccountController;
    }

    public Deck getDeck() {return deck;}
}