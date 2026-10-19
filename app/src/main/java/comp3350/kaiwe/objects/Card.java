package comp3350.kaiwe.objects;

/**
 * Responsible for storing the data of a flash card (a set of prompt question, and the correct answer)
 */
public class Card {
    private int id;
    private int deckID;
    private String prompt;
    private String answer;

    public Card(int id, int DeckID, String prompt, String answer) {
        this.id = id;
        this.deckID = deckID;
        this.prompt = prompt;
        this.answer = answer;
    }

    public int getID() {return this.id;}
    public int getDeckID() {return this.deckID;}
    public String getPrompt() {return this.prompt;}
    public String getAnswer() {return this.answer;}
}
