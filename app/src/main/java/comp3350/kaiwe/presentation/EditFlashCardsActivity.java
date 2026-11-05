package comp3350.kaiwe.presentation;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.logic.DeckManager;

public class EditFlashCardsActivity extends AppCompatActivity {

    private AppManager appManager;
    private DeckManager deckManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        this.appManager = (AppManager) getApplicationContext();
        this.deckManager = appManager.getDeckManager();

        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_flashcard_manager);
        BottomNavigationView navigationBar = findViewById(R.id.navigationBarCardCreation);
        navigationBar.setSelectedItemId(R.id.nav_manage_cards);
        NavigationBarController.enableNavigationBar(this, navigationBar, R.id.nav_practice,
                R.id.nav_manage_cards, R.id.nav_pomodoro_timer, R.id.nav_pomodoro_timer);
    }

}
