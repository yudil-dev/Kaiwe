package presentation;

import android.view.View;
import android.widget.ImageButton;

import comp3350.kaiwe.PomodoroTimerModel;
import logic.PomodoroTimerManager;

public class PomodoroTimerController {

    private PomodoroTimerManager pomodoroTimerManager;
    private PomodoroTimerModel pomodoroTimerModel;

    public PomodoroTimerController(PomodoroTimerManager pomodoroTimerManager, PomodoroTimerModel pomodoroTimerModel) {
        this.pomodoroTimerManager = pomodoroTimerManager;
        this.pomodoroTimerModel = pomodoroTimerModel;
    }

    public void setUpListeners(ImageButton playButton, ImageButton pauseButton, ImageButton stopButton) {

        PomodoroTimerManager pomodoroManager = this.pomodoroTimerManager;
        PomodoroTimerModel pomodoroModel = this.pomodoroTimerModel;

        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (pomodoroModel.hasActiveSession()) {
                    pomodoroManager.resumeTimer();
                }
                else {
                    pomodoroManager.startNewTimer();
                }
                pomodoroModel.displayRunningTimer();
            }
        });

        stopButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pomodoroManager.stopTimer();
                pomodoroModel.displayPausedTimer(true);
            }
        });

        pauseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pomodoroManager.stopTimer();
                pomodoroModel.displayPausedTimer(false);
            }
        });
    }
}
