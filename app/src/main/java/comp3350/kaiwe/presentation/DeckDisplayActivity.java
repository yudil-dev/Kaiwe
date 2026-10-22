package comp3350.kaiwe.presentation;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;


import com.google.android.material.bottomnavigation.BottomNavigationView;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.logic.DeckManager;
import comp3350.kaiwe.logic.exceptions.DeckIndexOutOfBoundsException;
import comp3350.kaiwe.objects.FlashCard;


/**
 * Activity responsible for displaying an active deck session and coordinating
 * card navigation between the logic layer ({@link DeckManager}) and the embedded
 * card presentation ({@link FlashCardFragment}).
 */
public class DeckDisplayActivity extends AppCompatActivity {

    DeckManager deckManager;
    AppManager appManager;

    TextView deckNameTextView;
    Button nextButton;
    Button previousButton;
    private TextView cardCounterTextView;



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deck_display);

        appManager = (AppManager) getApplicationContext();

        if (handleInitError()) {
            return;
        }

        deckManager = appManager.getDeckManager();

        //Bind the activity elements with xml elements
        deckNameTextView = findViewById(R.id.deck_name);
        deckNameTextView.setText(deckManager.getName());

        cardCounterTextView = findViewById(R.id.card_counter);
        updateCardCounter();

        nextButton = findViewById(R.id.next_button);
        nextButton.setOnClickListener(v -> showNextCard());

        previousButton = findViewById(R.id.previous_button);
        previousButton.setOnClickListener(v -> showPreviousCard());

        BottomNavigationView navigationBar = findViewById(R.id.navigationBarPractice);
        navigationBar.setSelectedItemId(R.id.nav_practice);
        NavigationBarController.enableNavigationBar(this, navigationBar, R.id.nav_practice,
                R.id.nav_manage_cards, R.id.nav_pomodoro_timer, R.id.nav_practice);
    }

    /**
     * Advances to the subsequent card in the deck and refreshes the UI.
     * Displays a boundary notification if the user is already on the final card.
     */
    private void showNextCard() {
        try {
            FlashCard next = deckManager.getNextCard();
            notifyFragmentCardChanged();
            updateCardCounter();
        } catch (DeckIndexOutOfBoundsException e) {
            showWarning("You have reached the end of the deck");
        }
    }

    /**
     * Navigates back to the preceding card in the deck and refreshes the UI.
     * Displays a boundary notification if the user is already on the first card.
     */
    private void showPreviousCard() {
        try {
            FlashCard prev = deckManager.getPreviousCard();
            notifyFragmentCardChanged();
            updateCardCounter();
        } catch (DeckIndexOutOfBoundsException e) {
            showWarning("You are already at the first card");
        }
    }

    /**
     * Locates the active child {@link FlashCardFragment} within its layout container
     * and instructs it to reload its view model and state for the newly selected card.
     */
    private void notifyFragmentCardChanged() {

        FlashCardFragment fragment = (FlashCardFragment) getSupportFragmentManager()
                .findFragmentById(R.id.flashcard_container);

        if (fragment != null && fragment.isAdded()) {
            fragment.refreshCurrentCard();
        }
    }

    private void showWarning(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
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
            new AlertDialog.Builder(this)
                    .setTitle("Initialization Error")
                    .setMessage("Failed to Initialize App")
                    .setPositiveButton("Exit", (dialog, which) -> finish())
                    .setCancelable(false)
                    .show();
        }

        return hasError;
    }

    private void updateCardCounter() {
        String counterText = deckManager.getCurrentCardNumber() + " / " + deckManager.getTotalCardCount();
        cardCounterTextView.setText(counterText);
    }
}
