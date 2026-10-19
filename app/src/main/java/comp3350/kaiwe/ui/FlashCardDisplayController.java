package comp3350.kaiwe.ui;

import comp3350.kaiwe.logic.FlashCardManager;

public class FlashCardDisplayController {
    private final IFlashCardDisplay view;
    private final FlashCardManager flashCardManager;

    public FlashCardDisplayController(IFlashCardDisplay view, FlashCardManager flashCardManager) {
        this.view = view;
        this.flashCardManager = flashCardManager;
    }

    public void init() {
        view.showPrompt(flashCardManager.getPrompt());
    }

    public void onRevealAnswerClicked() {
        view.revealAnswer(flashCardManager.getAnswer());
    }
}
