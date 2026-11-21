package comp3350.kaiwe.presentation;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.logic.DeckReader;
import comp3350.kaiwe.logic.DeckWriter;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.exceptions.UserDeckNotSelectedException;

/**
 * ModifyCardFragment
 * Responsible for the current state of the view of card creation, editing, and deletion.
 */
public class ModifyFlashCardFragment extends Fragment implements AdapterView.OnItemSelectedListener {

    public static final String EXTRA_CARD_INDEX = "card_index";
    public static final int NO_CARD = -1;

    private AppManager appManager;
    private DeckReader deckReader;
    private DeckWriter deckWriter;
    private int editingIndex = NO_CARD;

    public ModifyFlashCardFragment() {}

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
        try {
            deckReader = appManager.getCurrDeckReader();
            deckWriter = appManager.getCurrDeckWriter();
        } catch (UserNotLoggedInException | UserDeckNotSelectedException e) {
            throw new RuntimeException(e);
        }

        if (getArguments() != null) {
            this.editingIndex = getArguments().getInt(EXTRA_CARD_INDEX, NO_CARD);
        }

        setupSpinner(view);

        // get fields
        Button button = view.findViewById(R.id.addCardButton);
        ImageButton delete = view.findViewById(R.id.deleteButton);
        EditText editPrompt = view.findViewById(R.id.editPrompt);
        EditText editAnswer = view.findViewById(R.id.editAnswer);
        TextView taskName = view.findViewById(R.id.taskName);

        // set fields depending on current view
        setExistingOrNew(taskName, editPrompt, editAnswer, button, delete);

        // set button actions
        setUpSaveAction(button, editPrompt, editAnswer);
        setUpDeleteAction(delete, editPrompt, editAnswer);
    }

    /**
     * Sets up the spinner for the fragment.
     * @param view The view to set up the spinner on
     */
    public void setupSpinner(@NonNull View view) {
        // take the instance of Spinner and apply OnItemSelectedListener on it
        Spinner spin = view.findViewById(R.id.spinner);
        if (spin != null) {
            spin.setOnItemSelectedListener(this);

            // create the instance of ArrayAdapter having the list of decks
            ArrayAdapter<String> ad = new ArrayAdapter<>(
                    requireContext(),
                    android.R.layout.simple_spinner_item,
                    (new String[]{deckReader.getDeckName()})
            );

            // set simple layout resource file for each item of spinner
            ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

            // set the ArrayAdapter data on the Spinner which binds data to spinner
            spin.setAdapter(ad);
        }
    }

    public void setExistingOrNew(TextView taskName, EditText editPrompt, EditText editAnswer, Button button, ImageButton delete) {
        if (editingIndex != NO_CARD && editingIndex < deckReader.getTotalCardCount()) { // existing card
            FlashCard existing = deckReader.getCard(editingIndex);
            if (editPrompt != null) {
                editPrompt.setText(existing.getPrompt());
            }
            if (editAnswer != null) {
                editAnswer.setText(existing.getAnswer());
            }
            if (taskName != null) {
                taskName.setText(R.string.edit_card);
            }
            if (button != null) {
                button.setText(R.string.save_changes);
            }
            if (delete != null) {
                delete.setVisibility(View.VISIBLE);
            }
        } else { // new card
            if (taskName != null) {
                taskName.setText(R.string.create_card);
            }
            if (button != null) {
                button.setText(R.string.add_card);
            }
            if (delete != null) {
                delete.setVisibility(View.INVISIBLE);
            }
        }
    }

    /**
     * Sets up the save action for the fragment.
     * @param button The button to set up the action on
     * @param editPrompt The edit text for the prompt
     * @param editAnswer The edit text for the answer
     */
    private void setUpSaveAction(Button button, EditText editPrompt, EditText editAnswer) {
        if (button != null) {
            button.setOnClickListener(it -> {
                String prompt = editPrompt != null ? editPrompt.getText().toString() : "";
                String answer = editAnswer != null ? editAnswer.getText().toString() : "";
                try {
                    boolean isEditing = editingIndex != NO_CARD && editingIndex < deckReader.getTotalCardCount();
                    if (isEditing) {
                        deckWriter.updateCard(editingIndex, prompt, answer);
                    } else {
                        deckWriter.addCard(prompt, answer);
                    }
                    if (editPrompt != null) editPrompt.setText("");
                    if (editAnswer != null) editAnswer.setText("");

                    // this puts you back to the previous screen
                    if (getParentFragmentManager().getBackStackEntryCount() > 0) {
                        getParentFragmentManager().popBackStack();
                    }

                } catch (EmptyPromptException e) {
                    showWarning("Prompt cannot be empty!");
                } catch (EmptyAnswerException e) {
                    showWarning("Answer cannot be empty!");
                }
            });
        }
    }

    public void setUpDeleteAction(ImageButton delete, EditText editPrompt, EditText editAnswer) {
        if (delete != null) {
            delete.setOnClickListener(it -> {
                if (editingIndex != NO_CARD && editingIndex < deckReader.getTotalCardCount()) {
                    deckWriter.removeCard(editingIndex);
                    if (editPrompt != null) editPrompt.setText("");
                    if (editAnswer != null) editAnswer.setText("");

                    // this puts you back to the previous screen
                    if (getParentFragmentManager().getBackStackEntryCount() > 0) {
                        getParentFragmentManager().popBackStack();
                    }
                }
            });
        }
    }

    /**
     * Called when an item in the Spinner is selected.
     * TODO: Implement persistence to load decks from database,
     *
     * @param parent The AdapterView where the selection happened
     * @param view The view within the AdapterView that was clicked
     * @param position The position of the view in the adapter
     * @param id The row id of the item that is selected
     */
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        // access the deck's name with parent.getItemAtPosition(position).toString()
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
        // no action needed when no selection is made
    }

    private void showWarning(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }
}
