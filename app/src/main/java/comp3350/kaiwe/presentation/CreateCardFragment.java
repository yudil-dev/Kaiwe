package comp3350.kaiwe.presentation;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import com.google.android.material.bottomsheet.BottomSheetDialog;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

/**
 * CreateCardFragment
 * Responsible for the current state of the view of card creation
 */

public class CreateCardFragment extends Fragment {

    private AppManager appManager;
    private Button selectDeckButton;

    public CreateCardFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_card_creation, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        // set instance vars
        this.appManager = (AppManager) requireContext().getApplicationContext();

        selectDeckButton = view.findViewById(R.id.selectDeckButton);
        if (selectDeckButton != null) {
            selectDeckButton.setText(appManager.getDeckReader().getDeckName());
            selectDeckButton.setOnClickListener(v -> showDeckSelectorBottomSheet());
        }

        // get fields
        Button button = view.findViewById(R.id.addCardButton);
        EditText editPrompt = view.findViewById(R.id.editPrompt);
        EditText editAnswer = view.findViewById(R.id.editAnswer);

        // operations to be performed
        // when user tap on the button
        if (button != null) {
            button.setOnClickListener(it -> {
                String prompt = editPrompt.getText().toString();
                String answer = editAnswer.getText().toString();
                try {
                    appManager.getDeckWriter().addCard(prompt, answer);
                    editPrompt.setText("");
                    editAnswer.setText("");
                    Toast.makeText(requireContext(), "Card added successfully to " + appManager.getDeckReader().getDeckName() + "!", Toast.LENGTH_SHORT).show();
                } catch (EmptyPromptException e) {
                    showWarning("Prompt cannot be empty!");
                } catch (EmptyAnswerException e) {
                    showWarning("Answer cannot be empty!");
                }
            });
        }
    }

    /**
     * Refreshes the selected deck button label when navigating back to this tab via bottom navigation.
     */
    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!hidden && selectDeckButton != null && appManager != null) {
            selectDeckButton.setText(appManager.getDeckReader().getDeckName());
        }
    }

    /**
     * Refreshes the selected deck button label upon resuming the fragment.
     */
    @Override
    public void onResume() {
        super.onResume();
        if (selectDeckButton != null && appManager != null) {
            selectDeckButton.setText(appManager.getDeckReader().getDeckName());
        }
    }

    /**
     * Displays a bottom sheet dialog allowing the user to select an existing deck
     * or trigger the creation of a new deck.
     */
    private void showDeckSelectorBottomSheet() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext());
        View sheetView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_deck_selector, null);
        bottomSheetDialog.setContentView(sheetView);

        ListView deckListView = sheetView.findViewById(R.id.deckListView);
        Button createDeckButton = sheetView.findViewById(R.id.createDeckButton);

        List<Deck> decks = appManager.getDecks();
        List<String> deckNames = new ArrayList<>();
        for (Deck d : decks) {
            deckNames.add(d.getName());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_list_item_1,
                deckNames
        );
        deckListView.setAdapter(adapter);

        deckListView.setOnItemClickListener((parent, view1, position, id) -> {
            Deck selectedDeck = decks.get(position);
            appManager.selectDeck(selectedDeck);
            if (selectDeckButton != null) {
                selectDeckButton.setText(appManager.getDeckReader().getDeckName());
            }
            bottomSheetDialog.dismiss();
        });

        if (createDeckButton != null) {
            createDeckButton.setOnClickListener(v -> {
                bottomSheetDialog.dismiss();
                showCreateDeckDialog();
            });
        }

        bottomSheetDialog.show();
    }

    /**
     * Displays an input dialog prompting the user to enter a name for a new deck,
     * then creates and selects the new deck.
     */
    private void showCreateDeckDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Create New Deck");

        final EditText input = new EditText(requireContext());
        input.setHint("Deck Name");
        builder.setView(input);

        builder.setPositiveButton("Create", (dialog, which) -> {
            String deckName = input.getText().toString().trim();
            if (!deckName.isEmpty()) {
                Deck newDeck = appManager.createDeck(deckName);
                if (newDeck != null) {
                    if (selectDeckButton != null) {
                        selectDeckButton.setText(appManager.getDeckReader().getDeckName());
                    }
                    Toast.makeText(requireContext(), "Deck created and selected: " + deckName, Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(requireContext(), "Deck name cannot be empty", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void showWarning(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }
}
