package comp3350.kaiwe.presentation;

import android.view.View;
import android.widget.ImageButton;

import comp3350.kaiwe.logic.PomodoroTimerManager;

/**
 * PomodoroTimerController
 * Responsible for communicating between a model and a manager
 * regarding a currently active Pomodoro Timer session
 */

public class PomodoroTimerRunningController {

    private PomodoroTimerManager pomodoroTimerManager;
    private PomodoroTimerRunningFragment pomodoroTimerRunningFragment;

    public PomodoroTimerRunningController(PomodoroTimerManager pomodoroTimerManager, PomodoroTimerRunningFragment pomodoroTimerRunningFragment) {
        this.pomodoroTimerManager = pomodoroTimerManager;
        this.pomodoroTimerRunningFragment = pomodoroTimerRunningFragment;
        setUpListeners();
    }

    // Connect all listeners to appropriate responsibilities
    public void setUpListeners() {

        ImageButton startButton = this.pomodoroTimerRunningFragment.getStartButton();
        ImageButton stopButton = this.pomodoroTimerRunningFragment.getStopButton();
        ImageButton pauseButton = this.pomodoroTimerRunningFragment.getPauseButton();

        startButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pomodoroTimerManager.resumeTimer();
                pomodoroTimerRunningFragment.displayRunningTimer();
            }
        });

        stopButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pomodoroTimerManager.stopTimer();
            }
        });

        pauseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String timeRemaining = pomodoroTimerRunningFragment.displayPausedTimer();
                pomodoroTimerManager.pauseTimer(timeRemaining);
            }
        });
    }

    /**
     * @param minutesLeft a long of the minutes left
     * @param secondsLeft a long of the seconds left
     */
    public void updateTimer(long minutesLeft, long secondsLeft) {
        if (this.pomodoroTimerRunningFragment != null) {
            this.pomodoroTimerRunningFragment.updateTimer(minutesLeft, secondsLeft);
        }
    }

    public void modelInactive() {
        this.pomodoroTimerRunningFragment = null;
        this.pomodoroTimerManager.pomodoroTimerControllerInactive();
    }

    public void updatePeriod(boolean workPeriod) {
        this.pomodoroTimerRunningFragment.updatePeriod(workPeriod);
        if (this.pomodoroTimerRunningFragment != null
                && this.pomodoroTimerRunningFragment.getParentFragment() != null) {
            PomodoroNotificationDisplay notificationDisplay = new PomodoroNotificationDisplay();
            if (workPeriod) {

            } else {
                notificationDisplay.showWorkSessionCompleteNotification(this.pomodoroTimerRunningFragment.getParentFragment().requireActivity());
            }
        }
    }

    public void beginSession() {
        this.pomodoroTimerManager.renewSession();
    }

    public void switchToTimerCreation() {
        this.pomodoroTimerRunningFragment.switchToPomodoroCreation();
    }

    public void setPausedState(long minutesLeft, long secondsLeft) {
        this.pomodoroTimerRunningFragment.displayPausedTimer();
        this.pomodoroTimerRunningFragment.updateTimer(minutesLeft, secondsLeft);
    }
}
