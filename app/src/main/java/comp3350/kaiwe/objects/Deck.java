package comp3350.kaiwe.objects;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.Observer.Observable;
import comp3350.kaiwe.Observer.Observer;

public class Deck implements Observable {
    private String name;
    private final List<FlashCard> cards;
    private final List<Observer> observers;
    private int currCardIndex;

    /**
     * Creating a deck instance. Category Implementation could change to be modifiable after the Deck is created
     * User selects from a list of icons/dropdown which dictates the Category.
     * @param name Name of the deck
     */
    public Deck(String name){

        this.observers = new ArrayList<>();

        this.name = name;
        cards = new ArrayList<FlashCard>();
        this.currCardIndex = 0;
    }

    public void addCard(FlashCard fc) {
        cards.add(fc) ;
        notifyObservers();
    }

    public void removeCard(FlashCard fc) {
        if (cards.remove(fc)) {
            clampCurrCardIndex();
            notifyObservers();
        }
    }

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

    public void removeCard(int index) {
        if (index >= 0 && index < cards.size()) {
            cards.remove(index);
            clampCurrCardIndex();
            notifyObservers();
        }
    }

    public void incrementCurrCardIndex() {
        currCardIndex++;
        notifyObservers();
    }
    public void decrementCurrCardIndex() {
        currCardIndex--;
        notifyObservers();
    }

    public void reset() {
        for (FlashCard card : cards) {
            card.setKnown(false);
        }
        currCardIndex = 0;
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
        for (Observer observer : observers) {
            observer.update();
        }
    }
    @Override
    public void unregisterObserver(Observer o) {
        observers.remove(o);
    }

    private void clampCurrCardIndex() {
        if (cards.isEmpty()) {
            currCardIndex = 0;
        } else if (currCardIndex >= cards.size()) {
            currCardIndex = cards.size() - 1;
        } else if (currCardIndex < 0) {
            currCardIndex = 0;
        }
    }
}
