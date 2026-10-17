package presentation;

import android.view.View;
import android.widget.ImageButton;

import domain.PomodoroTimer;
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

        createSessionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pomodoroManager.createNewSession();
            }
        });
    }

    public int getMaxSessionMinutes() {
        return this.pomodoroTimerManager.getMaxSessionMinutes();
    }

    public int getMinSessionMinutes() {
        return this.pomodoroTimerManager.getMinSessionMinutes();
    }

    public int getMaxNumSessions() {
        return this.pomodoroTimerManager.getMaxNumSessions();
    }
}
