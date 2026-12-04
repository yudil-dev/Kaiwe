package comp3350.kaiwe.presentation.model;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.logic.DeckPracticeManager;
import comp3350.kaiwe.presentation.IDeckSelectorV2;
import comp3350.kaiwe.presentation.controller.PracticeTabDeckSelector;
import comp3350.kaiwe.utility.observer.Observer;
import comp3350.kaiwe.R;
import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.logic.FlashCardReader;
import comp3350.kaiwe.logic.exceptions.DeckIndexOutOfBoundsException;
import comp3350.kaiwe.logic.exceptions.EmptyDeckException;

/**
 * DeckDisplayFragment
 * Responsible for the current state of the view of a practice deck
 */

public class DeckDisplayFragment extends Fragment implements Observer {

    private FlashCardReader flashcardReader;
    private DeckPracticeManager deckPracticeManager;
    private AppManager appManager;

    private Button deckNameButton;
    private ImageButton nextButton;
    private ImageButton previousButton;
    private TextView cardCounterTextView;


    public DeckDisplayFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_deck_display, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        appManager = (AppManager) requireContext().getApplicationContext();

        if (handleInitError()) {
            return;
        }

        try {
            deckPracticeManager = ((AppManager) requireContext().getApplicationContext()).getDeckPracticeManager();
            deckPracticeManager.registerObserver(this);
            flashcardReader = deckPracticeManager.getCurrFlashCardReader();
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
        }

        //Bind the activity elements with xml elements
        deckNameButton = view.findViewById(R.id.deck_name);
        if (deckNameButton != null) {
            String flashcardReaderName = flashcardReader.getDeckName() + " ▾";
            deckNameButton.setText(flashcardReaderName);
            deckNameButton.setOnClickListener(v -> {
                IDeckSelectorV2 deckSelector = new PracticeTabDeckSelector(this.deckPracticeManager);
                deckSelector.showDeckSelectorBottomSheet(requireContext(), appManager);});
        }

        cardCounterTextView = view.findViewById(R.id.card_counter);
        updateCardCounter();
        updateStreakDisplay();

        nextButton = view.findViewById(R.id.next_button);
        nextButton.setOnClickListener(v -> showNextCard());

        previousButton = view.findViewById(R.id.previous_button);
        previousButton.setOnClickListener(v -> showPreviousCard());

        Button resetDeckButton = view.findViewById(R.id.buttonReset);

