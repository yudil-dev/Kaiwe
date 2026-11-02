package comp3350.kaiwe.objects;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.logic.exceptions.DeckIndexOutOfBoundsException;
import comp3350.kaiwe.presentation.DeckDisplayFragment;

public class Deck {

    private String name;
    private List<FlashCard> cards;
    private int currCardIndex;

    public Deck(String name){
        this.name = name;
        cards = new ArrayList<FlashCard>();
        this.currCardIndex = 0;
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

    public void addCard(FlashCard fc) {
        cards.add(fc) ;
    }
}
