package comp3350.kaiwe.presentation.controller;

import static android.view.View.INVISIBLE;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import com.google.android.material.bottomsheet.BottomSheetDialog;

import java.util.ArrayList;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.logic.deck.DeckPracticeManager;
import comp3350.kaiwe.logic.exceptions.DeckNotInUserException;
import comp3350.kaiwe.presentation.interfaces.IPracticeTabDeckSelector;

/**
 * PracticeTabDeckSelector is a controller class that is responsible
 * for coordinating the display of the practice tab deck selection
 * with a DeckPracticeManager
 */

public class PracticeTabDeckSelector implements IPracticeTabDeckSelector {

    private DeckPracticeManager deckPracticeManager;

    public PracticeTabDeckSelector(DeckPracticeManager deckPracticeManager) {
        this.deckPracticeManager = deckPracticeManager;
    }

    // Display the select deck screen and set up listeners
    @Override
    public void showDeckSelectorBottomSheet(Context context, AppManager appManager) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context);
        View sheetView = LayoutInflater.from(context).inflate(R.layout.dialog_deck_selector, null);
        bottomSheetDialog.setContentView(sheetView);

        ListView deckListView = sheetView.findViewById(R.id.deckListView);
        Button createDeckButton = sheetView.findViewById(R.id.createDeckButton);
        EditText searchEditText = sheetView.findViewById(R.id.searchEditText);

        // Hide create deck button as it isn't relevant for the practice tab
        createDeckButton.setVisibility(INVISIBLE);

        ArrayList<String> allDeckNames = this.deckPracticeManager.getAllDeckNames();

        // Show list of decks
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                context,
                android.R.layout.simple_list_item_1,
                allDeckNames
        );
        deckListView.setAdapter(adapter);

        SearchHelper.setupSearch(searchEditText, query -> adapter.getFilter().filter(query));

        // Set up listener for when a deck is selected
        deckListView.setOnItemClickListener((parent, view1, position, id) -> {
            String selectedDeckName = (String) parent.getItemAtPosition(position);
            int originalIndex = allDeckNames.indexOf(selectedDeckName);
            if (originalIndex != -1) {
                try {
                    this.deckPracticeManager.selectNewDeck(position);
                }
                catch (DeckNotInUserException e) {
                    Toast.makeText(adapter.getContext(), "Deck selection did not work.", Toast.LENGTH_SHORT).show();
                }
            }

            bottomSheetDialog.dismiss();
        });

        bottomSheetDialog.show();
    }
}