        resetDeckButton.setOnClickListener(v -> resetDeck());
    }

    /**
     * updates the UI element displaying the user's current streak number
     */
    public void updateStreakDisplay() {
        if (getView() != null && appManager != null && appManager.getUser() != null) {
            TextView streakTextView = getView().findViewById(R.id.streak_id);
            if (streakTextView != null) {
                int streak = appManager.getUser().getStreak();
                streakTextView.setText(String.valueOf(streak));
            }
        }
    }

    /**
     * Synchronizes the practice view's reader and flashcardWriter with the currently active deck
     * when navigating back to the practice tab via bottom navigation.
     */
    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!hidden && appManager != null) {
                flashcardReader = deckPracticeManager.getCurrFlashCardReader();

            if (deckNameButton != null) {
                String deckName = flashcardReader.getDeckName() + " ▾";
                deckNameButton.setText(deckName);
            }
            updateCardCounter();
            updateStreakDisplay();
            update();
            notifyFragmentCardChanged();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (appManager != null) {
            flashcardReader = deckPracticeManager.getCurrFlashCardReader();
            if (deckNameButton != null) {
                String deckName = flashcardReader.getDeckName() + " ▾";
                deckNameButton.setText(deckName);
            }
            updateCardCounter();
            updateStreakDisplay();
            update();
        }
    }

    public DeckPracticeManager getDeckPracticeManager() {
        return this.deckPracticeManager;
    }

    public void updateDeck() {
        notifyFragmentCardChanged();
        updateCardCounter();
        showButtons();
    }

    /**
     * Advances to the subsequent card in the deck and refreshes the UI.
     * Displays a boundary notification if the user is already on the final card.
     */
    private void showNextCard() {
        try {
            flashcardReader = this.deckPracticeManager.getCurrFlashCardReader();
            flashcardReader.getNextCard();
            notifyFragmentCardChanged();
            updateCardCounter();
        } catch (DeckIndexOutOfBoundsException e) {
            showWarning("You have reached the end of the deck");
        } catch (EmptyDeckException e) {
            hideButtons();
            notifyFragmentNoCardsRemaining();
            cardCounterTextView.setText("0/0");
        }
    }

    /*
    Removes practice buttons from user view
     */
    private void hideButtons() {
        nextButton.setVisibility(INVISIBLE);
        previousButton.setVisibility(INVISIBLE);
    }

    private void showButtons() {
        nextButton.setVisibility(VISIBLE);
        previousButton.setVisibility(VISIBLE);
    }

    // Restart deck session, alerting the user if there are no cards that
    // can be studied in the deck
    private void resetDeck() {
        try {
            this.deckPracticeManager.resetDeck();
        } catch (EmptyDeckException e) {
            String message = "There are no cards in the original deck.";
            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Alerts the flash card fragment that no cards remain to be studied
     */
    private void notifyFragmentNoCardsRemaining() {
        FlashCardFragment fragment = (FlashCardFragment) getChildFragmentManager()
                .findFragmentById(R.id.flashcard_container);

        if (fragment != null && fragment.isAdded()) {
            fragment.displayNoCards();
        }
    }

    /**
     * Navigates back to the preceding card in the deck and refreshes the UI.
     * Displays a boundary notification if the user is already on the first card.
     */
    private void showPreviousCard() {
        try {
            flashcardReader = this.deckPracticeManager.getCurrFlashCardReader();
            flashcardReader.getPreviousCard();
            notifyFragmentCardChanged();
            updateCardCounter();
        } catch (DeckIndexOutOfBoundsException e) {
            showWarning("You are already at the first card");
        } catch (EmptyDeckException e) {
            hideButtons();
            notifyFragmentNoCardsRemaining();
        }
    }

    /**
     * Locates the active child {@link FlashCardFragment} within its layout container
     * and instructs it to reload its view model and state for the newly selected card.
     */
    private void notifyFragmentCardChanged() {

        FlashCardFragment fragment = (FlashCardFragment) getChildFragmentManager()
                .findFragmentById(R.id.flashcard_container);

        if (fragment != null && fragment.isAdded()) {
            fragment.refreshCurrentCard();
        }
    }

    private void showWarning(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }

    /**
     * Checks if the application encountered an initialization failure.
     * Displays a blocking alert dialog and exits the activity if an error exists.
     *
     * @return true if an initialization error occurred, false otherwise
     */
    private boolean handleInitError() {

        boolean hasError = appManager.hasInitError();

        if (hasError) {
            new AlertDialog.Builder(requireContext())
                    .setTitle("Initialization Error")
                    .setMessage("Failed to Initialize App")
                    .setPositiveButton("Exit", (dialog, which) -> requireActivity().finish())
                    .setCancelable(false)
                    .show();
        }

        return hasError;
    }

    public void updateCardCounter() {
        flashcardReader = this.deckPracticeManager.getCurrFlashCardReader();
        // +1: Internal object is 0-indexed
        String counterText = (flashcardReader.getCurrCardIndex() + 1) + " / " + flashcardReader.getTotalCardCount();
        cardCounterTextView.setText(counterText);
    }

    /**
     * Refresh state of screen upon notification that alterations
     * have been made
     */
    public void update() {
        flashcardReader = this.deckPracticeManager.getCurrFlashCardReader();
        if (deckNameButton != null) {
            String deckName = flashcardReader.getDeckName() + " ▾";
            deckNameButton.setText(deckName);
        }
        if (flashcardReader.getTotalCardCount() == 0) {
            hideButtons();
            notifyFragmentNoCardsRemaining();
            cardCounterTextView.setText("0 / 0");
        } else {
            updateDeck();
        }
    }
}
