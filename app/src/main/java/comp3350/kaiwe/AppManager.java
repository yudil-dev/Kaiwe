package comp3350.kaiwe;

import android.app.Application;

import comp3350.kaiwe.exceptions.InvalidAppManagerException;
import comp3350.kaiwe.logic.DeckReader;
import comp3350.kaiwe.logic.PomodoroTimerManager;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.presentation.DeckDisplayFragment;
import comp3350.kaiwe.presentation.ITimerNotificationDisplay;
import comp3350.kaiwe.presentation.PomodoroNotificationDisplay;
import comp3350.kaiwe.presentation.PomodoroTimerCreationFragment;
import comp3350.kaiwe.presentation.PomodoroTimerRunningController;
import comp3350.kaiwe.presentation.PomodoroTimerCreationController;

import comp3350.kaiwe.persistence.stubs.DeckPersistenceStub;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.presentation.PomodoroTimerRunningFragment;

/**
 * Global application class serving as the single point of initialization
 * and service locator for application-wide dependencies and business managers.
 */
public class AppManager extends Application {

    private IDeckPersistence deckPersistence;

    private DeckReader deckReader;

    private Deck deck;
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
            deckPersistence = new DeckPersistenceStub();
            // TODO: Deck needs to pull from username of logged-in account.
            deck = deckPersistence.getDecksForUser("").get(0);
            pomodoroTimerManager = new PomodoroTimerManager();
        } catch(Exception e) {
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

    public void setDeckReader(DeckDisplayFragment deckDisplayFragment) {
        this.deckReader = new DeckReader(this.deck.copy(), deckDisplayFragment);
    }

    public FlashCard getCurrentCard() {
        return deck.getCurrCard();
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

    public Deck getDeck() {
        return deck;
    }

    public DeckReader getDeckReader() {
        return this.deckReader;
    }

    public void refreshDeckReader() {
        this.deckReader.resetDeck(this.deck.copy());
    }

    public void updateDeckReader(FlashCard flashCard) {
        this.deckReader.getDeck().addCard(flashCard);
        this.deckReader.updateDeckDisplay();
    }
}