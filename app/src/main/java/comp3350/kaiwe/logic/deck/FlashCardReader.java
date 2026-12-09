package comp3350.kaiwe.logic.deck;

import comp3350.kaiwe.logic.exceptions.DeckIndexOutOfBoundsException;
import comp3350.kaiwe.logic.exceptions.EmptyDeckException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;

import java.util.List;

public class FlashCardReader {
    private Deck deck;

    public FlashCardReader(Deck deck) {
        this.deck = deck;
    }

    /**
     * Advances to and retrieves the next card in the deck.
     *
     * @throws DeckIndexOutOfBoundsException if already on the last card
     */
    public void getNextCard() throws DeckIndexOutOfBoundsException, EmptyDeckException {

        int numFlashCards = deck.getCards().size();
        if (numFlashCards == 0) {
            throw new EmptyDeckException();
        }
        // -1: Array is 0-indexed.
        if (deck.getCurrCardIndex() == numFlashCards - 1) {
            throw new DeckIndexOutOfBoundsException();
        }

        deck.incrementCurrCardIndex();
    }

    /**
     * Moves backward to and retrieves the previous card in the deck.
     *
     * @throws DeckIndexOutOfBoundsException if already on the first card
     */
    public void getPreviousCard() throws DeckIndexOutOfBoundsException, EmptyDeckException {

        if (deck.getCards().isEmpty()) {
            throw new EmptyDeckException();
        }
        if (deck.getCurrCardIndex() == 0) {
            throw new DeckIndexOutOfBoundsException();
        }

        deck.decrementCurrCardIndex();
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

    public List<FlashCard> getCards() {
        return this.deck.getCards();
    }

    /** @return the position of the card in the deck, or -1 if it isn't in the deck */
    public int getCardIndex(FlashCard card) {
        return this.deck.getCards().indexOf(card);
    }

    public Deck getDeck() {
        return this.deck;
    }

    public FlashCard getCard(int index) { return this.deck.getCard(index); }

}
