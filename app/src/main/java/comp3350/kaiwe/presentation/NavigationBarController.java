package comp3350.kaiwe.presentation;

import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.ui.FlashCardDisplayActivity;

/**
 * NavigationBarController
 * Responsible for coordinating events relating to the
 * navigation bar
 */

public class NavigationBarController {

    // Enables event listeners to transition the tab to whatever
    // has been selected on the navigation bar

    /**
     * Enables event listeners to transition the tab to whatever
     * has been selected on the navigation bar
     * @param owner the activity that is in possession of the nav bar
     * @param navigationBar the nav bar to hook up
     * @param practiceTabId the id of the button for the practice tab on the nav bar
     * @param creationTabId the id of the button for the card creation tab on the nav bar
     * @param pomodoroTabId the id of the button for the pomodoro tab on the nav bar
     */
    public static void enableNavigationBar(AppCompatActivity owner,
                                           BottomNavigationView navigationBar,
                                           int practiceTabId, int creationTabId,
                                           int pomodoroTabId,
                                           int currTabId ) {
        navigationBar.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            // Don't switch the tab if the current one was selected
            if (id == currTabId) {
                return false;
            }

            if (id == practiceTabId) {
                owner.startActivity(new Intent(owner, FlashCardDisplayActivity.class));
                return true;
            }
            else if (id == creationTabId) {
                owner.startActivity(new Intent(owner, CreateCardActivity.class));
                return true;
            }
            else if (id == pomodoroTabId) {
                if (AppManager.getPomodoroTimerManager().isCurrentlyActive()) {
                    owner.startActivity(new Intent(owner, PomodoroTimerModel.class));
                }
                else {
                    owner.startActivity(new Intent(owner, PomodoroTimerCreationModel.class));
                }

                return true;
            }

            return false;
        });
    }
}
