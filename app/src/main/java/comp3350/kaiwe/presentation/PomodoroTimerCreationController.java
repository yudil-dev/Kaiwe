package comp3350.kaiwe.presentation;

import android.view.View;
import android.widget.ImageButton;

import comp3350.kaiwe.logic.PomodoroTimerManager;

/**
 * PomodoroTimerCreationController
 * Responsible for communicating between a model and a manager
 * regarding the creation of a Pomodoro Timer cycle
 */

public class PomodoroTimerCreationController {

    private final PomodoroTimerManager pomodoroTimerManager;
    private final PomodoroTimerCreationFragment pomodoroTimerCreationFragment;

    public PomodoroTimerCreationController(PomodoroTimerManager pomodoroTimerManager, PomodoroTimerCreationFragment pomodoroTimerCreationFragment) {
        this.pomodoroTimerManager = pomodoroTimerManager;
        this.pomodoroTimerCreationFragment = pomodoroTimerCreationFragment;
        setUpListeners();
    }

    // Connect all listeners to appropriate responsibilities
    public void setUpListeners() {

        ImageButton createSessionButton = this.pomodoroTimerCreationFragment.getCreateTimerButton();

        createSessionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pomodoroTimerManager.initiateSession(
                            pomodoroTimerCreationFragment.getWorkSessionMinutes(),
                            pomodoroTimerCreationFragment.getBreakSessionMinutes(),
                            pomodoroTimerCreationFragment.getNumSessions());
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
        this.pomodoroTimerCreationFragment.switchToRunningTimer();
    }

    public void modelInactive() {
        this.pomodoroTimerManager.pomodoroTimerCreationControllerInactive();
    }
}
