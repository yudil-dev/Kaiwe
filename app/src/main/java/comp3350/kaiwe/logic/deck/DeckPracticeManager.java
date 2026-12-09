package comp3350.kaiwe.logic.deck;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.logic.exceptions.DeckNotInUserException;
import comp3350.kaiwe.logic.exceptions.EmptyDeckException;
import comp3350.kaiwe.logic.user.UserManager;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;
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
    private IFlashCardPersistence flashCardPersistence;

    public DeckPracticeManager(UserManager userManager, IFlashCardPersistence flashCardPersistence) {
        this.userManager = userManager;
        this.originalDeck = userManager.getCurrSelectedDeck();
        this.originalDeck.registerObserver(this);

        // Ensure valid deck is selected
        if (this.originalDeck == null && !userManager.getDecks().isEmpty()) {
            this.originalDeck = userManager.getDecks().get(0);
        }

        this.currDeck = this.originalDeck.copy();
        removeAllKnownCards();
        this.originalDeck.registerObserver(this);
        this.observers = new ArrayList<>();
        this.flashCardPersistence = flashCardPersistence;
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

    /*
    Sets up the curr deck to only display the cards not known
     */
    private void removeAllKnownCards() {
        // Iterate over a copy of the card list to avoid concurrency issues
        for (FlashCard fc : new ArrayList<>(this.currDeck.getCards())) {
            if (fc.isKnown()) {
                this.currDeck.removeCard(fc);
            }
        }
    }

    public void resetDeck() throws EmptyDeckException, EmptyPromptException, EmptyAnswerException {

        if (this.originalDeck.getCards().isEmpty()) {
            throw new EmptyDeckException();
        }

        for (FlashCard fc : this.originalDeck.getCards()) {
            if (fc.isKnown()) {
                fc.setKnown(false);
                this.flashCardPersistence.updateFlashCard(fc);
            }
        }
        this.currDeck = this.originalDeck.copy();
        update();
    }

    /**
     * Set the old deck back to its original state and set up the new deck
     * @param deckIndex the index of the deck selected
     * @throws DeckNotInUserException if the deck does not exist
     */
    public void selectNewDeck(int deckIndex) throws DeckNotInUserException {
        if (this.userManager.getDecks().get(deckIndex) != this.originalDeck) {
            this.originalDeck.unregisterObserver(this);
            this.originalDeck = this.userManager.getDecks().get(deckIndex);

            this.userManager.setCurrSelectedDeck(originalDeck);
            this.originalDeck.registerObserver(this);
            this.currDeck = this.originalDeck.copy();
            removeAllKnownCards();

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
            removeAllKnownCards();
        }
    }

    // Update the current card to being known
    public void currCardMarkedAsKnown() throws EmptyPromptException, EmptyAnswerException {
        FlashCard currCard = getCurrFlashCardReader().getCurrentCard();
        currCard.setKnown(true);
        this.flashCardPersistence.updateFlashCard(currCard);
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
