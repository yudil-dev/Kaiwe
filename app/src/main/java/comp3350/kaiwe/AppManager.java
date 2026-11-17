package comp3350.kaiwe;

import android.app.Application;

import comp3350.kaiwe.exceptions.InvalidAppManagerException;
import comp3350.kaiwe.logic.AccountManager;
import comp3350.kaiwe.logic.DeckReader;
import comp3350.kaiwe.logic.LoginManager;
import comp3350.kaiwe.logic.PomodoroTimerManager;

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

import comp3350.kaiwe.persistence.DeckPersistenceStub;
import comp3350.kaiwe.persistence.IDeckPersistence;
import comp3350.kaiwe.persistence.exceptions.InvalidDeckException;
import comp3350.kaiwe.presentation.PomodoroTimerRunningFragment;

/**
 * Global application class serving as the single point of initialization
 * and service locator for application-wide dependencies and business managers.
 */
public class AppManager extends Application {

    private IDeckPersistence deckPersistence;

    private Deck deck;
    private IUserPersistence userPersistence;

    private DeckReader reader;
    private InvalidAppManagerException initException;
    private PomodoroTimerManager pomodoroTimerManager;
    private LoginManager loginManager;
    private AccountManager accountManager;

    public PomodoroTimerManager getPomodoroTimerManager() {return pomodoroTimerManager;}

    /**
     * Initializes the persistence layer and loads default application data
     * into the domain logic layer upon startup.
     */
    @Override
    public void onCreate() {
        super.onCreate();
        try {
            deckPersistence = new DeckPersistenceStub();
            deck = deckPersistence.load();
            reader = new DeckReader(deck);
            pomodoroTimerManager = new PomodoroTimerManager();
            userPersistence = new UserPersistenceFake();
            loginManager = new LoginManager(userPersistence);
            accountManager = new AccountManager(userPersistence);
        } catch (InvalidDeckException e) {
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

    public FlashCard getCurrentCard() {
        return deck.getCurrCard();
    }

    public void mainActivityLoaded(DeckDisplayFragment deckDisplayFragment) {
        this.reader.setDeckFragment(deckDisplayFragment);
    }

    /**
     * @param pomodoroTimerRunningFragment the fragment responsible for Pomodoro timer display
     * @return the controller connected to the given model
     */
    public PomodoroTimerRunningController setPomodoroTimerActivity(PomodoroTimerRunningFragment pomodoroTimerRunningFragment) {
        PomodoroTimerRunningController pomodoroTimerRunningController
                = new PomodoroTimerRunningController(pomodoroTimerManager, pomodoroTimerRunningFragment);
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