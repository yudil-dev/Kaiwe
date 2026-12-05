package comp3350.kaiwe;

import android.app.Application;

import java.util.Set;

import comp3350.kaiwe.exceptions.InvalidAppManagerException;
import comp3350.kaiwe.logic.DeckPracticeManager;
import comp3350.kaiwe.persistence.stubs.DeckPersistenceStub;
import comp3350.kaiwe.persistence.stubs.FlashCardPersistenceStub;
import comp3350.kaiwe.persistence.stubs.UserPersistenceStub;
import comp3350.kaiwe.utility.androidWrappers.AndroidTimerBuilder;
import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.logic.AccountManager;
import comp3350.kaiwe.logic.DeckWriter;
import comp3350.kaiwe.logic.FlashCardReader;
import comp3350.kaiwe.logic.ITimerBuilder;
import comp3350.kaiwe.logic.FlashCardWriter;
import comp3350.kaiwe.logic.LoginManager;
import comp3350.kaiwe.logic.PomodoroTimerManager;

import comp3350.kaiwe.logic.UserManager;
import comp3350.kaiwe.logic.exceptions.DeckNotInUserException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;
import comp3350.kaiwe.persistence.exceptions.UserDeckNotSelectedException;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;
import comp3350.kaiwe.persistence.sqlite.DeckPersistenceSQLite;
import comp3350.kaiwe.persistence.sqlite.FlashCardPersistenceSQLite;
import comp3350.kaiwe.persistence.sqlite.UserPersistenceSQLite;
import comp3350.kaiwe.presentation.IPomodoroTimerNotifier;

import comp3350.kaiwe.presentation.controller.CreateAccountController;
import comp3350.kaiwe.presentation.model.CreateAccountFragment;
import comp3350.kaiwe.presentation.controller.LoginController;
import comp3350.kaiwe.presentation.model.LoginFragment;

/**
 * Global application class serving as the single point of initialization
 * and service locator for application-wide dependencies and business managers.
 */
public class AppManager extends Application {

    private IUserPersistence userPersistence;
    private IDeckPersistence deckPersistence;
    private IFlashCardPersistence flashcardPersistence;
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

        flashcardPersistence = new FlashCardPersistenceSQLite(getApplicationContext());
        deckPersistence = new DeckPersistenceSQLite(getApplicationContext());
        userPersistence = new UserPersistenceSQLite(getApplicationContext());
        loginManager = new LoginManager(userPersistence);
        accountManager = new AccountManager(userPersistence, deckPersistence, flashcardPersistence);
    }

    /**
     * Sets the specified deck as the active deck and updates reader/writer instances.
     *
     * @param deck the {@link Deck} to select
     */
    public void selectDeck(Deck deck) throws DeckNotInUserException {
        User u = loginManager.getUser();
        if (u != null && deck != null && u.getDecks().contains(deck)) {
            UserManager um = new UserManager(u, userPersistence);
            um.setCurrManagedDeck(deck); // Or u.setCurrDeck(deck) depending on your UserManager API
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

    public void setPomodoroTimerManager(IPomodoroTimerNotifier timerNotifier) {
        ITimerBuilder timerBuilder = new AndroidTimerBuilder();
        this.pomodoroTimerManager = new PomodoroTimerManager(timerNotifier, timerBuilder);
    }

    public PomodoroTimerManager getPomodoroTimerManager() {
        return this.pomodoroTimerManager;
    }


    public FlashCardReader getCurrFlashCardReader() throws
            UserNotLoggedInException,
            UserDeckNotSelectedException{

        if (loginManager.getUser() == null) {
            throw new UserNotLoggedInException();
        }

        if (loginManager.getUser().getCurrManageDeckSelected() == null) {
            throw new UserDeckNotSelectedException();
        }
        UserManager um = new UserManager(loginManager.getUser(), userPersistence);
        return new FlashCardReader(um.getCurrManagedDeck());

    }

    public FlashCardWriter getCurrFlashCardWriter() throws
            UserNotLoggedInException, UserDeckNotSelectedException{
        if (loginManager.getUser() == null) {
            throw new UserNotLoggedInException();
        }

        if (loginManager.getUser().getCurrManageDeckSelected() == null) {
            throw new UserDeckNotSelectedException();
        }

        UserManager um = new UserManager(loginManager.getUser(), userPersistence);
        return new FlashCardWriter(um.getCurrManagedDeck(), flashcardPersistence);
    }

    public DeckWriter getCurrDeckWriter() throws UserNotLoggedInException, UserDeckNotSelectedException {
        if (loginManager.getUser() == null) {
            throw new UserNotLoggedInException();
        }

        if (loginManager.getUser().getCurrManageDeckSelected() == null) {
            throw new UserDeckNotSelectedException();
        }

        UserManager um = new UserManager(loginManager.getUser(),userPersistence);
        return new DeckWriter(loginManager.getUser(), deckPersistence);
    }

    /**
     * @param loginFragment the fragment responsible for Login display
     * @return the controller connected to the given model
     */
    public LoginController setLoginActivity(LoginFragment loginFragment){
        return new LoginController(loginManager, loginFragment);
    }

    /**
     * @param createAccountFragment the fragment responsible for Create Account display
     * @return the controller connected to the given model
     */
    public CreateAccountController setCreateAccountActivity(CreateAccountFragment createAccountFragment){
        return new CreateAccountController(accountManager, createAccountFragment);
    }

    public Set<Deck> getDecks() {
        return loginManager.getUser().getDecks();
    }

    public User getUser() {
        return loginManager != null ? loginManager.getUser() : null;
    }

    public DeckPracticeManager getDeckPracticeManager() throws UserNotLoggedInException{

        if (loginManager.getUser() == null) {
            throw new UserNotLoggedInException();
        }

        UserManager um = new UserManager(loginManager.getUser(), userPersistence);
        return new DeckPracticeManager(um);
    }

    public LoginManager getLoginManager() {
        return this.loginManager;
    }

    public UserManager getUserManager() {
        return new UserManager(loginManager.getUser(), userPersistence);
    }
}