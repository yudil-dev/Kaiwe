package comp3350.kaiwe.objects;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.objects.category.Category;

public class Deck {

    int deckId;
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
    public int getDeckId() {return deckId;}

    public void setName(String name) {this.name = name;}
    public void setDeckId(int deckId) {this.deckId = deckId;}
}
