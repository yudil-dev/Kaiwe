package comp3350.kaiwe.presentation;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.logic.DeckManager;
import comp3350.kaiwe.logic.FlashCardManager;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

public class ModifyCardActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    public static final String EXTRA_CARD_INDEX = "card_index";
    public static final int NO_CARD = -1;
    private AppManager appManager;
    private DeckManager deckManager;
    private int editingIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_card_modification);

        BottomNavigationView navigationBar = findViewById(R.id.navigationBarCardCreation);
        navigationBar.setSelectedItemId(R.id.nav_manage_cards);
        NavigationBarController.enableNavigationBar(this, navigationBar, R.id.nav_practice,
                R.id.nav_manage_cards, R.id.nav_pomodoro_timer, R.id.nav_manage_cards);

        this.appManager = (AppManager) getApplicationContext();
        this.deckManager = appManager.getDeckManager();
        this.editingIndex = getIntent().getIntExtra(EXTRA_CARD_INDEX, NO_CARD);

        Button button = findViewById(R.id.addCardButton);
        ImageButton delete = findViewById(R.id.deleteButton);
        EditText editPrompt = findViewById(R.id.editPrompt);
        EditText editAnswer = findViewById(R.id.editAnswer);
        TextView taskName = findViewById(R.id.taskName);

        if (editingIndex != NO_CARD) { // existing card
            FlashCard existing = deckManager.getCard(editingIndex);
            editPrompt.setText(existing.getPrompt());
            editAnswer.setText(existing.getAnswer());
            taskName.setText(R.string.edit_card);
            button.setText(R.string.save_changes);
            delete.setVisibility(View.VISIBLE);
        } else { // new card
            taskName.setText(R.string.create_card);
            button.setText(R.string.add_card);
            delete.setVisibility(View.INVISIBLE);
        }

        // add listener
        button.setOnClickListener(it -> {
            String prompt = editPrompt.getText().toString();
            String answer = editAnswer.getText().toString();
            try {
                FlashCardManager flashCardManager = new FlashCardManager(prompt, answer);
                if (editingIndex != NO_CARD) {
                    deckManager.updateCard(editingIndex, flashCardManager.getCard());
                } else {
                    deckManager.addCard(flashCardManager.getCard());
                }
                finish(); // back to the list!
            } catch (EmptyPromptException e) {
                showWarning("Prompt cannot be empty!");
            } catch (EmptyAnswerException e) {
                showWarning("Answer cannot be empty!");
            }
        });

        // delete listener
        delete.setOnClickListener(it -> {
            deckManager.deleteCard(editingIndex);
            finish(); // back to the list!
        });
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