package comp3350.kaiwe.logic;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.logic.exceptions.DeckNotInUserException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.utility.observer.Observable;
import comp3350.kaiwe.utility.observer.Observer;

public class DeckPracticeManager implements Observer, Observable {

    private UserManager userManager;
    private Deck originalDeck;
    private Deck currDeck;
    private List<Observer> observers;

    public DeckPracticeManager(UserManager userManager) {
        this.userManager = userManager;
        this.originalDeck = userManager.getCurrDeck();
        this.originalDeck.registerObserver(this);
        this.observers = new ArrayList<>();
    }

    public void resetDeck() {
        this.currDeck = this.originalDeck.copy();
    }

    public FlashCardReader getCurrFlashCardReader() {
        return new FlashCardReader(currDeck);
    }

    public ArrayList<String> getAllDeckNames() {
        ArrayList<Deck> decks = this.userManager.getDecks();
        ArrayList<String> deckNames = new ArrayList<>();
        for (Deck deck : decks) {
            deckNames.add(deck.getName());
        }
        return deckNames;
    }

    public void selectNewDeck(int deckIndex) throws DeckNotInUserException {
        this.originalDeck.unregisterObserver(this);
        this.originalDeck = this.userManager.getDecks().get(deckIndex);
        this.userManager.setCurrDeck(originalDeck);
        this.originalDeck.registerObserver(this);
        notifyObservers();
    }

    @Override
    public void update() {
        // Update current deck when the original deck has been updated
        this.currDeck = new Deck(this.currDeck.getID(), this.currDeck.getName());
        for (FlashCard card : this.originalDeck.getCards()) {
            if (!card.isKnown()) {
                this.currDeck.addCard(card);
            }
        }
        notifyObservers();
    }

    @Override
    public void registerObserver(Observer o) {
        this.observers.add(o);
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
