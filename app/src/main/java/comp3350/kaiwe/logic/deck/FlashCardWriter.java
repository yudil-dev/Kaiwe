package comp3350.kaiwe.logic.deck;

import comp3350.kaiwe.logic.exceptions.EmptyDeckNameException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;

/**
 * Logic for manipulating flash cards inside of decks.
 */
public class FlashCardWriter {

    private final Deck deck;
    private IFlashCardPersistence persistence;

    public FlashCardWriter(final Deck deck, IFlashCardPersistence persistence) {
        this.persistence = persistence;
        this.deck = deck;
    }

    /**
     * Adds a card to deck
     * @param prompt Prompt to be answered
     * @param answer Answer to prompt
     * @throws EmptyPromptException If Prompt is empty
     * @throws EmptyAnswerException If Answer is empty
     */
    public void addCard(String prompt, String answer, int id) throws EmptyPromptException, EmptyAnswerException {
        FlashCard newCard = new FlashCard(prompt, answer, id);
        deck.addCard(newCard);
        newCard.setID(persistence.saveFlashCard(deck, newCard));
    }

    /**
     * Adds a card to deck
     * @param prompt Prompt to be answered
     * @param answer Answer to prompt
     * @throws EmptyPromptException If Prompt is empty
     * @throws EmptyAnswerException If Answer is empty
     */
    public void updateCard(int editingIndex, String prompt, String answer) throws EmptyPromptException, EmptyAnswerException {
        int id = deck.getCard(editingIndex).getID();
        FlashCard newCard = new FlashCard(prompt, answer, id);
        deck.updateCard(editingIndex, newCard);
        persistence.updateFlashCard(newCard);
    }

    /**
     * Removes a card from a deck
     * @param index index of card to be removed
     */
    public void removeCard(int index) {
        FlashCard toRemove = deck.getCard(index);
        deck.removeCard(index);
        persistence.deleteFlashCard(toRemove);
    }

    public void updateDeckName(String name) throws EmptyDeckNameException{
        if (name == null || name.isEmpty()) {
            throw new EmptyDeckNameException();
        }
        deck.setName(name);
    }
}
