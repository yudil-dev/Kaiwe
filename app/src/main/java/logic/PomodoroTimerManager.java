package logic;

import android.os.CountDownTimer;

import java.util.concurrent.TimeUnit;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import domain.PomodoroTimer;
import presentation.PomodoroTimerController;
import presentation.PomodoroTimerCreationController;

public class PomodoroTimerManager {

    private PomodoroTimerController pomodoroTimerController;
    private PomodoroTimer currSession;

    public void setPomodoroTimerController(PomodoroTimerController pomodoroTimerController) {
        this.pomodoroTimerController = pomodoroTimerController;
    }

    public int getMaxPeriodMinutes() {
        return PomodoroTimer.maxPeriodMinutes;
    }

    public int getMinPeriodMinutes() {
        return PomodoroTimer.minPeriodMinutes;
    }

    public int getMaxNumSessions() {
        return PomodoroTimer.maxNumSessions;
    }

    public void resumeTimer() {
        this.currSession.resumeTimer();
    }

    private CountDownTimer initTimer(long periodLengthMillis) {

        final int MILLISECONDS_IN_SECOND = 1000;
        PomodoroTimerController pomodoroController = this.pomodoroTimerController;
        PomodoroTimerManager currManager = this;

        return new CountDownTimer(periodLengthMillis,
                MILLISECONDS_IN_SECOND) {
            @Override
            public void onFinish() {
                currManager.periodComplete();
            }

            @Override
            public void onTick(long millisUntilFinished) {
                long minutes = TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished);
                long seconds = TimeUnit.MILLISECONDS.toSeconds(millisUntilFinished)
                        - TimeUnit.MINUTES.toSeconds(minutes);
                // Alert model and manager that the time remaining has changed
                pomodoroController.updateTimer(minutes, seconds);
            }
        };
    }

    public void createNewSession(int workLengthMinutes, int breakLengthMinutes, int numSessions) {

        CountDownTimer newTimer = initTimer(TimeUnit.MINUTES.toMillis(workLengthMinutes));

        this.currSession = new PomodoroTimer(breakLengthMinutes,
                                                        workLengthMinutes, newTimer, numSessions);
        this.currSession.beginWork(newTimer);
    }

    public void periodComplete() {
        if (this.currSession.isOnWorkPeriod()) {
            CountDownTimer newTimer = initTimer(TimeUnit.MINUTES.toMillis(this.currSession.getBreakLengthMinutes()));
            this.currSession.beginBreak(newTimer);
            this.pomodoroTimerController.updatePeriod(false);
        }
        else if (!this.currSession.completedAllSessions()) {
            // If a break period has just ended and another session is left, start a new timer
            CountDownTimer newTimer = initTimer(TimeUnit.MINUTES.toMillis(this.currSession.getWorkLengthMinutes()));
            this.currSession.beginWork(newTimer);
            this.pomodoroTimerController.updatePeriod(true);
        }
        else {
            stopTimer();
        }
    }

    public void pauseTimer(String timeRemaining) {

        if (!timeRemaining.matches("\\d{1,2}:\\d{2}")) {
            throw new IllegalArgumentException("Pomodoro timer must be in the format mm:ss or m:ss");
        }

        String[] timeUnits = timeRemaining.split(String.valueOf(R.string.TimeSeparator));
        int minutes = Integer.parseInt(timeUnits[0]);
        int seconds = Integer.parseInt(timeUnits[1]);

        CountDownTimer newTimer = initTimer(TimeUnit.MINUTES.toMillis(minutes)
                                                        + TimeUnit.SECONDS.toMillis(seconds));

        this.currSession.resetTimer(newTimer);

    }

    public void stopTimer() {
        AppManager.beginPomodoroTimerCreationActivity();
    }

    public void pomodoroTimerControllerInactive() {
        this.pomodoroTimerController = null;
    }
}
