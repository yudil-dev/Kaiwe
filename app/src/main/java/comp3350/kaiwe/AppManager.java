package comp3350.kaiwe;

import android.app.Application;

import comp3350.kaiwe.exceptions.InvalidAppManagerException;
import comp3350.kaiwe.logic.DeckManager;
import comp3350.kaiwe.logic.FlashCardManager;
import comp3350.kaiwe.logic.PomodoroTimerManager;

import comp3350.kaiwe.presentation.PomodoroTimerController;
import comp3350.kaiwe.presentation.PomodoroTimerCreationController;
import comp3350.kaiwe.presentation.PomodoroTimerCreationActivity;
import comp3350.kaiwe.presentation.PomodoroTimerModel;

import comp3350.kaiwe.logic.exceptions.NullDeckException;
import comp3350.kaiwe.persistence.DeckPersistenceStub;
import comp3350.kaiwe.persistence.IDeckPersistence;
import comp3350.kaiwe.persistence.exceptions.InvalidDeckException;


/**
 * Global application class serving as the single point of initialization
 * and service locator for application-wide dependencies and business managers.
 */
public class AppManager extends Application {

    private static PomodoroTimerManager pomodoroTimerManager;

    private IDeckPersistence deckPersistence;
    private DeckManager deckManager;
    private InvalidAppManagerException initException;

    public static void init() {
        setPomodoroTimerManager();
    }

    public static PomodoroTimerManager getPomodoroTimerManager() {return pomodoroTimerManager;}


    /**
     * Initializes the persistence layer and loads default application data
     * into the domain logic layer upon startup.
     */
    @Override
    public void onCreate() {
        super.onCreate();

        try {
            deckPersistence = new DeckPersistenceStub();
            deckManager = new DeckManager(deckPersistence.load());
        } catch (InvalidDeckException  | NullDeckException e) {
            this.initException = new InvalidAppManagerException();
        }
    }

    /**
     * Retrieves any exception encountered during the application startup lifecycle.
     *
     * @return the {@link InvalidAppManagerException} if initialization failed, or null if successful
     */
    public InvalidAppManagerException getInitException() {
        return initException;
    }

    /**
     * Checks whether an initialization error occurred during application startup.
     *
     * @return true if initialization failed; false otherwise
     */
    public boolean hasInitError() {
        return initException != null;
    }

    public FlashCardManager getCurrentCardManager() {
        return new FlashCardManager((deckManager.getCurrCard()));
    }

    // Initialize Pomodoro Manager instance
    public static void setPomodoroTimerManager() {
        if (pomodoroTimerManager == null) {
            pomodoroTimerManager = new PomodoroTimerManager();
        }
    }


    /**
     * @param pomodoroTimerModel the model responsible for Pomodoro timer display
     * @return the controller connected to the given model
     */
    public static PomodoroTimerController setPomodoroTimerActivity(PomodoroTimerModel pomodoroTimerModel) {
        PomodoroTimerController pomodoroTimerController
                = new PomodoroTimerController(pomodoroTimerManager, pomodoroTimerModel);
        pomodoroTimerManager.setPomodoroTimerController(pomodoroTimerController);
        return pomodoroTimerController;
    }

    /**
     * @param pomodoroTimerCreationActivity the model responsible for Pomodoro timer creation display
     * @return the controller connected to the given model
     */
    public static PomodoroTimerCreationController setPomodoroTimerCreationActivity(PomodoroTimerCreationActivity pomodoroTimerCreationActivity) {
        PomodoroTimerCreationController pomodoroTimerCreationController =
                new PomodoroTimerCreationController(pomodoroTimerManager, pomodoroTimerCreationActivity);
        pomodoroTimerManager.setPomodoroTimerCreationController(pomodoroTimerCreationController);
        return pomodoroTimerCreationController;
    }

    public DeckManager getDeckManager() {return deckManager;}

}