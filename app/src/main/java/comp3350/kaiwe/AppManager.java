package comp3350.kaiwe;

import android.app.Application;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.exceptions.InvalidAppManagerException;
import comp3350.kaiwe.logic.DeckReader;
import comp3350.kaiwe.logic.DeckWriter;
import comp3350.kaiwe.logic.PomodoroTimerManager;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.presentation.ITimerNotificationDisplay;
import comp3350.kaiwe.presentation.PomodoroNotificationDisplay;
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
    private List<Deck> decks;
    private Deck currentDeck;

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
            decks = deckPersistence.loadDecks();
            if (decks == null || decks.isEmpty()) {
                decks = new java.util.ArrayList<>();
                decks.add(new Deck("Default Deck"));
            }
            currentDeck = decks.get(0);

            deckReader = new DeckReader(currentDeck);
            deckWriter = new DeckWriter(currentDeck);
            pomodoroTimerManager = new PomodoroTimerManager();

        } catch (InvalidDeckException e) {
            throw new RuntimeException("AppManager initialization failed", e);
        }
    }

    /**
     * Returns the list of all available decks managed by the application.
     *
     * @return list of {@link Deck} instances
     */
    public List<Deck> getDecks() {
        return decks;
    }

    /**
     * Returns the currently selected active deck.
     *
     * @return the active {@link Deck}
     */
    public Deck getCurrentDeck() {
        return currentDeck;
    }

    /**
     * Sets the specified deck as the active deck and updates reader/writer instances.
     *
     * @param deck the {@link Deck} to select
     */
    public void selectDeck(Deck deck) {
        if (deck != null && decks.contains(deck)) {
            currentDeck = deck;
            deckReader = new DeckReader(currentDeck);
            deckWriter = new DeckWriter(currentDeck);
        }
    }

    /**
     * Creates a new deck with the given name, adds it to the collection,
     * and sets it as the active deck.
     *
     * @param name the name of the new deck
     * @return the newly created {@link Deck}, or null if name is empty
     */
    public Deck createDeck(String name) {
        if (name == null || name.trim().isEmpty()) {
            return null;
        }
        Deck newDeck = new Deck(name.trim());
        decks.add(newDeck);
        selectDeck(newDeck);
        return newDeck;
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
        return deckReader.getCurrentCard();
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

    public DeckReader getDeckReader() {
        return this.deckReader;
    }

    public DeckWriter getDeckWriter() {
        return this.deckWriter;
    }
}