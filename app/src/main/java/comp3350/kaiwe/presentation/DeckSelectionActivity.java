package comp3350.kaiwe.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.objects.Deck;

/**
 * Displays available decks, allows creating decks, and opens card creation
 * for the deck selected by the user.
 */
public class DeckSelectionActivity extends AppCompatActivity {

    private AppManager appManager;
    private ArrayAdapter<String> deckAdapter;
    private final List<String> deckNames = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deck_selection);

        appManager = (AppManager) getApplicationContext();

        ListView deckList = findViewById(R.id.deckList);
        // Bind the deck-name list to the screen, then populate it from AppManager.
        deckAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, deckNames);
        deckList.setAdapter(deckAdapter);
        refreshDeckList();

        Button createDeckButton = findViewById(R.id.createDeckButton);
        createDeckButton.setOnClickListener(view -> showCreateDeckDialog());

        // Selecting a row makes that deck active and continues to the card form.
        deckList.setOnItemClickListener((parent, view, position, id) -> {
            String selectedDeckName = deckNames.get(position);
            if (appManager.selectDeck(selectedDeckName)) {
                startActivity(new Intent(this, CreateCardActivity.class));
            } else {
                showMessage("Unable to select this deck.");
            }
        });

        // Keep the Add Cards tab selected and wire the same destinations as other screens.
        BottomNavigationView navigationBar = findViewById(R.id.navigationBarDeckSelection);
        navigationBar.setSelectedItemId(R.id.nav_manage_cards);
        NavigationBarController.enableNavigationBar(this, navigationBar,
                R.id.nav_practice, R.id.nav_manage_cards,
                R.id.nav_pomodoro_timer, R.id.nav_manage_cards);
    }

    /** Rebuilds the visible names from the current deck collection. */
    private void refreshDeckList() {
        deckNames.clear();
        for (Deck deck : appManager.getDecks()) {
            deckNames.add(deck.getName());
        }
        deckAdapter.notifyDataSetChanged();
    }

    /** Prompts for a deck name and reports invalid or duplicate names. */
    private void showCreateDeckDialog() {
        EditText nameInput = new EditText(this);
        nameInput.setSingleLine(true);
        nameInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);
        nameInput.setHint(R.string.deck_name_hint);

        new AlertDialog.Builder(this)
                .setTitle(R.string.create_deck)
                .setView(nameInput)
                .setNegativeButton(android.R.string.cancel, null)
                .setPositiveButton(R.string.create, (dialog, which) -> {
                    String name = nameInput.getText().toString().trim();
                    if (appManager.createDeck(name)) {
                        refreshDeckList();
                    } else {
                        showMessage(getString(R.string.deck_name_invalid_or_exists));
                    }
                })
                .show();
    }

    /** Shows brief feedback for an unsuccessful deck action. */
    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
