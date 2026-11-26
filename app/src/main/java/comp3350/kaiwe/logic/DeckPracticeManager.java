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
        this.originalDeck = userManager.getCurrSelectedDeck();
        this.currDeck = this.originalDeck.copy();
        this.originalDeck.registerObserver(this);
        this.observers = new ArrayList<>();
    }

    public String getCurrPrompt() {
        return getCurrFlashCardReader().getCurrentCard().getPrompt();
    }

    public String getCurrAnswer() {
        return getCurrFlashCardReader().getCurrentCard().getAnswer();
    }

    public void resetDeck() {
        for (FlashCard card : this.originalDeck.getCards()) {
            card.setKnown(false);
        }
        this.currDeck = this.originalDeck.copy();
        notifyObservers();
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

    public void selectNewDeck(int deckIndex) throws DeckNotInUserException {
        for (FlashCard card : this.originalDeck.getCards()) {
            card.setKnown(false);
        }
        this.originalDeck.unregisterObserver(this);
        this.originalDeck = this.userManager.getDecks().get(deckIndex);
        this.userManager.setCurrSelectedDeck(originalDeck);
        this.originalDeck.registerObserver(this);
        this.currDeck = this.originalDeck.copy();

        notifyObservers();
    }

    public void currCardMarkedAsKnown() {
        FlashCard currCard = getCurrFlashCardReader().getCurrentCard();
        currCard.setKnown(true);
        this.currDeck.removeCard(currCard);
        update();
    }

    @Override
    public void update() {
        int prevIndex = this.currDeck.getCurrCardIndex();
        // Update current deck when the original deck has been updated
        this.currDeck = new Deck(this.currDeck.getID(), this.currDeck.getName());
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
