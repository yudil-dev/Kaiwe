package comp3350.kaiwe.logic;

import android.os.CountDownTimer;

import java.util.concurrent.TimeUnit;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.domain.DecrementingTimer;
import comp3350.kaiwe.domain.PomodoroTimer;
import comp3350.kaiwe.domain.Timeable;
import comp3350.kaiwe.presentation.PomodoroTimerController;

public class PomodoroTimerManager {

    private PomodoroTimerController pomodoroTimerController;
    private PomodoroTimer currSession;

    public void setPomodoroTimerController(PomodoroTimerController pomodoroTimerController) {
        this.pomodoroTimerController = pomodoroTimerController;
    }

    public int getMaxPeriodMinutes() {
        return PomodoroTimer.getMaxPeriodMinutes();
    }

    public int getMinPeriodMinutes() {
        return PomodoroTimer.getMinPeriodMinutes();
    }

    public int getMaxNumSessions() {
        return PomodoroTimer.getMaxNumSessions();
    }

    public void createNewSession(PomodoroTimer newTimer) {
        initiateTimerTransition();
        this.currSession = newTimer;
    }

    public void initiateTimerTransition() {
        AppManager.beginPomodoroTimerActivity();
    }

    public Timeable initTimer(long periodLengthMillis) {

        final int MILLISECONDS_IN_SECOND = 1000;

        return new DecrementingTimer( new CountDownTimer(periodLengthMillis, MILLISECONDS_IN_SECOND) {
            @Override
            public void onFinish() { initiateNewPeriod(); }
            @Override
            public void onTick(long millisUntilFinished) {
                timerUpdated(millisUntilFinished);}});
    }

    public void timerUpdated(long millisRemaining) {
        long minutes = TimeUnit.MILLISECONDS.toMinutes(millisRemaining);

        this.pomodoroTimerController.updateTimer(minutes,
                TimeUnit.MILLISECONDS.toSeconds(millisRemaining)
                        - TimeUnit.MINUTES.toSeconds(minutes));
    }

    public void initiateNewPeriod() {
        if (this.currSession.isOnWorkPeriod()) {
            this.currSession.beginBreak(initTimer(TimeUnit.MINUTES.toMillis(
                                                    this.currSession.getBreakLengthMinutes())));
            this.pomodoroTimerController.updatePeriod(false);
        }
        else if (!this.currSession.completedAllSessions()) {
            // If a break period has just ended and another session is left, start a new timer
            this.currSession.beginWork(initTimer(TimeUnit.MINUTES.toMillis(
                                                    this.currSession.getWorkLengthMinutes())));
            this.pomodoroTimerController.updatePeriod(true);
        }
        else {
            stopTimer();
        }
    }

    public void pauseTimer(String timeRemaining) {

        if (!timeRemaining.matches("\\d{1,2}:\\d{2}")) {
            throw new InvalidTimerFormatException("Pomodoro timer must be in the format mm:ss or m:ss");
        }

        String[] timeUnits = timeRemaining.split(":");
        int minutes = Integer.parseInt(timeUnits[0]);
        int seconds = Integer.parseInt(timeUnits[1]);

        this.currSession.resetTimer(initTimer(TimeUnit.MINUTES.toMillis(minutes)
                                            + TimeUnit.SECONDS.toMillis(seconds)));
    }

    public void resumeTimer() {
        this.currSession.resumeTimer();
    }

    public void stopTimer() {
        AppManager.beginPomodoroTimerCreationActivity();
    }

    public void pomodoroTimerControllerInactive() {
        this.pomodoroTimerController = null;
    }
}
