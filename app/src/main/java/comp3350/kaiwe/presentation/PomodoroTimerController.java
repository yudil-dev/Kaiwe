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
    private PomodoroTimerModel pomodoroTimerModel;

    public PomodoroTimerController(PomodoroTimerManager pomodoroTimerManager, PomodoroTimerModel pomodoroTimerModel) {
        this.pomodoroTimerManager = pomodoroTimerManager;
        this.pomodoroTimerModel = pomodoroTimerModel;
        setUpListeners();
    }

    // Connect all listeners to appropriate responsibilities
    public void setUpListeners() {

        ImageButton startButton = this.pomodoroTimerModel.getStartButton();
        ImageButton stopButton = this.pomodoroTimerModel.getStopButton();
        ImageButton pauseButton = this.pomodoroTimerModel.getPauseButton();

        startButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pomodoroTimerManager.resumeTimer();
                pomodoroTimerModel.displayRunningTimer();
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
                String timeRemaining = pomodoroTimerModel.displayPausedTimer();
                pomodoroTimerManager.pauseTimer(timeRemaining);
            }
        });
    }

    /**
     * @param minutesLeft a long of the minutes left
     * @param secondsLeft a long of the seconds left
     */
    public void updateTimer(long minutesLeft, long secondsLeft) {
        if (this.pomodoroTimerModel != null) {
            this.pomodoroTimerModel.updateTimer(minutesLeft, secondsLeft);
        }
    }

    public void modelInactive() {
        this.pomodoroTimerModel = null;
        this.pomodoroTimerManager.pomodoroTimerControllerInactive();
    }

    public void updatePeriod(boolean workPeriod) {
        this.pomodoroTimerModel.updatePeriod(workPeriod);
    }

    public void beginSession() {
        this.pomodoroTimerManager.renewSession();
    }

    public void switchToTimerCreation() {
        this.pomodoroTimerModel.switchToPomodoroCreation();
    }

    public void setPausedState(long minutesLeft, long secondsLeft) {
        this.pomodoroTimerModel.displayPausedTimer();
        this.pomodoroTimerModel.updateTimer(minutesLeft, secondsLeft);
    }
}
