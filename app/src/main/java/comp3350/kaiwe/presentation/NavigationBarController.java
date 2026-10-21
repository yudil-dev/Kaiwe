package comp3350.kaiwe.presentation;

import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.ui.FlashCardDisplayActivity;

public class NavigationBarController {

    public static void enableNavigationBar(AppCompatActivity owner,
                                           BottomNavigationView navigationBar,
                                           int practiceTabId, int creationTabId,
                                           int pomodoroTabId) {
        navigationBar.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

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
