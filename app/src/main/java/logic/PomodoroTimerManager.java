package logic;

import android.os.CountDownTimer;

import java.util.concurrent.TimeUnit;

import domain.PomodoroTimer;
import presentation.PomodoroTimerController;
import presentation.PomodoroTimerCreationController;

public class PomodoroTimerManager {

    private PomodoroTimerController pomodoroTimerController;
    private PomodoroTimerCreationController pomodoroTimerCreationController;
    private CountDownTimer currTimer;
    private long millisecondsRemaining;

    public void setPomodoroTimerController(PomodoroTimerController pomodoroTimerController) {
        this.pomodoroTimerController = pomodoroTimerController;
    }

    public void setPomodoroTimerCreationController(PomodoroTimerCreationController pomodoroTimerCreationController) {
        this.pomodoroTimerCreationController = pomodoroTimerCreationController;
    }

    public int getMaxSessionMinutes() {
        return PomodoroTimer.maxSessionMinutes;
    }

    public int getMinSessionMinutes() {
        return PomodoroTimer.minSessionMinutes;
    }

    public int getMaxNumSessions() {
        return PomodoroTimer.maxNumSessions;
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

        PomodoroTimerController pomodoroController = this.pomodoroTimerController;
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
                pomodoroController.updateTimer(minutes, seconds);
                currManager.updateMilliseconds(millisUntilFinished);
            }
        };
    }

    public void createNewSession() {

    }

    public void updateMilliseconds(long millisecondsRemaining) {
        this.millisecondsRemaining = millisecondsRemaining;
    }

    public void stopTimer() {
        this.currTimer.cancel();
    }

    public void pomodoroTimerControllerInactive() {
        this.pomodoroTimerController = null;
    }
}
