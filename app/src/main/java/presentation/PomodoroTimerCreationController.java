package presentation;

import android.view.View;
import android.widget.ImageButton;

import logic.PomodoroTimerManager;

public class PomodoroTimerCreationController {

    private PomodoroTimerManager pomodoroTimerManager;
    private PomodoroTimerCreationModel pomodoroTimerCreationModel;

    public PomodoroTimerCreationController(PomodoroTimerManager pomodoroTimerManager, PomodoroTimerCreationModel pomodoroTimerCreationModel) {
        this.pomodoroTimerManager = pomodoroTimerManager;
        this.pomodoroTimerCreationModel = pomodoroTimerCreationModel;
        setUpListeners();
    }

    public void setUpListeners() {

        PomodoroTimerManager pomodoroManager = this.pomodoroTimerManager;
        PomodoroTimerCreationModel creationModel = this.pomodoroTimerCreationModel;
        ImageButton createSessionButton = this.pomodoroTimerCreationModel.getCreateTimerButton();

        createSessionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pomodoroManager.createNewSession(creationModel.getWorkSessionMinutes(),
                                                 creationModel.getBreakSessionMinutes(),
                                                 creationModel.getNumSessions());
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
}
