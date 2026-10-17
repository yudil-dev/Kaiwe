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
    }

    public void setUpListeners(ImageButton createSessionButton) {

        PomodoroTimerManager pomodoroManager = this.pomodoroTimerManager;
        PomodoroTimerCreationModel creationModel = this.pomodoroTimerCreationModel;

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
