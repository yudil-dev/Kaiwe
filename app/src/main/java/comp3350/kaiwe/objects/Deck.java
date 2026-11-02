package comp3350.kaiwe.objects;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.logic.exceptions.DeckIndexOutOfBoundsException;
import comp3350.kaiwe.presentation.DeckDisplayFragment;

public class Deck {

    private String name;
    private List<FlashCard> cards;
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

    public FlashCard getCurrCard() {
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

    public void setName(String name) {this.name = name;}

    public void incrementCurrCardIndex() {
        currCardIndex++;
    }
    public void decrementCurrCardIndex() {
        currCardIndex--;
    }
}
