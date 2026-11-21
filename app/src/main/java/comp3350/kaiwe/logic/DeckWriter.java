package comp3350.kaiwe.logic;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.Observer.Observable;
import comp3350.kaiwe.Observer.Observer;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;

/**
 * Logic for manipulating flash cards inside of decks.
 */
public class DeckWriter implements Observable {

    private final Deck deck;
    private IFlashCardPersistence persistence;
    private final List<Observer> observers;

    public DeckWriter(final Deck deck, IFlashCardPersistence persistence) {
        observers = new ArrayList<>();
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
        deck.getCards().add(newCard);
        persistence.addFlashCard(deck, newCard);
        notifyObservers();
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
        notifyObservers();
    }

    /**
     * Removes a card from a deck
     * @param index index of card to be removed
     */
    public void removeCard(int index) {
        FlashCard toRemove = deck.getCard(index);
        deck.removeCard(index);
        persistence.deleteFlashCard(toRemove);
        notifyObservers();
    }

    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }

    public void markCurrentCardKnown() {
        if (!deck.getCards().isEmpty()) {
            deck.getCurrCard().setKnown(true);
            notifyObservers();
        }
    }

    public void resetDeck() {
        deck.reset();
        notifyObservers();
    }

    public void unregisterObserver(Observer observer) {
        observers.remove(observer);
    }
}
