package comp3350.kaiwe.presentation;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;

public class MainActivity extends AppCompatActivity {

    private Fragment practiceFragment;
    private Fragment createCardFragment;
    private Fragment pomodoroTimerFragment;
    private Fragment activeFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        DeckDisplayFragment deckDisplayFragment = new DeckDisplayFragment();

        createCardFragment = new CreateCardFragment();
        practiceFragment = deckDisplayFragment;
        pomodoroTimerFragment = new PomodoroTimerFragment();

        getSupportFragmentManager()
                .beginTransaction()
                .add(R.id.fragment_container,
                        createCardFragment, "createCard")
                .hide(createCardFragment)
                .add(R.id.fragment_container,
                        pomodoroTimerFragment, "pomodoroTimer")
                .hide(pomodoroTimerFragment)
                .add(R.id.fragment_container,
                        practiceFragment, "practice")
                .commit();

        activeFragment = practiceFragment;

        setUpNavListener(savedInstanceState);
        ((AppManager) getApplicationContext()).mainActivityLoaded(deckDisplayFragment);
    }

    private void setUpNavListener(Bundle savedInstanceState) {

        BottomNavigationView nav =
                findViewById(R.id.main_navigation_bar);

        nav.setOnItemSelectedListener(item -> {
            Fragment selected;

            int id = item.getItemId();

            if (id == R.id.nav_manage_cards) {
                selected = createCardFragment;
            } else if (id == R.id.nav_practice) {
                selected = practiceFragment;
            } else if (id == R.id.nav_pomodoro_timer) {
                selected = pomodoroTimerFragment;
            } else {
                return false;
            }

            if (selected == activeFragment) {
                return true;
            }

            getSupportFragmentManager()
                    .beginTransaction()
                    .hide(activeFragment)
                    .show(selected)
                    .commit();

            activeFragment = selected;
            return true;
        });

        if (savedInstanceState == null) {
            nav.setSelectedItemId(R.id.nav_practice);
        }
    }

}