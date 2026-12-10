package comp3350.kaiwe.presentation.model;

import android.content.Context;
import android.text.InputFilter;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import comp3350.kaiwe.logic.deck.DeckWriter;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.presentation.interfaces.IDeckCreator;
import comp3350.kaiwe.presentation.interfaces.IDeckSelector;

/**
 * DeckCreator is responsible for the display and gathering
 * of input for new decks
 */

public class DeckCreator implements IDeckCreator {

    private final static int MAX_DECK_NAME_LENGTH = 20;

    @Override
    public void showCreateDeckDialog(Context context, IDeckSelector.OnDeckSelectedListener listener, DeckWriter writer) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Create New Deck");

        EditText input = new EditText(context);
        input.setFilters(new InputFilter[] {
                new InputFilter.LengthFilter(MAX_DECK_NAME_LENGTH)
        });
        input.setHint("Deck Name");
        builder.setView(input);

        builder.setPositiveButton("Create", (dialog, which) -> {
            String deckName = input.getText().toString().trim();

            if (!deckName.isEmpty()) {
                Deck newDeck = writer.addDeck(deckName);
                if (newDeck != null) {
                    if (listener != null) {
                        listener.onDeckSelected();
                    }
                    Toast.makeText(context, "Deck created and selected: " + deckName, Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(context, "Deck name cannot be empty", Toast.LENGTH_SHORT).show();
            }

        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }
}
