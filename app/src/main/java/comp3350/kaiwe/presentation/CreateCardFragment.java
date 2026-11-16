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
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

/**
 * CreateCardFragment
 * Responsible for the current state of the view of card creation
 */

public class CreateCardFragment extends Fragment implements AdapterView.OnItemSelectedListener {

    private AppManager appManager;
    private Deck deck;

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
        this.deck = appManager.getDeck();

        // take the instance of Spinner and apply OnItemSelectedListener on it
        Spinner spin = view.findViewById(R.id.spinner);
        spin.setOnItemSelectedListener(this);

        // create the instance of ArrayAdapter having the list of decks
        ArrayAdapter<String> ad = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                (new String[]{deck.getName()}) // FIXME: Change this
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
                    FlashCard newFlashCard = new FlashCard(prompt, answer, -1);
                    deck.addCard(newFlashCard);

                    // TODO: This should not be the long term way to update the practice tab (or add cards to a deck)
                    // Eventually when the deck has the cards added/saved through the database
                    // it'll be in its own logic class
                    // Potential Idea: That logic class has some Notification interface object
                    // that alerts the practice tab when a new card is added ONLY IF it matches
                    // the deck that the card is being added to. In that case the card is added
                    // to the deck copy that is currently being practiced with
                    this.appManager.updateDeckReader(newFlashCard);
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