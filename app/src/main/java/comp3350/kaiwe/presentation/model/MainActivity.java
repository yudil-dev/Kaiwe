package comp3350.kaiwe.presentation.model;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.presentation.controller.ManageAllFlashCardsFragment;

public class MainActivity extends AppCompatActivity {

    private Fragment practiceFragment;
    private Fragment createCardFragment;
    private Fragment pomodoroTimerFragment;
    private Fragment accountManagementFragment;
    private Fragment activeFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        DeckDisplayFragment deckDisplayFragment = new DeckDisplayFragment();

        // Set up navigation bar and different tabs
        createCardFragment = new ManageAllFlashCardsFragment();
        practiceFragment = deckDisplayFragment;
        accountManagementFragment = new AccountManagementFragment();

        PomodoroTimerFragment timerFragment = new PomodoroTimerFragment();
        pomodoroTimerFragment = timerFragment;
        ((AppManager) getApplicationContext()).setPomodoroTimerManager(timerFragment);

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
                .add(R.id.fragment_container,
                        accountManagementFragment, "accountManagement")
                .hide(accountManagementFragment)
                .commit();

        activeFragment = practiceFragment;

        setUpNavListener();

        BottomNavigationView nav =
                findViewById(R.id.main_navigation_bar);
        nav.setSelectedItemId(R.id.nav_practice);
    }

    /**
     * Set up the listener for the navigation bar
     * When an icon is clicked, the screen switches to that tab
     */
    private void setUpNavListener() {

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
            } else if (id == R.id.nav_account_management) {
                selected = accountManagementFragment;
            }
            else {
                return false;
            }

            if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
                getSupportFragmentManager().popBackStackImmediate(null, androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE);
            }

            if (selected == activeFragment) {
                return true;
            }

            // Hide old tab and display new one
            getSupportFragmentManager()
                    .beginTransaction()
                    .hide(activeFragment)
                    .show(selected)
                    .commit();

            activeFragment = selected;
            return true;
        });
    }

    public void transferToLogin() {
        // Wrap up any ongoing activity
        ((AppManager) getApplicationContext()).getPomodoroTimerManager().stopTimer();
        Intent intent = new Intent(this, AccountLoginActivity.class);
        startActivity(intent);
        finish();
    }
}