package comp3350.kaiwe.logic;

import java.util.concurrent.TimeUnit;

import comp3350.kaiwe.objects.PomodoroTimer;
import comp3350.kaiwe.logic.exceptions.InvalidTimerFormatException;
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
        this.pomodoroTimerNotifier.switchToRunningTimer();
        this.currSession = newTimer;
    }

    /**
     * Alerts controller of changed remaining period time
     * @param millisRemaining the updated period time
     */
    public void timerUpdated(long millisRemaining) {
        long minutes = TimeUnit.MILLISECONDS.toMinutes(millisRemaining);

        this.pomodoroTimerNotifier.updateTimer(minutes,
                TimeUnit.MILLISECONDS.toSeconds(millisRemaining)
                - TimeUnit.MINUTES.toSeconds(minutes));
    }

    public void beginSession() {
        this.currSession.beginWork(timerBuilder.createTimer(
                TimeUnit.MINUTES.toMillis(this.currSession.getWorkLengthMinutes()), this));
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

                this.pomodoroTimerNotifier.updatePeriod(false);
            }
            // If a break period has just ended and another session is left, start a new timer
            else if (!this.currSession.completedAllSessions()) {
                this.currSession.beginWork(timerBuilder.createTimer(TimeUnit.MINUTES.toMillis(
                        this.currSession.getWorkLengthMinutes()), this));

                this.pomodoroTimerNotifier.updatePeriod(true);
            }
            else {
                this.pomodoroTimerNotifier.sessionComplete();
                stopTimer();
            }
        }
    }

    /**
     * Parses the time remaining and creates a fresh timer with the remaining time
     * @param timeRemaining a String of format mm:ss or m:ss with the remaining period time
     */
    public void pauseTimer(String timeRemaining) {

        if (!timeRemaining.matches("\\d{1,2}:\\d{2}")) {
            throw new InvalidTimerFormatException("Pomodoro timer must be in the format mm:ss or m:ss");
        }

        String[] timeUnits = timeRemaining.split(":");
        int minutes = Integer.parseInt(timeUnits[0]);
        int seconds = Integer.parseInt(timeUnits[1]);

        this.currSession.resetTimer(timerBuilder.createTimer(TimeUnit.MINUTES.toMillis(minutes)
                                            + TimeUnit.SECONDS.toMillis(seconds), this));
    }

    public void resumeTimer() {
        this.currSession.resumeTimer();
    }

    // Transition out of the currently running timer
    public void stopTimer() {
        this.pomodoroTimerNotifier.switchToCreateTimer();
        this.currSession.stopTimer();
        this.currSession = null;
    }
}
