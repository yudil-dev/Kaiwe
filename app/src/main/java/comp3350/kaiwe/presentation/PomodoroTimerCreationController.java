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
    private PomodoroTimerCreationActivity pomodoroTimerCreationActivity;

    public PomodoroTimerCreationController(PomodoroTimerManager pomodoroTimerManager, PomodoroTimerCreationActivity pomodoroTimerCreationActivity) {
        this.pomodoroTimerManager = pomodoroTimerManager;
        this.pomodoroTimerCreationActivity = pomodoroTimerCreationActivity;
        setUpListeners();
    }

    // Connect all listeners to appropriate responsibilities
    public void setUpListeners() {

        ImageButton createSessionButton = this.pomodoroTimerCreationActivity.getCreateTimerButton();

        createSessionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pomodoroTimerManager.createNewSession(
                        new PomodoroTimer(pomodoroTimerCreationActivity.getWorkSessionMinutes(),
                            pomodoroTimerCreationActivity.getBreakSessionMinutes(),
                            pomodoroTimerCreationActivity.getNumSessions()));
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
        this.pomodoroTimerCreationActivity.switchToRunningTimer();
    }

    public void modelInactive() {
        this.pomodoroTimerManager.pomodoroTimerCreationControllerInactive();
    }
}
