package comp3350.kaiwe.presentation.controller;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.google.android.material.bottomsheet.BottomSheetDialog;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.logic.deck.DeckWriter;
import comp3350.kaiwe.logic.exceptions.DeckNotInUserException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.logic.exceptions.UserDeckNotSelectedException;
import comp3350.kaiwe.presentation.ErrorMessageHelper;
import comp3350.kaiwe.presentation.interfaces.IDeckSelector;

/**
 * DeckSelector
 * Concrete implementation of {@link IDeckSelector} handling deck selection bottom sheets
 * and deck creation dialogs.
 */
public class DeckSelector implements IDeckSelector {

    private DeckWriter writer;

    public DeckSelector(DeckWriter writer) {
        super();
        this.writer = writer;
    }

    @Override
    public void showDeckSelectorBottomSheet(Context context, AppManager appManager, OnDeckSelectedListener listener) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context);
        View sheetView = LayoutInflater.from(context).inflate(R.layout.dialog_deck_selector, null);
        bottomSheetDialog.setContentView(sheetView);

        ListView deckListView = sheetView.findViewById(R.id.deckListView);
        Button createDeckButton = sheetView.findViewById(R.id.createDeckButton);
        EditText searchEditText = sheetView.findViewById(R.id.searchEditText);

        List<Deck> decks = new ArrayList<>(appManager.getSessionManager().getDecks());
        List<String> deckNames = new ArrayList<>();
        for (Deck d : decks) {
            deckNames.add(d.getName());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                context,
                android.R.layout.simple_list_item_1,
                deckNames
        );
        deckListView.setAdapter(adapter);

        SearchHelper.setupSearch(searchEditText, query -> adapter.getFilter().filter(query));

        deckListView.setOnItemClickListener((parent, view1, position, id) -> {
            String selectedDeckName = (String) parent.getItemAtPosition(position);
            Deck foundDeck = null;
            for (Deck d : decks) {
                if (d.getName().equals(selectedDeckName) && decks.indexOf(d) == position) {
                    foundDeck = d;
                    break;
                }
            }
            if (foundDeck != null) {
                try {
                    appManager.getSessionManager().selectDeck(foundDeck);
                } catch (DeckNotInUserException | UserNotLoggedInException e) {
                    ErrorMessageHelper.displayError(context, "No Deck has been selected!");
                }
                if (listener != null) {
                    try {
                        listener.onDeckSelected(foundDeck);
                    } catch (UserDeckNotSelectedException | UserNotLoggedInException e) {
                        ErrorMessageHelper.displayError(context, "Error loading user and deck.");
                    }
                }
            }
            bottomSheetDialog.dismiss();
        });

        if (createDeckButton != null) {
            createDeckButton.setOnClickListener(v -> {
                bottomSheetDialog.dismiss();
                showCreateDeckDialog(context, appManager, listener);
            });
        }

        bottomSheetDialog.show();
    }

    @Override
    public void showCreateDeckDialog(Context context, AppManager appManager, OnDeckSelectedListener listener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Create New Deck");

        final EditText input = new EditText(context);
        input.setHint("Deck Name");
        builder.setView(input);

        builder.setPositiveButton("Create", (dialog, which) -> {
            String deckName = input.getText().toString().trim();

            try {
                if (!deckName.isEmpty()) {
                    Deck newDeck = writer.addDeck(deckName);
                    if (newDeck != null) {
                        if (listener != null) {
                            listener.onDeckSelected(newDeck);
                        }
                        Toast.makeText(context, "Deck created and selected: " + deckName, Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(context, "Deck name cannot be empty", Toast.LENGTH_SHORT).show();
                }
            } catch (UserDeckNotSelectedException | UserNotLoggedInException e) {
                ErrorMessageHelper.displayError(context, "Error loading deck from user.");
            }

        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }
}