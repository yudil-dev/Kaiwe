package comp3350.kaiwe.presentation;

import comp3350.kaiwe.logic.FlashCardManager;

/**
 * Controller mediating interactions between the flashcard presentation layer
 * ({@link IFlashCardDisplay}) and the underlying business logic ({@link FlashCardManager}).
 */
public class FlashCardDisplayController {
    private final IFlashCardDisplay view;
    private final FlashCardManager flashCardManager;


    /**
     * Constructs a controller bound to a specific display view and card manager.
     *
     * @param view             the display interface implemented by the UI component
     * @param flashCardManager the logic manager providing card content
     */
    public FlashCardDisplayController(IFlashCardDisplay view, FlashCardManager flashCardManager) {
        this.view = view;
        this.flashCardManager = flashCardManager;
    }

    /**
     * Initializes the view state by presenting the prompt for the current card.
     */
    public void init() {
        view.setPrompt(flashCardManager.getPrompt());
    }

    /**
     * Handles the user action to reveal the hidden solution,
     * fetching the answer from the logic layer and displaying it in the view.
     */
    public void onRevealAnswerClicked() {
        view.toggleAnswer(flashCardManager.getAnswer(), flashCardManager.getPrompt());
    }
}
