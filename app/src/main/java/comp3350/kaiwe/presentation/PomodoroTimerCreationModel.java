package comp3350.kaiwe.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.NumberPicker;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;

/**
 * PomodoroTimerCreationModel
 * Responsible for communicating the state of the user's creation
 * of a Pomodoro Timer cycle
 */

public class PomodoroTimerCreationModel extends AppCompatActivity {

    private PomodoroTimerCreationController pomodoroTimerCreationController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pomodoro_timer_creation_view);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

        BottomNavigationView navigationBar = findViewById(R.id.navigationBarPomodoroCreation);
        navigationBar.setSelectedItemId(R.id.nav_pomodoro_timer);
        NavigationBarController.enableNavigationBar(this, navigationBar, R.id.nav_practice,
                R.id.nav_manage_cards, R.id.nav_pomodoro_timer);

        this.pomodoroTimerCreationController = AppManager.setPomodoroTimerCreationActivity(this);

        int minPeriodMinutes = this.pomodoroTimerCreationController.getMinPeriodMinutes();
        int maxPeriodMinutes = this.pomodoroTimerCreationController.getMaxPeriodMinutes();
        int maxNumSessions = this.pomodoroTimerCreationController.getMaxNumSessions();

        // Set upper and lower bounds of number pickers
        NumberPicker workSessionMinutes = findViewById(R.id.numberPickerWorkSessionInput);
        workSessionMinutes.setMinValue(minPeriodMinutes);
        workSessionMinutes.setMaxValue(maxPeriodMinutes);

        NumberPicker breakSessionMinutes = findViewById(R.id.numberPickerBreakSessionInput);
        breakSessionMinutes.setMinValue(minPeriodMinutes);
        breakSessionMinutes.setMaxValue(maxPeriodMinutes);

        NumberPicker numSessions = findViewById(R.id.numberPickerNumberSessionsInput);
        numSessions.setMinValue(1);
        numSessions.setMaxValue(maxNumSessions);

        // Set the default value to the middle of the range
        workSessionMinutes.setValue((maxPeriodMinutes + minPeriodMinutes) / 2);
        breakSessionMinutes.setValue((maxPeriodMinutes + minPeriodMinutes) / 2);
        numSessions.setValue((maxNumSessions + 1) / 2);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        pomodoroTimerCreationController.modelInactive();
    }

    public ImageButton getCreateTimerButton() {
        return findViewById(R.id.imageButtonCreateTimer);
    }

    // Transfer to the Pomodoro running screen
    public void switchToRunningTimer() {
        Intent intent = new Intent(this, PomodoroTimerModel.class);
        startActivity(intent);
    }

    public int getWorkSessionMinutes() {
        NumberPicker numberPicker = findViewById(R.id.numberPickerWorkSessionInput);
        return numberPicker.getValue();
    }
    public int getBreakSessionMinutes() {
        NumberPicker numberPicker = findViewById(R.id.numberPickerBreakSessionInput);
        return numberPicker.getValue();
    }

    public int getNumSessions() {
        NumberPicker numberPicker = findViewById(R.id.numberPickerNumberSessionsInput);
        return numberPicker.getValue();
    }
}