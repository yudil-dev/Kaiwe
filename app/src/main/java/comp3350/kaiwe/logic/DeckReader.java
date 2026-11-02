package comp3350.kaiwe.logic;

import comp3350.kaiwe.logic.exceptions.DeckIndexOutOfBoundsException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.presentation.DeckDisplayFragment;

public class DeckReader {
    private final Deck deck;
    private DeckDisplayFragment deckFragment;

    public DeckReader(Deck deck) {
        this.deck = deck;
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
        // -1: Array is 0-indexed.
        if (deck.getCurrCardIndex() == numFlashCards - 1) {
            throw new DeckIndexOutOfBoundsException();
        }

        deck.incrementCurrCardIndex();
        return deck.getCurrCard();
    }
    /**
     * Moves backward to and retrieves the previous card in the deck.
     *
     * @return the preceding {@link FlashCard}
     * @throws DeckIndexOutOfBoundsException if already on the first card
     */
    public FlashCard getPreviousCard() throws DeckIndexOutOfBoundsException{

        if (deck.getCurrCardIndex() == 0) {
            throw new DeckIndexOutOfBoundsException();
        }

        deck.decrementCurrCardIndex();
        return deck.getCurrCard();
    }
}
