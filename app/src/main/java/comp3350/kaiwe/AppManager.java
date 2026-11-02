package comp3350.kaiwe;

import android.app.Application;

import comp3350.kaiwe.exceptions.InvalidAppManagerException;
import comp3350.kaiwe.logic.DeckReader;
import comp3350.kaiwe.logic.FlashCardManager;
import comp3350.kaiwe.logic.PomodoroTimerManager;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.presentation.DeckDisplayFragment;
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
    private DeckReader reader;
    private InvalidAppManagerException initException;
    private PomodoroTimerManager pomodoroTimerManager;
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

    public FlashCardManager getCurrentCardManager() {
        return new FlashCardManager((deck.getCurrCard()));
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

    public Deck getDeck() {return deck;}
    public DeckReader getReader() {return reader;}

}