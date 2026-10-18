package comp3350.kaiwe.presentation;

import android.view.View;
import android.widget.ImageButton;

import comp3350.kaiwe.logic.PomodoroTimerManager;

public class PomodoroTimerController {

    private PomodoroTimerManager pomodoroTimerManager;
    private PomodoroTimerModel pomodoroTimerModel;

    public PomodoroTimerController(PomodoroTimerManager pomodoroTimerManager, PomodoroTimerModel pomodoroTimerModel) {
        this.pomodoroTimerManager = pomodoroTimerManager;
        this.pomodoroTimerModel = pomodoroTimerModel;
        setUpListeners();
    }

    /*
        Connect all listeners to appropriate implementation
     */
    public void setUpListeners() {

        PomodoroTimerManager pomodoroManager = this.pomodoroTimerManager;
        PomodoroTimerModel pomodoroModel = this.pomodoroTimerModel;
        ImageButton startButton = this.pomodoroTimerModel.getStartButton();
        ImageButton stopButton = this.pomodoroTimerModel.getStopButton();
        ImageButton pauseButton = this.pomodoroTimerModel.getPauseButton();

        startButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pomodoroManager.resumeTimer();
                pomodoroModel.displayRunningTimer();
            }
        });

        stopButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pomodoroManager.stopTimer();
            }
        });

        pauseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String timeRemaining = pomodoroModel.displayPausedTimer();
                pomodoroManager.pauseTimer(timeRemaining);
            }
        });
    }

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
        this.pomodoroTimerManager.initiateNewPeriod();
    }
}
