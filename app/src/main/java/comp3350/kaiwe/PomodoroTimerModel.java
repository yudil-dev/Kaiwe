package comp3350.kaiwe;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import logic.PomodoroTimerManager;
import presentation.PomodoroTimerController;

public class PomodoroTimerModel extends AppCompatActivity {

    private PomodoroTimerController pomodoroTimerController;
    private boolean hasActiveSession;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pomodoro_timer_view);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

        // TODO: Put this in an app manager class
        setUpModel(new PomodoroTimerController(new PomodoroTimerManager(this), this));
    }

    public void setUpModel(PomodoroTimerController pomodoroTimerController) {
        this.pomodoroTimerController = pomodoroTimerController;

        ImageButton startButton = findViewById(R.id.imageButtonPomodoroStart);
        ImageButton stopButton = findViewById(R.id.imageButtonPomodoroStop);
        ImageButton pauseButton = findViewById(R.id.imageButtonPomodoroPause);
        this.pomodoroTimerController.setUpListeners(startButton, pauseButton, stopButton);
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