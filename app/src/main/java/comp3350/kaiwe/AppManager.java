package comp3350.kaiwe;

import android.app.Application;

import java.util.List;

import comp3350.kaiwe.exceptions.InvalidAppManagerException;
import comp3350.kaiwe.androidWrappers.AndroidTimerBuilder;
import comp3350.kaiwe.logic.DeckReader;
import comp3350.kaiwe.logic.ITimerBuilder;
import comp3350.kaiwe.logic.DeckWriter;
import comp3350.kaiwe.logic.PomodoroTimerManager;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;
import comp3350.kaiwe.persistence.sqlite.DeckPersistenceSQLite;
import comp3350.kaiwe.persistence.sqlite.FlashCardPersistenceSQLite;
import comp3350.kaiwe.presentation.IPomodoroTimerNotifier;

import comp3350.kaiwe.persistence.stubs.DeckPersistenceStub;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;

/**
 * Global application class serving as the single point of initialization
 * and service locator for application-wide dependencies and business managers.
 */
public class AppManager extends Application {

    private IDeckPersistence deckPersistence;
    private IFlashCardPersistence flashcardPersistence;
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
            deckPersistence = new DeckPersistenceSQLite(getApplicationContext());
            flashcardPersistence = new FlashCardPersistenceSQLite(getApplicationContext());

            decks = deckPersistence.getDecksForUser("test");
            if (decks == null || decks.isEmpty()) {
                decks = new java.util.ArrayList<>();
                decks.add(new Deck("Default Deck"));
            }
            currentDeck = decks.get(0);

            deckReader = new DeckReader(currentDeck);
            deckWriter = new DeckWriter(currentDeck, flashcardPersistence);

        } catch (EmptyAnswerException | EmptyPromptException e) {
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
            deckWriter = new DeckWriter(currentDeck, flashcardPersistence);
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