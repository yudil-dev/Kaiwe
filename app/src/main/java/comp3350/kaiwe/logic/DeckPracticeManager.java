package comp3350.kaiwe.logic;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.logic.exceptions.DeckNotInUserException;
import comp3350.kaiwe.logic.exceptions.EmptyDeckException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.utility.observer.Observable;
import comp3350.kaiwe.utility.observer.Observer;

/**
 * DeckPracticeManager is a logic class responsible for managing
 * operations to do with practicing a deck of cards
 * It implements Observer and Observable so it can be notified of
 * the state of deck objects, and so that it can notify observers
 * of changes to its state
 */

public class DeckPracticeManager implements Observer, Observable {

    private UserManager userManager;
    private Deck originalDeck;
    private Deck currDeck;
    private List<Observer> observers;

    public DeckPracticeManager(UserManager userManager) {
        this.userManager = userManager;
        this.originalDeck = userManager.getCurrSelectedDeck();
        if (this.originalDeck == null && !userManager.getDecks().isEmpty()) {
            this.originalDeck = userManager.getDecks().get(0);
        }

        if (this.originalDeck != null) {
            this.currDeck = this.originalDeck.copy();
            this.originalDeck.registerObserver(this);
        } else {
            this.currDeck = new Deck(-1, "No Deck");
        }
        this.observers = new ArrayList<>();
    }

    public String getCurrPrompt() {
        return getCurrFlashCardReader().getCurrentCard().getPrompt();
    }

    public String getCurrAnswer() {
        return getCurrFlashCardReader().getCurrentCard().getAnswer();
    }

    public FlashCardReader getCurrFlashCardReader() {
        return new FlashCardReader(this.currDeck);
    }

    public ArrayList<String> getAllDeckNames() {
        ArrayList<Deck> decks = this.userManager.getDecks();
        ArrayList<String> deckNames = new ArrayList<>();
        for (Deck deck : decks) {
            deckNames.add(deck.getName());
        }
        return deckNames;
    }

    public void resetDeck() throws EmptyDeckException {

        if (this.originalDeck.getCards().isEmpty()) {
            throw new EmptyDeckException();
        }

        this.originalDeck.reset();
        this.currDeck = this.originalDeck.copy();
    }

    /**
     * Set the old deck back to its original state and set up the new deck
     * @param deckIndex the index of the deck selected
     * @throws DeckNotInUserException if the deck does not exist
     */
    public void selectNewDeck(int deckIndex) throws DeckNotInUserException {
        if (this.userManager.getDecks().get(deckIndex) != this.originalDeck) {
            this.originalDeck.unregisterObserver(this);
            this.originalDeck.reset();

            this.originalDeck = this.userManager.getDecks().get(deckIndex);

            this.userManager.setCurrSelectedDeck(originalDeck);
            this.originalDeck.registerObserver(this);
            this.currDeck = this.originalDeck.copy();

            notifyObservers();
        }
    }

    /**
     * Re-syncs with the user's currently selected deck, e.g. after the deck
     * being practiced was deleted and the selection moved to another deck.
     */
    public void syncSelectedDeck() {
        Deck selected = this.userManager.getCurrSelectedDeck();
        if (selected != null && selected != this.originalDeck) {
            if (this.originalDeck != null) {
                this.originalDeck.unregisterObserver(this);
            }
            this.originalDeck = selected;
            this.originalDeck.registerObserver(this);
            this.currDeck = this.originalDeck.copy();
        }
    }

    // Update the current card to being known
    public void currCardMarkedAsKnown() {
        FlashCard currCard = getCurrFlashCardReader().getCurrentCard();
        currCard.setKnown(true);
        this.currDeck.removeCard(currCard);
        update();
    }

    // Update state of current deck as changes were made
    @Override
    public void update() {
        int prevIndex = this.currDeck.getCurrCardIndex();
        // Update current deck when the original deck has been updated
        this.currDeck = new Deck(this.originalDeck.getID(), this.originalDeck.getName());
        for (FlashCard card : this.originalDeck.getCards()) {
            if (!card.isKnown()) {
                this.currDeck.addCard(card);
            }
        }
        if (prevIndex >= this.currDeck.getCards().size()) {
            prevIndex = this.currDeck.getCards().size() - 1;
        }
        for (int i = 0; i < prevIndex; i++) {
            this.currDeck.incrementCurrCardIndex();
        }
        notifyObservers();
    }

    @Override
    public void registerObserver(Observer o) {
        if (o != null && !observers.contains(o)) {
            observers.add(o);
        }
    }

    @Override
    public void notifyObservers() {
        for (Observer o : this.observers) {
            o.update();
        }
    }

    @Override
    public void unregisterObserver(Observer o) {
        this.observers.remove(o);
    }
}
