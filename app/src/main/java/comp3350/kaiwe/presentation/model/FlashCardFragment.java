package comp3350.kaiwe.presentation.model;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.persistence.exceptions.UserDeckNotSelectedException;
import comp3350.kaiwe.presentation.controller.FlashCardDisplayController;
import comp3350.kaiwe.presentation.IFlashCardDisplay;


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

        try {
            setupController();
        } catch (UserDeckNotSelectedException e) {
            throw new RuntimeException(e);
        } catch (UserNotLoggedInException e) {
            throw new RuntimeException(e);
        }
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
    private void setupController() throws UserDeckNotSelectedException, UserNotLoggedInException {
        AppManager appManager = (AppManager) requireActivity().getApplicationContext();
        try {
            controller = new FlashCardDisplayController(this, appManager.getCurrFlashCardReader().getCurrentCard());
        } catch (UserNotLoggedInException e) {

            //If user somehow gets pasts the login screen and into the app, without logging in, app crashes
            new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                    .setTitle("Error")
                    .setMessage("No User Logged In!")
                    .setCancelable(false)
                    .setPositiveButton("OK", (dialog, which) -> {
                        throw new RuntimeException("No User Logged In!", e);
                    })
                    .show();
        } catch (UserDeckNotSelectedException e) {
            new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                    .setTitle("Error")
                    .setMessage("No Deck Selected!")
                    .setCancelable(false)
                    .setPositiveButton("OK", (dialog, which) -> {
                        throw new RuntimeException("No Deck has been selected!", e);
                    })
                    .show();
        }

        try {
            if (appManager.getCurrFlashCardReader().getTotalCardCount() == 0 || appManager.getCurrFlashCardReader().getCurrentCard() == null) {
                displayNoCards();
                return;
            }
        } catch (UserNotLoggedInException e) {
            throw new RuntimeException(e);
        } catch (UserDeckNotSelectedException e) {
            throw new RuntimeException(e);
        }
        controller = new FlashCardDisplayController(this, appManager.getCurrFlashCardReader().getCurrentCard());
        controller.init();
        toggleAnswerButton.setVisibility(VISIBLE);
        markKnownButton.setVisibility(VISIBLE);
    }

    /**
     * Refreshes the fragment's UI and controller when the parent activity
     * changes the active card index.
     */
    public void refreshCurrentCard() {
        try {
            setupController();
        } catch (UserDeckNotSelectedException e) {
            throw new RuntimeException(e);
        } catch (UserNotLoggedInException e) {
            throw new RuntimeException(e);
        }
    }

    public void displayNoCards() {
        toggleAnswerButton.setVisibility(INVISIBLE);
        promptTextView.setText(R.string.NoCardsRemaining);
        markKnownButton.setVisibility(INVISIBLE);
    }

    public void setCardKnown(boolean isKnown) {

        if (markKnownButton != null) {
            if (isKnown) {
                markKnownButton.setText(R.string.mark_unknown);
            } else {
                markKnownButton.setText(R.string.mark_known);
            }
        }

        View fragmentView = getView(); // Or view.findViewById(R.id.your_card_container_id)

        if (fragmentView != null) {
            fragmentView.setBackgroundResource(android.R.color.transparent);
        }

        if (getParentFragment() != null && getParentFragment().getView() != null) {

            View outerBackground = getParentFragment().getView();

            if (isKnown) {
                outerBackground.setBackgroundResource(R.color.card_known_green);
            } else {
                outerBackground.setBackgroundResource(R.color.mainBackground);
            }
        }
    }
}
