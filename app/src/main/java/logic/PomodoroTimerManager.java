package logic;

import android.os.CountDownTimer;

import java.util.concurrent.TimeUnit;

import comp3350.kaiwe.PomodoroTimerModel;

public class PomodoroTimerManager {

    private PomodoroTimerModel pomodoroTimerModel;

    public PomodoroTimerManager(PomodoroTimerModel pomdoroTimerModel) {
        this.pomodoroTimerModel = pomdoroTimerModel;
    }

    public void startNewTimer() {

        PomodoroTimerModel pomodoroModel = this.pomodoroTimerModel;
        final int MILLISECONDS_IN_SECOND = 1000;

        // TODO: Make this not hard coded
        long duration = TimeUnit.MINUTES.toMillis(2);

        CountDownTimer currTimer = new CountDownTimer(duration, MILLISECONDS_IN_SECOND) {
            @Override
            public void onFinish() {
                //TODO: Set up notification system
            }

            @Override
            public void onTick(long millisUntilFinished) {
                long minutes = TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished);
                long seconds = TimeUnit.MILLISECONDS.toSeconds(millisUntilFinished)
                                        - TimeUnit.MINUTES.toSeconds(minutes);
                pomodoroModel.updateTimer(minutes, seconds);
            }
        };

        currTimer.start();
    }
}
