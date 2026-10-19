package comp3350.kaiwe.objects;

import java.util.ArrayList;

import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

public class Deck {

    int deckId;
    private String name;
    private Category category;
    private ArrayList<FlashCard> cards;


    /**
     * Creating a deck instance. Category Implementation could change to be modifiable after the Deck is created
     * User selects from a list of icons/dropdown which dictates the Category.
     * @param name Name of the deck
     * @param category categorization of the deck
     */
    public Deck(String name, Category category){
        this.name = name;
        cards = new ArrayList<FlashCard>();
        this.category = category;
    }

    public String getName() {return name;}
    public ArrayList<FlashCard> getCards() {return cards;}
    public int getDeckId() {return deckId;}
    public Category getCategory() {return category;}

    public void setName(String name) {this.name = name;}
    public void setDeckId(int deckId) {this.deckId = deckId;}
}
