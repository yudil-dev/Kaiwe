package comp3350.kaiwe.logic;

import comp3350.kaiwe.objects.Deck;

public class DeckPracticeManager {

    private UserManager userManager;
    private FlashCardReader flashCardReader;
    private final Deck originalDeck;
    private Deck currDeck;

    public DeckPracticeManager(UserManager userManager) {
        this.userManager = userManager;
        this.originalDeck = userManager.getCurrDeck();
        this.flashCardReader = new FlashCardReader(currDeck);
    }

    public void resetDeck() {
        this.currDeck = this.originalDeck.copy();
    }

    public FlashCardReader getCurrFlashCardReader() {
        return new FlashCardReader(currDeck);
    }
}
