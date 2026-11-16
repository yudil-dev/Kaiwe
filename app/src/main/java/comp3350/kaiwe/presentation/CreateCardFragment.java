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
import android.widget.Spinner;
import android.widget.Toast;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.logic.DeckReader;
import comp3350.kaiwe.logic.DeckWriter;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.exceptions.UserDeckNotSelectedException;

/**
 * CreateCardFragment
 * Responsible for the current state of the view of card creation
 */

public class CreateCardFragment extends Fragment implements AdapterView.OnItemSelectedListener {

    private AppManager appManager;
    private DeckReader deckReader;
    private DeckWriter deckWriter;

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

        try {
            deckReader = appManager.getCurrDeckReader();
            deckWriter = appManager.getCurrDeckWriter();
        } catch (UserNotLoggedInException e) {
            //If user somehow gets pasts the login screen and into the app, without logging in, app shows an error

            new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                    .setTitle("Error")
                    .setMessage("No User Logged In!")
                    .setCancelable(false)
                    .setPositiveButton("OK", (dialog, which) -> {
                        throw new RuntimeException("No User Logged In!", e);
                    })
                    .show();
        }
        //If user reaches practice tab without selecting a deck app shows an error
        catch (UserDeckNotSelectedException e) {
            new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                    .setTitle("Error")
                    .setMessage("No Deck Selected!")
                    .setCancelable(false)
                    .setPositiveButton("OK", (dialog, which) -> {
                        throw new RuntimeException("No Deck has been selected!", e);
                    })
                    .show();
        }

        // take the instance of Spinner and apply OnItemSelectedListener on it
        Spinner spin = view.findViewById(R.id.spinner);
        spin.setOnItemSelectedListener(this);

        // create the instance of ArrayAdapter having the list of decks
        ArrayAdapter<String> ad = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                (new String[]{deckReader.getDeckName()}) // FIXME: Change this
        );

        // set simple layout resource file for each item of spinner
        ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // set the ArrayAdapter data on the Spinner which binds data to spinner
        spin.setAdapter(ad);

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
                    deckWriter.addCard(prompt, answer);
                    FlashCard newFlashCard = new FlashCard(prompt, answer);
                    editPrompt.setText("");
                    editAnswer.setText("");
                } catch (EmptyPromptException e) {
                    showWarning("Prompt cannot be empty!");
                } catch (EmptyAnswerException e) {
                    showWarning("Answer cannot be empty!");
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