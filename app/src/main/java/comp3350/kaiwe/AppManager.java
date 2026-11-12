package comp3350.kaiwe;

import android.app.Application;

import comp3350.kaiwe.exceptions.InvalidAppManagerException;
import comp3350.kaiwe.logic.DeckManager;
import comp3350.kaiwe.logic.FlashCardManager;
import comp3350.kaiwe.logic.PomodoroTimerManager;
import comp3350.kaiwe.objects.Deck;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comp3350.kaiwe.presentation.PomodoroTimerController;
import comp3350.kaiwe.presentation.PomodoroTimerCreationController;
import comp3350.kaiwe.presentation.PomodoroTimerCreationActivity;
import comp3350.kaiwe.presentation.PomodoroTimerActivity;

import comp3350.kaiwe.logic.exceptions.NullDeckException;
import comp3350.kaiwe.persistence.DeckPersistenceStub;
import comp3350.kaiwe.persistence.IDeckPersistence;
import comp3350.kaiwe.persistence.exceptions.InvalidDeckException;

/**
 * Global application class serving as the single point of initialization
 * and service locator for application-wide dependencies and business managers.
 */
public class AppManager extends Application {

    private IDeckPersistence deckPersistence;
    private DeckManager deckManager;
    private final List<Deck> decks = new ArrayList<>();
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
            Deck initialDeck = deckPersistence.load();
            decks.add(initialDeck);
            deckManager = new DeckManager(initialDeck);
            pomodoroTimerManager = new PomodoroTimerManager();
        } catch (InvalidDeckException  | NullDeckException e) {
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
        return new FlashCardManager((deckManager.getCurrCard()));
    }

    /**
     * @param pomodoroTimerActivity the model responsible for Pomodoro timer display
     * @return the controller connected to the given model
     */
    public PomodoroTimerController setPomodoroTimerActivity(PomodoroTimerActivity pomodoroTimerActivity) {
        PomodoroTimerController pomodoroTimerController
                = new PomodoroTimerController(pomodoroTimerManager, pomodoroTimerActivity);
        pomodoroTimerManager.setPomodoroTimerController(pomodoroTimerController);
        return pomodoroTimerController;
    }

    /**
     * @param pomodoroTimerCreationModel the model responsible for Pomodoro timer creation display
     * @return the controller connected to the given model
     */
    public PomodoroTimerCreationController setPomodoroTimerCreationActivity(PomodoroTimerCreationActivity pomodoroTimerCreationModel) {
        PomodoroTimerCreationController pomodoroTimerCreationController =
                new PomodoroTimerCreationController(pomodoroTimerManager, pomodoroTimerCreationModel);
        pomodoroTimerManager.setPomodoroTimerCreationController(pomodoroTimerCreationController);
        return pomodoroTimerCreationController;
    }

    public DeckManager getDeckManager() {return deckManager;}

    /** Returns a read-only view of the decks available in this app session. */
    public List<Deck> getDecks() {
        return Collections.unmodifiableList(decks);
    }

    /** Creates a deck if its name is non-empty and unique. */
    public boolean createDeck(String name) {
        // Normalize input before checking it so whitespace-only or duplicate names are rejected.
        String cleanName = name == null ? "" : name.trim();
        if (cleanName.isEmpty() || findDeck(cleanName) != null) return false;
        decks.add(new Deck(cleanName));
        return true;
    }

    /**
     * Makes the named deck active for activities that use the shared DeckManager.
     * Creating a new manager also resets the selected deck's card position to its first card.
     */
    public boolean selectDeck(String name) {
        Deck selected = findDeck(name);
        if (selected == null) return false;
        try {
            deckManager = new DeckManager(selected);
            return true;
        } catch (NullDeckException e) {
            return false;
        }
    }

    /** Finds a deck by its name; null means that no matching deck exists. */
    private Deck findDeck(String name) {
        if (name == null) return null;
        for (Deck deck : decks) {
            if (deck.getName().equals(name)) return deck;
        }
        return null;
    }

}