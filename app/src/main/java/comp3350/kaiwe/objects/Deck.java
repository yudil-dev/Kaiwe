package comp3350.kaiwe.objects;

import java.util.ArrayList;
import java.util.List;

public class Deck {

    private String name;
    private final List<FlashCard> cards;
    private int currCardIndex;

    /**
     * Creating a deck instance. Category Implementation could change to be modifiable after the Deck is created
     * User selects from a list of icons/dropdown which dictates the Category.
     * @param name Name of the deck
     */
    public Deck(String name){
        this.name = name;
        cards = new ArrayList<FlashCard>();
        this.currCardIndex = 0;
    }

    public void addCard(FlashCard fc) {
        cards.add(fc) ;
    }

    public void removeCard(FlashCard fc) {
        cards.remove(fc);
        adjustIndexPostRemoval();
    }

    public void removeCard(int index) {
        cards.remove(index);
        adjustIndexPostRemoval();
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

    public FlashCard getCurrCard() {
        return cards.isEmpty() ? null : cards.get(currCardIndex);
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

    public void setName(String name) {this.name = name;}

    public void updateCard(int index, FlashCard fc) { cards.set(index, fc); }

    public void incrementCurrCardIndex() {
        currCardIndex++;
    }
    public void decrementCurrCardIndex() {
        currCardIndex--;
    }

    public Deck copy() {
        Deck newDeck =  new Deck(this.name);
        for (int i = 0; i < this.cards.size(); i++) {
            newDeck.addCard(this.cards.get(i));
        }

        return newDeck;
    }

    public void reset() {
        for (FlashCard card : cards) {
            card.setKnown(false);
        }
        currCardIndex = 0;
    }
}
