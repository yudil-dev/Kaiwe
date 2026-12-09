package comp3350.kaiwe.presentation.model;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.logic.deck.DeckPracticeManager;
import comp3350.kaiwe.logic.deck.FlashCardReader;
import comp3350.kaiwe.presentation.controller.FlashCardDisplayController;
import comp3350.kaiwe.presentation.interfaces.IFlashCardDisplay;

/**
 * Fragment responsible for rendering an individual flashcard view, displaying
 * the prompt, handling the reveal action, and showing the hidden answer.
 * Implements {@link IFlashCardDisplay} to allow decoupling from {@link FlashCardDisplayController}.
 */
public class FlashCardFragment extends Fragment implements IFlashCardDisplay {
    private FlashCardDisplayController controller;
    private TextView promptTextView;
    private Button toggleAnswerButton;
    private Button markKnownButton;

    public FlashCardFragment() {
        super(R.layout.fragment_flashcard_display);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        this.promptTextView = view.findViewById(R.id.prompt_text);
        this.toggleAnswerButton = view.findViewById(R.id.reveal_answer_button);

        toggleAnswerButton.setOnClickListener(v -> controller.onRevealAnswerClicked());

        markKnownButton = view.findViewById(R.id.buttonKnown);
        markKnownButton.setOnClickListener(v -> controller.onMarkKnownClicked());

        setupController();
    }

    /**
     * Displays the answer on the screen and makes the view visible.
     *
     * @param answer the answer text to reveal
     */
    public void toggleAnswer(String answer, String prompt) {

        if (this.toggleAnswerButton.getText().equals(getString(R.string.reveal_answer))) {
            this.promptTextView.setText(answer);
            this.toggleAnswerButton.setText(R.string.show_prompt);
        }
        else {
            this.setPrompt(prompt);
        }
    }

    /**
     * Sets the card prompt question and ensures the answer view is hidden.
     *
     * @param prompt the prompt text to display
     */
    public void setPrompt(String prompt) {
        promptTextView.setText(prompt);
        toggleAnswerButton.setText(R.string.reveal_answer);
    }

    /**
     * Instantiates the controller with the current card data from {@link AppManager}
     * and triggers initial display setup.
     */
    private void setupController() {
        DeckDisplayFragment fragment = (DeckDisplayFragment) getParentFragment();
        if (fragment != null) {
            DeckPracticeManager deckPracticeManager = fragment.getDeckPracticeManager();
            FlashCardReader flashCardReader = deckPracticeManager.getCurrFlashCardReader();
            controller = new FlashCardDisplayController(this, deckPracticeManager);

            if (flashCardReader.getTotalCardCount() == 0) {
                displayNoCards();
                return;
            }

            controller = new FlashCardDisplayController(this, deckPracticeManager);
            controller.init();
            toggleAnswerButton.setVisibility(VISIBLE);
            markKnownButton.setVisibility(VISIBLE);
        }
    }

    /**
     * Refreshes the fragment's UI and controller when the parent activity
     * changes the active card index.
     */
    public void refreshCurrentCard() {
        setupController();
    }

    /*
    Ensure screen represents correct state of no cards
     */
    public void displayNoCards() {
        toggleAnswerButton.setVisibility(GONE);
        promptTextView.setText(R.string.NoCardsRemaining);
        markKnownButton.setVisibility(GONE);
    }

    /**
     * Shows the user the relevant issue to be addressed.
     * @param message to be shown to the user
     */
    public void showMessage(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }
}
