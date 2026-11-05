package comp3350.kaiwe.logic;

import comp3350.kaiwe.logic.exceptions.DeckIndexOutOfBoundsException;
import comp3350.kaiwe.logic.exceptions.EmptyDeckException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.presentation.DeckDisplayFragment;

public class DeckReader {
    private Deck deck;
    private DeckDisplayFragment deckDisplayFragment;

    public DeckReader(Deck deck, DeckDisplayFragment deckDisplayFragment) {
        this.deck = deck;
        this.deckDisplayFragment = deckDisplayFragment;
    }

    /**
     * Advances to and retrieves the next card in the deck.
     *
     * @return the subsequent {@link FlashCard}
     * @throws DeckIndexOutOfBoundsException if already on the last card
     */
    public FlashCard getNextCard() throws DeckIndexOutOfBoundsException, EmptyDeckException {

        int numFlashCards = deck.getCards().size();
        if (numFlashCards == 0) {
            throw new EmptyDeckException();
        }
        // -1: Array is 0-indexed.
        if (deck.getCurrCardIndex() == numFlashCards - 1) {
            throw new DeckIndexOutOfBoundsException();
        }

        deck.incrementCurrCardIndex();
        return deck.getCurrCard();
    }

    /**
     * Removed the current card from the deck, keeping the current index properly updated
     */
    public void removeCurrentCard() {
        deck.removeCard(deck.getCurrCard());
        if (deck.getCurrCardIndex() == deck.getCards().size() && !deck.getCards().isEmpty()) {
            deck.decrementCurrCardIndex();
        }
        // Set the index an extra back if more cards remain - the next displayed card will increment
        if (!deck.getCards().isEmpty()) {
            deck.decrementCurrCardIndex();
        }
    }

    /**
     * Moves backward to and retrieves the previous card in the deck.
     *
     * @return the preceding {@link FlashCard}
     * @throws DeckIndexOutOfBoundsException if already on the first card
     */
    public FlashCard getPreviousCard() throws DeckIndexOutOfBoundsException, EmptyDeckException {

        if (deck.getCards().isEmpty()) {
            throw new EmptyDeckException();
        }
        if (deck.getCurrCardIndex() == 0) {
            throw new DeckIndexOutOfBoundsException();
        }

        deck.decrementCurrCardIndex();
        return deck.getCurrCard();
    }

    public int getCurrCardIndex() {
        return this.deck.getCurrCardIndex();
    }

    public int getTotalCardCount() {
        return this.deck.getTotalCardCount();
    }

    public String getDeckName() {
        return this.deck.getName();
    }

    public FlashCard getCurrentCard() {
        return this.deck.getCurrCard();
    }

    public Deck getDeck() {
        return this.deck;
    }

    public void resetDeck(Deck deck) {
        this.deck = deck;
        this.deckDisplayFragment.updateDeck();
    }

    public void updateDeckDisplay() {
        this.deckDisplayFragment.updateDeck();
    }
}
