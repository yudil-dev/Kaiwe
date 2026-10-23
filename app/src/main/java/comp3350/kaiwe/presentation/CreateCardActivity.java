package comp3350.kaiwe.presentation;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.logic.DeckManager;
import comp3350.kaiwe.logic.FlashCardManager;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

public class CreateCardActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    private AppManager appManager;
    private DeckManager deckManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // set instance vars
        this.appManager = (AppManager) getApplicationContext();
        this.deckManager = appManager.getDeckManager();

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_card_creation);

        BottomNavigationView navigationBar = findViewById(R.id.navigationBarCardCreation);
        navigationBar.setSelectedItemId(R.id.nav_manage_cards);
        NavigationBarController.enableNavigationBar(this, navigationBar, R.id.nav_practice,
                R.id.nav_manage_cards, R.id.nav_pomodoro_timer, R.id.nav_manage_cards);

        // take the instance of Spinner and apply OnItemSelectedListener on it
        Spinner spin = findViewById(R.id.spinner);
        spin.setOnItemSelectedListener(this);

        // create the instance of ArrayAdapter having the list of decks
        ArrayAdapter<String> ad = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                (new String[]{deckManager.getName()}) // FIXME: Change this
        );

        // set simple layout resource file for each item of spinner
        ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // set the ArrayAdapter data on the Spinner which binds data to spinner
        spin.setAdapter(ad);

        EdgeToEdge.enable(this);

        // get fields
        Button button = findViewById(R.id.addCardButton);
        EditText editPrompt = findViewById(R.id.editPrompt);
        EditText editAnswer = findViewById(R.id.editAnswer);

        // operations to be performed
        // when user tap on the button
        if (button != null) {
            button.setOnClickListener(it -> {
                String prompt = editPrompt.getText().toString();
                String answer = editAnswer.getText().toString();
                try {
                    FlashCardManager flashCardManager = new FlashCardManager(prompt, answer);
                    deckManager.addCard(flashCardManager.getCard());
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
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}