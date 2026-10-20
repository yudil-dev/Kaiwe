package comp3350.kaiwe.logic;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

/**
 * Logic for manipulating flash cards inside of decks.
 */
public class AccessFlashCards {

    private final Deck deck;

    public AccessFlashCards(final Deck deck) {
        this.deck = deck;
    }

    /**
     * Adds a card to deck
     * @param prompt Prompt to be answered
     * @param answer Answer to prompt
     * @throws EmptyPromptException If Prompt is empty
     */
    public void addCard(String prompt, String answer) throws EmptyPromptException, EmptyAnswerException {
        FlashCard newCard = new FlashCard(prompt, answer);
        deck.getCards().add(newCard);
    }

    /**
     * Changes the values of both the prompt and answer
     * @param card Card to edit
     * @param newPrompt New prompt for the card
     * @param newAnswer New answer for the prompt
     * @throws EmptyPromptException If newPrompt is empty
     */
    public void editCard(FlashCard card, String newPrompt, String newAnswer) throws EmptyPromptException, EmptyAnswerException {
        card.setPrompt(newPrompt);
        card.setAnswer(newAnswer);
    }

    /**
     * Removes an already specified card from the deck
     * @param card Card to be removed.
     */
    public void removeCard(FlashCard card){
        deck.getCards().remove(card);
    }
}
