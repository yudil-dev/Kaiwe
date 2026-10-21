package comp3350.kaiwe.presentation;

import android.view.View;
import android.widget.ImageButton;

import comp3350.kaiwe.objects.PomodoroTimer;
import comp3350.kaiwe.logic.PomodoroTimerManager;

/**
 * PomodoroTimerCreationController
 * Responsible for communicating between a model and a manager
 * regarding the creation of a Pomodoro Timer cycle
 */

public class PomodoroTimerCreationController {

    private PomodoroTimerManager pomodoroTimerManager;
    private PomodoroTimerCreationModel pomodoroTimerCreationModel;

    public PomodoroTimerCreationController(PomodoroTimerManager pomodoroTimerManager, PomodoroTimerCreationModel pomodoroTimerCreationModel) {
        this.pomodoroTimerManager = pomodoroTimerManager;
        this.pomodoroTimerCreationModel = pomodoroTimerCreationModel;
        setUpListeners();
    }

    // Connect all listeners to appropriate responsibilities
    public void setUpListeners() {

        ImageButton createSessionButton = this.pomodoroTimerCreationModel.getCreateTimerButton();

        createSessionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pomodoroTimerManager.createNewSession(
                        new PomodoroTimer(pomodoroTimerCreationModel.getWorkSessionMinutes(),
                            pomodoroTimerCreationModel.getBreakSessionMinutes(),
                            pomodoroTimerCreationModel.getNumSessions()));
            }
        });
    }

    public int getMaxPeriodMinutes() {
        return this.pomodoroTimerManager.getMaxPeriodMinutes();
    }

    public int getMinPeriodMinutes() {
        return this.pomodoroTimerManager.getMinPeriodMinutes();
    }

    public int getMaxNumSessions() {
        return this.pomodoroTimerManager.getMaxNumSessions();
    }

    public void switchToRunningTimer() {
        this.pomodoroTimerCreationModel.switchToRunningTimer();
    }

    public void modelInactive() {
        this.pomodoroTimerManager.pomodoroTimerCreationControllerInactive();
    }
}
