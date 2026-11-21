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
import comp3350.kaiwe.utility.observer.Observer;
import comp3350.kaiwe.R;
import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.logic.DeckWriter;
import comp3350.kaiwe.logic.FlashCardReader;
import comp3350.kaiwe.logic.FlashCardWriter;
import comp3350.kaiwe.logic.exceptions.DeckIndexOutOfBoundsException;
import comp3350.kaiwe.logic.exceptions.EmptyDeckException;
import comp3350.kaiwe.persistence.exceptions.UserDeckNotSelectedException;
import comp3350.kaiwe.presentation.controller.DeckSelector;
import comp3350.kaiwe.presentation.IDeckSelector;

/**
 * DeckDisplayFragment
 * Responsible for the current state of the view of a practice deck
 */

public class DeckDisplayFragment extends Fragment implements Observer {

    private FlashCardReader flashcardReader;
    private FlashCardWriter flashcardWriter;
    private DeckWriter deckWriter;
    private AppManager appManager;

    private Button deckNameButton;
    private ImageButton nextButton;
    private ImageButton previousButton;
    private Button resetDeckButton;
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
            flashcardReader = appManager.getCurrFlashCardReader();
            flashcardWriter = appManager.getCurrFlashCardWriter();
            deckWriter = appManager.getCurrDeckWriter();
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

        flashcardReader.getDeck().registerObserver(this);

        //Bind the activity elements with xml elements
        deckNameButton = view.findViewById(R.id.deck_name);
        if (deckNameButton != null) {
            deckNameButton.setText(flashcardReader.getDeckName() + " ▾");
            deckNameButton.setOnClickListener(v -> {
                IDeckSelector deckSelector = new DeckSelector(deckWriter);
                deckSelector.showDeckSelectorBottomSheet(requireContext(), appManager, selectedDeck -> {

                    if (flashcardReader != null && flashcardReader.getDeck() != null) {
                        flashcardReader.getDeck().unregisterObserver(this);
                    }

                    try {
                        flashcardReader = appManager.getCurrFlashCardReader();
                        flashcardWriter = appManager.getCurrFlashCardWriter();
                    } catch (UserNotLoggedInException | UserDeckNotSelectedException e) {
                        throw new RuntimeException(e);
                    }

                    flashcardReader.getDeck().registerObserver(this);

                    if (deckNameButton != null) {
                        deckNameButton.setText(flashcardReader.getDeckName() + " ▾");
                    }

                    updateCardCounter();
                    update();
                    notifyFragmentCardChanged();
                });
            });
        }

        cardCounterTextView = view.findViewById(R.id.card_counter);
        updateCardCounter();

        nextButton = view.findViewById(R.id.next_button);
        nextButton.setOnClickListener(v -> showNextCard());

        previousButton = view.findViewById(R.id.previous_button);
        previousButton.setOnClickListener(v -> showPreviousCard());

        resetDeckButton = view.findViewById(R.id.buttonReset);

        //change this to deckWriter.notifyAll();
        resetDeckButton.setOnClickListener(v -> flashcardWriter.resetDeck());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (flashcardWriter != null) {
            flashcardReader.getDeck().unregisterObserver(this);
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
            if (flashcardWriter != null) {
                flashcardReader.getDeck().unregisterObserver(this);
            }
            try {
                flashcardReader = appManager.getCurrFlashCardReader();
                flashcardWriter = appManager.getCurrFlashCardWriter();
            } catch (UserNotLoggedInException e) {
                throw new RuntimeException(e);
            } catch (UserDeckNotSelectedException e) {
                throw new RuntimeException(e);
            }

            flashcardReader.getDeck().registerObserver(this);
            if (deckNameButton != null) {
                deckNameButton.setText(flashcardReader.getDeckName() + " ▾");
            }
            updateCardCounter();
            update();
            notifyFragmentCardChanged();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (appManager != null) {
            if (flashcardWriter != null) {
                flashcardReader.getDeck().unregisterObserver(this);
            }
            try {
                flashcardReader = appManager.getCurrFlashCardReader();
                flashcardWriter = appManager.getCurrFlashCardWriter();
            } catch (UserNotLoggedInException e) {
                throw new RuntimeException(e);
            } catch (UserDeckNotSelectedException e) {
                throw new RuntimeException(e);
            }

            flashcardReader.getDeck().registerObserver(this);
            if (deckNameButton != null) {
                deckNameButton.setText(flashcardReader.getDeckName() + " ▾");
            }
            updateCardCounter();
            update();
        }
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
        // +1: Internal object is 0-indexed
        String counterText = (flashcardReader.getCurrCardIndex() + 1) + " / " + flashcardReader.getTotalCardCount();
        cardCounterTextView.setText(counterText);
    }

    public void update() {
        if (flashcardReader.getTotalCardCount() == 0) {
            hideButtons();
            notifyFragmentNoCardsRemaining();
            cardCounterTextView.setText("0 / 0");
        } else {
            updateDeck();
        }
    }

}
