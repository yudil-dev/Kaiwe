package comp3350.kaiwe.objects;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.logic.exceptions.DeckIndexOutOfBoundsException;
import comp3350.kaiwe.presentation.DeckDisplayFragment;

public class Deck {

    private String name;
    private List<FlashCard> cards;
    private int currCardIndex;
    private DeckDisplayFragment deckFragment;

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
    public int getCurrentCardNumber() {
        return currCardIndex + 1;
    }
    public int getTotalCardCount() {
        return cards.size();
    }
    public void setDeckFragment(DeckDisplayFragment deckDisplayFragment) {
        this.deckFragment = deckDisplayFragment;
    }
    /**
     * Advances to and retrieves the next card in the deck.
     *
     * @return the subsequent {@link FlashCard}
     * @throws DeckIndexOutOfBoundsException if already on the last card
     */
    public FlashCard getNextCard() throws DeckIndexOutOfBoundsException{

        int numFlashCards = cards.size();
        if (currCardIndex == numFlashCards - 1) {
            throw new DeckIndexOutOfBoundsException();
        }

        currCardIndex++;
        return cards.get(currCardIndex);
    }
    /**
     * Moves backward to and retrieves the previous card in the deck.
     *
     * @return the preceding {@link FlashCard}
     * @throws DeckIndexOutOfBoundsException if already on the first card
     */
    public FlashCard getPreviousCard() throws DeckIndexOutOfBoundsException{

        if (currCardIndex == 0) {
            throw new DeckIndexOutOfBoundsException();
        }

        currCardIndex--;
        return cards.get(currCardIndex);
    }


    public String getName() {return name;}
    public List<FlashCard> getCards() {return cards;}

    public void setName(String name) {this.name = name;}
}
