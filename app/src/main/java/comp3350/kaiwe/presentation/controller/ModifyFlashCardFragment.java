package comp3350.kaiwe.presentation.controller;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.logic.deck.FlashCardReader;
import comp3350.kaiwe.logic.deck.FlashCardWriter;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.logic.exceptions.UserDeckNotSelectedException;
import comp3350.kaiwe.presentation.ErrorMessageHelper;

/**
 * ModifyCardFragment
 * Responsible for the current state of the view of card creation, editing, and deletion.
 */
public class ModifyFlashCardFragment extends Fragment {

    public static final String EXTRA_CARD_INDEX = "card_index";
    public static final int NO_CARD = -1;

    private AppManager appManager;
    private FlashCardReader flashCardReader;
    private FlashCardWriter flashCardWriter;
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
            flashCardReader = appManager.getSessionManager().getCurrFlashCardReader();
            flashCardWriter = appManager.getSessionManager().getCurrFlashCardWriter();
        } catch (UserNotLoggedInException | UserDeckNotSelectedException e) {
            ErrorMessageHelper.displayError(requireContext(), "An login error occurred while getting the user's decks");
        }

        if (getArguments() != null) {
            this.editingIndex = getArguments().getInt(EXTRA_CARD_INDEX, NO_CARD);
        }

        // get fields
        Button button = view.findViewById(R.id.addCardButton);
        ImageButton delete = view.findViewById(R.id.deleteButton);
        ImageButton backButton = view.findViewById(R.id.backButton);
        EditText editPrompt = view.findViewById(R.id.editPrompt);
        EditText editAnswer = view.findViewById(R.id.editAnswer);
        TextView taskName = view.findViewById(R.id.taskName);

        // set fields depending on current view
        setExistingOrNew(taskName, editPrompt, editAnswer, button, delete);

        // set button actions
        setUpSaveAction(button, editPrompt, editAnswer);
        setUpDeleteAction(delete, editPrompt, editAnswer);
        setUpBackButton(backButton);
    }

    public void setExistingOrNew(TextView taskName, EditText editPrompt, EditText editAnswer, Button button, ImageButton delete) {
        if (editingIndex != NO_CARD && editingIndex < flashCardReader.getTotalCardCount()) { // existing card
            FlashCard existing = flashCardReader.getCard(editingIndex);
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
                    boolean isEditing = editingIndex != NO_CARD && editingIndex < flashCardReader.getTotalCardCount();
                    if (isEditing) {
                        flashCardWriter.updateCard(editingIndex, prompt, answer);
                    } else {
                        flashCardWriter.addCard(prompt, answer, 0);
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
                if (editingIndex != NO_CARD && editingIndex < flashCardReader.getTotalCardCount()) {
                    flashCardWriter.removeCard(editingIndex);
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

    private void showWarning(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }

    private void setUpBackButton(ImageButton backButton) {
        if (backButton != null) {
            backButton.setOnClickListener(it -> {
                if (getParentFragmentManager().getBackStackEntryCount() > 0) {
                    getParentFragmentManager().popBackStack();
                }
            });
        }
    }
}
