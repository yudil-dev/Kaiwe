package comp3350.kaiwe.objects;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.utility.observer.Observable;
import comp3350.kaiwe.utility.observer.Observer;

/**
 * Deck is a domain model object that represents a group of similar cards
 * It implements Observable to notify any observers that are interested in the deck state
 */

public class Deck implements Observable {
    private int id;
    private String name;
    private final List<FlashCard> cards;
    private final List<Observer> observers;
    private int currCardIndex;

    /**
     * Creating a deck instance. Category Implementation could change to be modifiable after the Deck is created
     * User selects from a list of icons/dropdown which dictates the Category.
     * @param name Name of the deck
     */
    public Deck(int id, String name){
        this.id = id;
        this.observers = new ArrayList<>();
        this.name = name;
        cards = new ArrayList<FlashCard>();
        this.currCardIndex = 0;
    }

    public void setID(int id) {
        this.id = id;
        notifyObservers();
    }

    public void addCard(FlashCard fc) {
        cards.add(fc) ;
        notifyObservers();
    }

    public void removeCard(FlashCard card) {
        cards.remove(card);
        adjustIndexPostRemoval();
        notifyObservers();
    }

    public void removeCard(int index) {
        cards.remove(index);
        adjustIndexPostRemoval();
        notifyObservers();
    }

    /**
     * Adjusts the current card index after a card is removed.
     */
    private void adjustIndexPostRemoval() {
        if (cards.isEmpty()) {
            currCardIndex = 0;
        } else if (currCardIndex >= cards.size()) {
            currCardIndex = cards.size() - 1;
        }
    }

    // Get the current card using a valid index
    public FlashCard getCurrCard() {
        if (cards.isEmpty()) {
            return null;
        }
        if (currCardIndex >= cards.size()) {
            currCardIndex = cards.size() - 1;
        } else if (currCardIndex < 0) {
            currCardIndex = 0;
        }
        return cards.get(currCardIndex);
    }

    public FlashCard getCard(int index) { return cards.get(index); }

    public int getCurrCardIndex() {
        return currCardIndex;
    }
    public int getTotalCardCount() {
        return cards.size();
    }

    public String getName() {return name;}
    public List<FlashCard> getCards() {return cards;}

    public void setName(String name) {
        this.name = name;
        notifyObservers();
    }

    public void updateCard(int index, FlashCard fc) {
        cards.set(index, fc);
        notifyObservers();
    }

    public void incrementCurrCardIndex() {
        currCardIndex++;
        notifyObservers();
    }
    public void decrementCurrCardIndex() {
        currCardIndex--;
        notifyObservers();
    }

    // Ensure no cards in the deck are known
    public void reset() {
        for (FlashCard card : cards) {
            card.setKnown(false);
        }
        currCardIndex = 0;
        notifyObservers();
    }

    public int getID() {
        return id;
    }

    // Create a copy of the deck with the same flash cards
    public Deck copy() {
        Deck deck = new Deck(this.id, this.name);
        for (FlashCard card : this.cards) {
            deck.addCard(card);
        }
        return deck;
    }

    @Override
    public void registerObserver(Observer o) {
        if (o != null && !observers.contains(o)) {
            observers.add(o);
        }
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }
    @Override
    public void unregisterObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Deck)) {
            return false;
        }
        Deck thatDeck = (Deck) other;
        return this.id == thatDeck.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(this.id);
    }
}
