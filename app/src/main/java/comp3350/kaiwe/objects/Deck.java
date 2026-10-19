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
     * @param name
     * @param category
     */
    public Deck(String name, Category category){
        this.name = name;
        cards = new ArrayList<FlashCard>();
        this.category = category;
    }

    public ArrayList<FlashCard> getCards() {
        return cards;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDeckId() {
        return deckId;
    }

    public void setDeckId(int deckId) {
        this.deckId = deckId;
    }

    public Category getCategory() {
        return category;
    }

    /**
     * Adds a card to deck
     * @param prompt Prompt to be answered
     * @param answer Answer to prompt
     * @throws EmptyPromptException If Prompt is empty
     */
    public void addCard(String prompt, String answer) throws EmptyPromptException, EmptyAnswerException {
        FlashCard newCard = new FlashCard(prompt, answer);
        cards.add(newCard);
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
        cards.remove(card);
    }
}
