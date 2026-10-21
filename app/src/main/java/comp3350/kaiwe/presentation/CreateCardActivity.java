package comp3350.kaiwe.presentation;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import comp3350.kaiwe.R;

public class CreateCardActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    // wow, we'll need a way to load these! from! persistence!
    private final String[] deckNames = { "Test 1", "Test 2", "Test 3"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_card_creation);

        BottomNavigationView navigationBar = findViewById(R.id.navigationBarCardCreation);
        navigationBar.setSelectedItemId(R.id.nav_manage_cards);
        NavigationBarController.enableNavigationBar(this, navigationBar, R.id.nav_practice,
                R.id.nav_manage_cards, R.id.nav_pomodoro_timer);

        // take the instance of Spinner and apply OnItemSelectedListener on it
        Spinner spin = findViewById(R.id.spinner);
        spin.setOnItemSelectedListener(this);

        // create the instance of ArrayAdapter having the list of decks
        ArrayAdapter<String> ad = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                deckNames
        );

        // set simple layout resource file for each item of spinner
        ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // set the ArrayAdapter data on the Spinner which binds data to spinner
        spin.setAdapter(ad);

        EdgeToEdge.enable(this);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.createCard), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        // make a card in the deck which is selected in the spinner
        // you can retrieve the selected deck name using parent.getItemAtPosition(pos).
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
        // no action needed when no selection is made
    }
}