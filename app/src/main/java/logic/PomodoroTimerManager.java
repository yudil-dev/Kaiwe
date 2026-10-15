package logic;

import android.os.CountDownTimer;

import java.util.concurrent.TimeUnit;

import comp3350.kaiwe.PomodoroTimerModel;

public class PomodoroTimerManager {

    private PomodoroTimerModel pomodoroTimerModel;
    private CountDownTimer currTimer;
    private long millisecondsRemaining;

    public PomodoroTimerManager(PomodoroTimerModel pomodoroTimerModel) {
        this.pomodoroTimerModel = pomodoroTimerModel;
        this.millisecondsRemaining = 0;
    }

    public void startNewTimer() {
        // TODO: Make this not hard coded
        long duration = TimeUnit.MINUTES.toMillis(2);
        initTimer(duration);
        this.currTimer.start();
    }

    public void resumeTimer() {
        initTimer(this.millisecondsRemaining);
        this.currTimer.start();
    }

    private void initTimer(long duration) {

        PomodoroTimerModel pomodoroModel = this.pomodoroTimerModel;
        PomodoroTimerManager currManager = this;
        final int MILLISECONDS_IN_SECOND = 1000;

        this.currTimer = new CountDownTimer(duration, MILLISECONDS_IN_SECOND) {
            @Override
            public void onFinish() {
                //TODO: Set up notification system
            }

            @Override
            public void onTick(long millisUntilFinished) {
                long minutes = TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished);
                long seconds = TimeUnit.MILLISECONDS.toSeconds(millisUntilFinished)
                        - TimeUnit.MINUTES.toSeconds(minutes);
                // Alert model and manager that the time remaining has changed
                pomodoroModel.updateTimer(minutes, seconds);
                currManager.updateMilliseconds(millisUntilFinished);
            }
        };
    }

    public void updateMilliseconds(long millisecondsRemaining) {
        this.millisecondsRemaining = millisecondsRemaining;
    }

    public void stopTimer() {
        this.currTimer.cancel();
    }
}
