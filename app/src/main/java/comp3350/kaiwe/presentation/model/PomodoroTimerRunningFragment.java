package comp3350.kaiwe.presentation.model;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.content.res.ColorStateList;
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
import comp3350.kaiwe.presentation.interfaces.ITimerAlertDisplay;
import comp3350.kaiwe.presentation.controller.PomodoroTimerRunningController;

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
    private ConstraintLayout runningTimerMainBackground;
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
        this.runningTimerMainBackground = view.findViewById(R.id.running_timer_main);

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

        int headTextRef;
        int textColour;
        int bgColour;
        int itemColour;
        if (workPeriod) {
            headTextRef = R.string.PomodoroWorkHeader;
            textColour = getResources().getColor(R.color.primaryLight, null);
            bgColour = getResources().getColor(R.color.primaryMain, null);
            itemColour = getResources().getColor(R.color.primaryDark, null);
        }
        else {
            headTextRef = R.string.PomodoroBreakHeader;
            this.textViewPomodoroHeader.setText(R.string.PomodoroBreakHeader);
            textColour = getResources().getColor(R.color.secondaryLight, null);
            bgColour = getResources().getColor(R.color.secondaryMain, null);
            itemColour = getResources().getColor(R.color.secondaryDark, null);
        }
        this.textViewPomodoroHeader.setText(headTextRef);
        this.textViewPomodoroHeader.setTextColor(textColour);
        this.textViewPomodoroCountDown.setTextColor(textColour);
        this.runningTimerMainBackground.setBackgroundColor(bgColour);
        this.imageButtonPomodoroStart.setImageTintList(ColorStateList.valueOf(itemColour));
        this.imageButtonPomodoroStop.setImageTintList(ColorStateList.valueOf(itemColour));
        this.imageButtonPomodoroPause.setImageTintList(ColorStateList.valueOf(itemColour));
    }

    // Updates the button states to show an active timer
    public void displayRunningTimer() {
        ImageButton startButton = this.imageButtonPomodoroStart;
        ImageButton pauseButton = this.imageButtonPomodoroPause;

        startButton.setVisibility(INVISIBLE);
        pauseButton.setVisibility(VISIBLE);
    }

    // Updates the button states to show a halted timer
    public void displayPausedTimer() {
        ImageButton startButton = this.imageButtonPomodoroStart;
        ImageButton pauseButton = this.imageButtonPomodoroPause;

        pauseButton.setVisibility(INVISIBLE);
        startButton.setVisibility(VISIBLE);
    }
}
