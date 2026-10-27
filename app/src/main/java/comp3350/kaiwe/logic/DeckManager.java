package comp3350.kaiwe.logic;

import comp3350.kaiwe.logic.exceptions.DeckIndexOutOfBoundsException;
import comp3350.kaiwe.logic.exceptions.NullDeckException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.presentation.DeckDisplayFragment;
import comp3350.kaiwe.presentation.FlashCardDisplayController;

/**
 * Manages study session operations and card navigation state for an active {@link Deck}.
 */
public class DeckManager {

    private Deck deck;
    private int currCardIndex;

    private DeckDisplayFragment deckFragment;

    /**
     * Initializes a new session with the specified deck, starting at the first card.
     *
     * @param deck the deck to manage and traverse
     */
    public DeckManager(Deck deck) throws NullDeckException{

        if (deck == null) {
            throw new NullDeckException();
        }

        this.deck = deck;
        currCardIndex = 0;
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

        int numFlashCards = deck.getCards().size();

        if (currCardIndex == numFlashCards - 1) {
            throw new DeckIndexOutOfBoundsException();
        }

        currCardIndex++;
        return deck.getCards().get(currCardIndex);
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
        return deck.getCards().get(currCardIndex);
    }

    public String getName() {
        return deck.getName();
    }

    public FlashCard getCurrCard() {
        return deck.getCards().get(currCardIndex);
    }

    /**
     * Retrieves the 1-based (NOT 0-based !!) display position of the current card within the deck.
     *
     * @return the active card position suitable for UI presentation
     */
    public int getCurrentCardNumber() {
        return currCardIndex + 1;
    }

    public int getTotalCardCount() {
        return deck.getCards().size();
    }

    /**
     * Add a flashcard to the Deck.
     *
     * @param fc the FlashCard to add to the deck
     */
    public void addCard(FlashCard fc) {
        deck.addCard(fc);
        if (this.deckFragment != null) {
            this.deckFragment.updateCardCounter();
        }
    }
}
