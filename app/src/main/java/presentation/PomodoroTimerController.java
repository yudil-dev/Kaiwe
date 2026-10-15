package presentation;


import android.view.View;
import android.widget.ImageButton;

import comp3350.kaiwe.PomodoroTimerModel;
import logic.PomodoroTimerManager;

public class PomodoroTimerController {

    private PomodoroTimerManager pomodoroTimerManager;

    public PomodoroTimerController(PomodoroTimerManager pomodoroTimerManager) {
        this.pomodoroTimerManager = pomodoroTimerManager;
    }

    public void SetUpListeners(ImageButton playButton, ImageButton pauseButton, ImageButton stopButton) {

        PomodoroTimerManager pomodoroManager = this.pomodoroTimerManager;

        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Implement logic for already started timers
                pomodoroManager.startNewTimer();
            }
        });

        stopButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Call logic layer to cancel timer
            }
        });

        pauseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Call logic layer to pause timer
            }
        });
    }
}
