package comp3350.kaiwe;

import android.app.Application;

import comp3350.kaiwe.exceptions.InvalidAppManagerException;
import comp3350.kaiwe.androidWrappers.AndroidTimerBuilder;
import comp3350.kaiwe.logic.DeckReader;
import comp3350.kaiwe.logic.ITimerBuilder;
import comp3350.kaiwe.logic.DeckWriter;
import comp3350.kaiwe.logic.PomodoroTimerManager;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.presentation.DeckDisplayFragment;
import comp3350.kaiwe.presentation.IPomodoroTimerNotifier;
import comp3350.kaiwe.presentation.PomodoroTimerCreationFragment;
import comp3350.kaiwe.presentation.PomodoroTimerRunningController;
import comp3350.kaiwe.presentation.PomodoroTimerCreationController;

import comp3350.kaiwe.persistence.DeckPersistenceStub;
import comp3350.kaiwe.persistence.IDeckPersistence;
import comp3350.kaiwe.persistence.exceptions.InvalidDeckException;

/**
 * Global application class serving as the single point of initialization
 * and service locator for application-wide dependencies and business managers.
 */
public class AppManager extends Application {

    private IDeckPersistence deckPersistence;

    private DeckReader deckReader;
    private DeckWriter deckWriter;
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
            Deck deck = deckPersistence.load();

            deckReader = new DeckReader(deck);
            deckWriter = new DeckWriter(deck);
        } catch (InvalidDeckException e) {
            throw new RuntimeException("AppManager initialization failed", e);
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

    public FlashCard getCurrentCard() {
        return deckReader.getCurrentCard();
    }

    public DeckReader getDeckReader() {
        return this.deckReader;
    }
    public PomodoroTimerManager getPomodoroTimerManager() {
        return this.pomodoroTimerManager;
    }

    public DeckWriter getDeckWriter() {
        return this.deckWriter;
    }
}