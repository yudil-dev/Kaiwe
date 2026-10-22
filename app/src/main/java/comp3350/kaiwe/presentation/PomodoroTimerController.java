package comp3350.kaiwe.presentation;

import android.view.View;
import android.widget.ImageButton;

import comp3350.kaiwe.logic.PomodoroTimerManager;

/**
 * PomodoroTimerController
 * Responsible for communicating between a model and a manager
 * regarding a currently active Pomodoro Timer session
 */

public class PomodoroTimerController {

    private PomodoroTimerManager pomodoroTimerManager;
    private PomodoroTimerActivity pomodoroTimerActivity;

    public PomodoroTimerController(PomodoroTimerManager pomodoroTimerManager, PomodoroTimerActivity pomodoroTimerActivity) {
        this.pomodoroTimerManager = pomodoroTimerManager;
        this.pomodoroTimerActivity = pomodoroTimerActivity;
        setUpListeners();
    }

    // Connect all listeners to appropriate responsibilities
    public void setUpListeners() {

        ImageButton startButton = this.pomodoroTimerActivity.getStartButton();
        ImageButton stopButton = this.pomodoroTimerActivity.getStopButton();
        ImageButton pauseButton = this.pomodoroTimerActivity.getPauseButton();

        startButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pomodoroTimerManager.resumeTimer();
                pomodoroTimerActivity.displayRunningTimer();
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
                String timeRemaining = pomodoroTimerActivity.displayPausedTimer();
                pomodoroTimerManager.pauseTimer(timeRemaining);
            }
        });
    }

    /**
     * @param minutesLeft a long of the minutes left
     * @param secondsLeft a long of the seconds left
     */
    public void updateTimer(long minutesLeft, long secondsLeft) {
        if (this.pomodoroTimerActivity != null) {
            this.pomodoroTimerActivity.updateTimer(minutesLeft, secondsLeft);
        }
    }

    public void modelInactive() {
        this.pomodoroTimerActivity = null;
        this.pomodoroTimerManager.pomodoroTimerControllerInactive();
    }

    public void updatePeriod(boolean workPeriod) {
        this.pomodoroTimerActivity.updatePeriod(workPeriod);
    }

    public void beginSession() {
        this.pomodoroTimerManager.renewSession();
    }

    public void switchToTimerCreation() {
        this.pomodoroTimerActivity.switchToPomodoroCreation();
    }

    public void setPausedState(long minutesLeft, long secondsLeft) {
        this.pomodoroTimerActivity.displayPausedTimer();
        this.pomodoroTimerActivity.updateTimer(minutesLeft, secondsLeft);
    }
}
