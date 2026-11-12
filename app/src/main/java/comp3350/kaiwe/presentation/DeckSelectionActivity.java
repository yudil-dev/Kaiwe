package comp3350.kaiwe.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;

/**
 * Lets the user choose the active deck before opening the card creation form.
 */
public class DeckSelectionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deck_selection);

        AppManager appManager = (AppManager) getApplicationContext();
        Button deckButton = findViewById(R.id.currentDeckButton);
        deckButton.setText(appManager.getDeckManager().getName());
        deckButton.setOnClickListener(view ->
                startActivity(new Intent(this, CreateCardActivity.class)));
    }
}
