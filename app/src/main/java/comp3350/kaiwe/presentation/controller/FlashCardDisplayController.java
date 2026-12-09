package comp3350.kaiwe.presentation.controller;

import comp3350.kaiwe.logic.deck.DeckPracticeManager;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.presentation.interfaces.IFlashCardDisplay;

/**
 * Controller mediating interactions between the flashcard presentation layer
 * ({@link IFlashCardDisplay} and {@link DeckPracticeManager}).
 */
public class FlashCardDisplayController {

    private DeckPracticeManager practiceManager;
    private final IFlashCardDisplay view;

    /**
     * Constructs a controller bound to a specific display view and card manager.
     *
     * @param view the display interface implemented by the UI component
     */
    public FlashCardDisplayController(IFlashCardDisplay view, DeckPracticeManager deckPracticeManager) {
        this.view = view;
        this.practiceManager = deckPracticeManager;
    }

    /**
     * Initializes the view state by presenting the prompt for the current card.
     */
    public void init() {
        view.setPrompt(practiceManager.getCurrPrompt());
    }

    /**
     * Handles the user action to reveal the hidden solution,
     * fetching the answer from the logic layer and displaying it in the view.
     */
    public void onRevealAnswerClicked() {
        view.toggleAnswer(practiceManager.getCurrAnswer(), practiceManager.getCurrPrompt());
    }

    // Alerts the practice manager that a card is known
    public void onMarkKnownClicked() {
        try {
            this.practiceManager.currCardMarkedAsKnown();
        } catch (EmptyAnswerException | EmptyPromptException e) {
            view.showMessage("Error marking the card as known");
        }

    }
}
