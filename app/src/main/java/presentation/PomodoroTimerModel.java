package presentation;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;

public class PomodoroTimerModel extends AppCompatActivity {

    private PomodoroTimerController pomodoroTimerController;
    private boolean hasActiveSession;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pomodoro_timer_view);

        this.pomodoroTimerController = AppManager.setPomodoroTimerActivity(this);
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

    public void updateTimer(long minutesLeft, long secondsLeft) {
        TextView timerTextView = findViewById(R.id.textViewPomodoroCountDown);
        String seconds = "" + secondsLeft;

        // When the seconds are below 2 digits, pad with a 0
        if (secondsLeft < 10) {
            seconds = "0" + secondsLeft;
        }

        String updatedTime = minutesLeft + getResources().getString(R.string.TimeSeparator)
                                        + seconds;
        timerTextView.setText(updatedTime);
    }

    public void displayRunningTimer() {
        ImageButton startButton = findViewById(R.id.imageButtonPomodoroStart);
        ImageButton pauseButton = findViewById(R.id.imageButtonPomodoroPause);

        startButton.setVisibility(INVISIBLE);
        pauseButton.setVisibility(VISIBLE);
        this.hasActiveSession = true;
    }

    public void displayPausedTimer(boolean sessionCancelled) {
        ImageButton startButton = findViewById(R.id.imageButtonPomodoroStart);
        ImageButton pauseButton = findViewById(R.id.imageButtonPomodoroPause);

        pauseButton.setVisibility(INVISIBLE);
        startButton.setVisibility(VISIBLE);
        this.hasActiveSession = !sessionCancelled;
    }

    public boolean hasActiveSession() {
        return this.hasActiveSession;
    }


}