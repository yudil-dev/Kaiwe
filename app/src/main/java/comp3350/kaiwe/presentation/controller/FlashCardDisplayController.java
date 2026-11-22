package comp3350.kaiwe.presentation.controller;

import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.presentation.IFlashCardDisplay;

/**
 * Controller mediating interactions between the flashcard presentation layer
 * ({@link IFlashCardDisplay}) and the underlying object({@link FlashCard}).
 */
public class FlashCardDisplayController {
    private final IFlashCardDisplay view;
    private final FlashCard flashCard;


    /**
     * Constructs a controller bound to a specific display view and card manager.
     *
     * @param view             the display interface implemented by the UI component
     * @param flashCard the logic manager providing card content
     */
    public FlashCardDisplayController(IFlashCardDisplay view, FlashCard flashCard) {
        this.view = view;
        this.flashCard = flashCard;
    }

    /**
     * Initializes the view state by presenting the prompt for the current card.
     */
    public void init() {
        view.setPrompt(flashCard.getPrompt());
        view.setCardKnown(flashCard.isKnown());
    }

    /**
     * Handles the user action to reveal the hidden solution,
     * fetching the answer from the logic layer and displaying it in the view.
     */
    public void onRevealAnswerClicked() {
        view.toggleAnswer(flashCard.getAnswer(), flashCard.getPrompt());
    }

    public void onMarkKnownClicked() {
        flashCard.setKnown(!flashCard.isKnown()); // Toggles known/unknown (or setKnown(true) if one-way)
        view.setCardKnown(flashCard.isKnown());
    }
}
