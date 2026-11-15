package comp3350.kaiwe.presentation;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;

/**
 * PomodoroTimerRunningFragment
 * Responsible for the current state of the view of a running Pomodoro timer
 */

public class PomodoroTimerRunningFragment extends Fragment {

    private ImageButton imageButtonPomodoroStart;
    private ImageButton imageButtonPomodoroStop;
    private ImageButton imageButtonPomodoroPause;
    private TextView textViewPomodoroCountDown;
    private TextView textViewPomodoroHeader;
    private ConstraintLayout running_timer_main_background;

    private PomodoroTimerRunningController pomodoroTimerRunningController;

    public PomodoroTimerRunningFragment() {
        super(R.layout.fragment_pomodoro_timer_running);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        this.imageButtonPomodoroStart = view.findViewById(R.id.imageButtonPomodoroStart);
        this.imageButtonPomodoroStop = view.findViewById(R.id.imageButtonPomodoroStop);
        this.imageButtonPomodoroPause = view.findViewById(R.id.imageButtonPomodoroPause);
        this.textViewPomodoroCountDown = view.findViewById(R.id.textViewPomodoroCountDown);
        this.textViewPomodoroHeader = view.findViewById(R.id.textViewPomodoroHeader);
        this.running_timer_main_background = view.findViewById(R.id.running_timer_main);

        ITimerAlertDisplay timerAlertDisplay = new PomodoroAlertDisplay(requireActivity());
        this.pomodoroTimerRunningController = new PomodoroTimerRunningController(
                ((AppManager) requireActivity().getApplicationContext()).getPomodoroTimerManager(),
                this, timerAlertDisplay);

        PomodoroTimerFragment parent = (PomodoroTimerFragment) getParentFragment();
        if (parent != null) {
            parent.setRunningController(this.pomodoroTimerRunningController);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        this.pomodoroTimerRunningController.beginSession();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        pomodoroTimerRunningController.modelInactive();
    }

    public ImageButton getStartButton() {
        return this.imageButtonPomodoroStart;
    }

    public ImageButton getStopButton() {
        return this.imageButtonPomodoroStop;
    }

    public ImageButton getPauseButton() {
        return this.imageButtonPomodoroPause;
    }

    // Transfer to the Pomodoro creation screen
    public void switchToPomodoroCreation() {
        PomodoroTimerFragment parent = (PomodoroTimerFragment) getParentFragment();
        if (parent != null) {
            parent.switchToCreateTimer();
        }
    }

    /**
     * Updates the state of the time with appropriate formatting
     * @param minutesLeft a long of the minutes left
     * @param secondsLeft a long of the seconds left
     */
    public void updateTimer(long minutesLeft, long secondsLeft) {
        TextView timerTextView = this.textViewPomodoroCountDown;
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
        TextView pomodoroHeader = this.textViewPomodoroHeader;

        if (workPeriod) {
            pomodoroHeader.setText(R.string.PomodoroWorkHeader);
            this.running_timer_main_background.setBackgroundColor(getResources().getColor(R.color.mainBackground, null));
        }
        else {
            this.running_timer_main_background.setBackgroundColor(getResources().getColor(R.color.breakPeriod, null));
            pomodoroHeader.setText(R.string.PomodoroBreakHeader);
        }
    }

    // Updates the button states to show an active timer
    public void displayRunningTimer() {
        ImageButton startButton = this.imageButtonPomodoroStart;
        ImageButton pauseButton = this.imageButtonPomodoroPause;

        startButton.setVisibility(INVISIBLE);
        pauseButton.setVisibility(VISIBLE);
    }

    // Updates the button states to show a halted timer
    public String displayPausedTimer() {
        ImageButton startButton = this.imageButtonPomodoroStart;
        ImageButton pauseButton = this.imageButtonPomodoroPause;

        pauseButton.setVisibility(INVISIBLE);
        startButton.setVisibility(VISIBLE);

        TextView countDownView = this.textViewPomodoroCountDown;
        return countDownView.getText().toString();
    }
}
