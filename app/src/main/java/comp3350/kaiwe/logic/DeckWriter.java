package comp3350.kaiwe.logic;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

/**
 * Logic for manipulating flash cards inside of decks.
 */
public class DeckWriter {

    private final Deck deck;
    public DeckWriter(final Deck deck) {
        this.deck = deck;
    }

    /**
     * Adds a card to deck
     * @param prompt Prompt to be answered
     * @param answer Answer to prompt
     * @throws EmptyPromptException If Prompt is empty
     * @throws EmptyAnswerException If Answer is empty
     */
    public void addCard(String prompt, String answer) throws EmptyPromptException, EmptyAnswerException {
        FlashCard newCard = new FlashCard(prompt, answer);
        deck.getCards().add(newCard);
    }

    /**
     * Adds a card to deck
     * @param prompt Prompt to be answered
     * @param answer Answer to prompt
     * @throws EmptyPromptException If Prompt is empty
     * @throws EmptyAnswerException If Answer is empty
     */
    public void updateCard(int editingIndex, String prompt, String answer) throws EmptyPromptException, EmptyAnswerException {
        FlashCard newCard = new FlashCard(prompt, answer);
        deck.updateCard(editingIndex, newCard);
    }

    /**
     * Removes a card from a deck
     * @param index index of card to be removed
     */
    public void removeCard(int index) {
        deck.removeCard(index);
    }


    public void markCurrentCardKnown() {
        if (!deck.getCards().isEmpty()) {
            deck.getCurrCard().setKnown(true);
        }
    }

    public void resetDeck() {
        deck.reset();
    }
}
