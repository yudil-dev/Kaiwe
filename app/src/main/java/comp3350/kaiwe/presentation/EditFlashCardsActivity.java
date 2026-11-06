package comp3350.kaiwe.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.logic.DeckManager;
import comp3350.kaiwe.logic.FlashCardAdapter;


public class EditFlashCardsActivity extends AppCompatActivity {
    private AppManager appManager;
    private DeckManager deckManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_flashcard_manager);

        this.appManager = (AppManager) getApplicationContext();
        this.deckManager = appManager.getDeckManager();

        BottomNavigationView navigationBar = findViewById(R.id.navigationBarCardManager);
        navigationBar.setSelectedItemId(R.id.nav_manage_cards);
        NavigationBarController.enableNavigationBar(this, navigationBar, R.id.nav_practice,
                R.id.nav_manage_cards, R.id.nav_pomodoro_timer, R.id.nav_pomodoro_timer);

        RecyclerView recyclerView = findViewById(R.id.cardRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new FlashCardAdapter(deckManager.getCards(), position -> {
            Intent intent = new Intent(this, EditIndividualCardActivity.class);
            intent.putExtra(EditIndividualCardActivity.EXTRA_CARD_INDEX, position);
            startActivity(intent);
        }));
    }
    private void showWarning(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
