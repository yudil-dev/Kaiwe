package comp3350.kaiwe.objects;

import java.util.ArrayList;
import java.util.List;

public class Deck {

    private String name;
    private List<FlashCard> cards;

    /**
     * Creating a deck instance. Category Implementation could change to be modifiable after the Deck is created
     * User selects from a list of icons/dropdown which dictates the Category.
     * @param name Name of the deck
     */
    public Deck(String name){
        this.name = name;
        cards = new ArrayList<FlashCard>();
    }

    public void addCard(FlashCard fc) {
        cards.add(fc) ;
    }

    public String getName() {return name;}
    public List<FlashCard> getCards() {return cards;}

    public void setName(String name) {this.name = name;}

    public void updateCard(int index, FlashCard fc) { cards.set(index, fc); }

    public void removeCard(int index) { cards.remove(index); }
}
