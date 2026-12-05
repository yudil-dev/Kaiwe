package comp3350.kaiwe.presentation.controller;

import android.widget.ImageButton;
import android.widget.NumberPicker;

import comp3350.kaiwe.logic.PomodoroTimerManager;
import comp3350.kaiwe.presentation.model.PomodoroTimerCreationFragment;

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

        createSessionButton.setOnClickListener(v -> pomodoroTimerManager.initSession(
                    pomodoroTimerCreationFragment.getWorkSessionMinutes(),
                    pomodoroTimerCreationFragment.getBreakSessionMinutes(),
                    pomodoroTimerCreationFragment.getNumSessions()));

        NumberPicker numWorkSessions = this.pomodoroTimerCreationFragment.getWorkSessionsNumberPicker();
        NumberPicker numBreakSessions = this.pomodoroTimerCreationFragment.getBreakSessionsNumberPicker();
        NumberPicker numSessions = this.pomodoroTimerCreationFragment.getNumSessionsNumberPicker();

        numWorkSessions.setOnValueChangedListener((n,n1,n3) ->
                pomodoroTimerCreationFragment.updateNumberPickerColours());
        numBreakSessions.setOnValueChangedListener((n,n1,n3) ->
                pomodoroTimerCreationFragment.updateNumberPickerColours());
        numSessions.setOnValueChangedListener((n,n1,n3) ->
                pomodoroTimerCreationFragment.updateNumberPickerColours());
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
}
