package comp3350.kaiwe.logic;

import java.util.concurrent.TimeUnit;

import comp3350.kaiwe.objects.PomodoroTimer;
import comp3350.kaiwe.presentation.IPomodoroTimerNotifier;

/**
 * PomodoroTimerManager
 * Responsible for coordinating the logic related to the actions
 * of the Pomodoro Timer feature
 */

public class PomodoroTimerManager {

    private PomodoroTimer currSession;
    private ITimerBuilder timerBuilder;
    private IPomodoroTimerNotifier pomodoroTimerNotifier;

    public PomodoroTimerManager(IPomodoroTimerNotifier pomodoroTimerNotifier, ITimerBuilder timerBuilder) {
        this.pomodoroTimerNotifier = pomodoroTimerNotifier;
        this.timerBuilder = timerBuilder;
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

    public void initSession(int workSessionMinutes, int breakSessionMinutes, int numSessions) {
        PomodoroTimer timer = new PomodoroTimer(workSessionMinutes, breakSessionMinutes, numSessions);
        createNewSession(timer);
    }

    /**
     * Commences a new Pomodoro cycle
     * @param newTimer a timer for a brand new session
     */
    public void createNewSession(PomodoroTimer newTimer) {
        this.pomodoroTimerNotifier.runningTimerStarted();
        this.currSession = newTimer;
    }

    /**
     * Alerts controller of changed remaining period time
     * @param millisRemaining the updated period time
     */
    public void timerUpdated(long millisRemaining) {
        if (this.currSession != null) {
            long minutes = TimeUnit.MILLISECONDS.toMinutes(millisRemaining);
            long seconds = TimeUnit.MILLISECONDS.toSeconds(millisRemaining)
                    - TimeUnit.MINUTES.toSeconds(minutes);

            this.currSession.updateCurrTimeRemaining(minutes, seconds);
            this.pomodoroTimerNotifier.timerUpdated(minutes, seconds);
        }
    }

    public void beginSession() {
        if (this.currSession != null) {
            this.currSession.beginWork(timerBuilder.createTimer(
                    TimeUnit.MINUTES.toMillis(this.currSession.getWorkLengthMinutes()), this));
        }
    }

    /**
     * Prompts the beginning of a new period based on the state of
     * the session
     */
    public void periodComplete() {
        if (this.currSession != null) {
            if (this.currSession.isOnWorkPeriod()) {
                this.currSession.beginBreak(timerBuilder.createTimer(TimeUnit.MINUTES.toMillis(
                        this.currSession.getBreakLengthMinutes()), this));

                this.pomodoroTimerNotifier.periodUpdated(false);
            }
            // If a break period has just ended and another session is left, start a new timer
            else if (!this.currSession.completedAllSessions()) {
                this.currSession.beginWork(timerBuilder.createTimer(TimeUnit.MINUTES.toMillis(
                        this.currSession.getWorkLengthMinutes()), this));

                this.pomodoroTimerNotifier.periodUpdated(true);
            }
            else {
                this.pomodoroTimerNotifier.sessionCompleted();
                stopTimer();
            }
        }
    }

    // Creates a new session timer
    public void pauseTimer() {
        if (this.currSession != null) {
            this.currSession.resetTimer(this.timerBuilder.createTimer(TimeUnit.MINUTES.toMillis(this.currSession.getCurrMinutesLeft())
                    + TimeUnit.SECONDS.toMillis(this.currSession.getCurrSecondsLeft()), this));
        }
    }

    public void resumeTimer() {
        if (this.currSession != null) {
            this.currSession.resumeTimer();
        }
    }

    // Transition out of the currently running timer
    public void stopTimer() {
        if (this.currSession != null) {
            this.pomodoroTimerNotifier.createTimerStarted();
            this.currSession.stopTimer();
            this.currSession = null;
        }
    }
}
