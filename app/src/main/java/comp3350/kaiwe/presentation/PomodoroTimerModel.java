package comp3350.kaiwe.presentation;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;

/**
 * PomodoroTimerModel
 * Responsible for communicating the state of the user's interaction
 * with a Pomodoro Timer cycle
 */

public class PomodoroTimerModel extends AppCompatActivity {

    private PomodoroTimerController pomodoroTimerController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pomodoro_timer_view);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
        BottomNavigationView navigationBar = findViewById(R.id.navigationBarPomodoroTimer);
        navigationBar.setSelectedItemId(R.id.nav_pomodoro_timer);
        NavigationBarController.enableNavigationBar(this, navigationBar, R.id.nav_practice,
                R.id.nav_manage_cards, R.id.nav_pomodoro_timer);

        this.pomodoroTimerController = AppManager.setPomodoroTimerActivity(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        this.pomodoroTimerController.beginSession();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        pomodoroTimerController.modelInactive();
    }

    public ImageButton getStartButton() {
        return findViewById(R.id.imageButtonPomodoroStart);
    }

    public ImageButton getStopButton() {
        return findViewById(R.id.imageButtonPomodoroStop);
    }

    public ImageButton getPauseButton() {
        return findViewById(R.id.imageButtonPomodoroPause);
    }

    public BottomNavigationView getNavigationBar() { return findViewById(R.id.navigationBarPomodoroTimer);}

    // Transfer to the Pomodoro creation screen
    public void switchToPomodoroCreation() {
        Intent intent = new Intent(this, PomodoroTimerCreationModel.class);
        startActivity(intent);
    }

    /**
     * Updates the state of the time with appropriate formatting
     * @param minutesLeft a long of the minutes left
     * @param secondsLeft a long of the seconds left
     */
    public void updateTimer(long minutesLeft, long secondsLeft) {
        TextView timerTextView = findViewById(R.id.textViewPomodoroCountDown);
        String seconds = "" + secondsLeft;

        // When the seconds are below 2 digits, pad with a 0
        if (secondsLeft < 10) {
            seconds = "0" + secondsLeft;
        }

        String updatedTime = minutesLeft + getResources().getString(R.string.TimeSeparator) + seconds;
        timerTextView.setText(updatedTime);
    }

    /**
     * Updates visual elements to reflect the current session state
     * @param workPeriod a boolean indicating the state of the session
     */
    public void updatePeriod(boolean workPeriod) {
        TextView pomodoroHeader = findViewById(R.id.textViewPomodoroHeader);

        if (workPeriod) {
            pomodoroHeader.setText(R.string.PomodoroWorkHeader);
            findViewById(R.id.main).setBackgroundColor(getResources().getColor(R.color.mainBackground, null));
        }
        else {
            findViewById(R.id.main).setBackgroundColor(getResources().getColor(R.color.breakPeriod, null));
            pomodoroHeader.setText(R.string.PomodoroBreakHeader);
        }
    }

    // Updates the button states to show an active timer
    public void displayRunningTimer() {
        ImageButton startButton = findViewById(R.id.imageButtonPomodoroStart);
        ImageButton pauseButton = findViewById(R.id.imageButtonPomodoroPause);

        startButton.setVisibility(INVISIBLE);
        pauseButton.setVisibility(VISIBLE);
    }

    // Updates the button states to show a halted timer
    public String displayPausedTimer() {
        ImageButton startButton = findViewById(R.id.imageButtonPomodoroStart);
        ImageButton pauseButton = findViewById(R.id.imageButtonPomodoroPause);

        pauseButton.setVisibility(INVISIBLE);
        startButton.setVisibility(VISIBLE);

        TextView countDownView = findViewById(R.id.textViewPomodoroCountDown);
        return countDownView.getText().toString();
    }
}