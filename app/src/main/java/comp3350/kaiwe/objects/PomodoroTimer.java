package comp3350.kaiwe.objects;

import comp3350.kaiwe.objects.exceptions.InvalidPeriodLengthException;
import comp3350.kaiwe.objects.exceptions.InvalidSessionNumberException;
import comp3350.kaiwe.objects.exceptions.InvalidTimerOperationException;

/**
 * PomodoroTimer
 * A class modeling a timer with work and break period iterations.
 * Any timer instance will have a set amount of iterations in the timer
 * lifecycle.
 */

public class PomodoroTimer {

    private static final int MAX_PERIOD_MINUTES = 20;
    private static final int MIN_PERIOD_MINUTES = 2;
    private static final int MAX_NUM_SESSIONS = 5;

    private int breakLengthMinutes;
    private int workLengthMinutes;
    private Timeable currTimer;
    private long currMinutesLeft;
    private long currSecondsLeft;
    private int sessionsToComplete;
    private boolean onWorkPeriod;

    public PomodoroTimer(int workLengthMinutes, int breakLengthMinutes, int numSessions) {

        if (breakLengthMinutes < MIN_PERIOD_MINUTES || breakLengthMinutes > MAX_PERIOD_MINUTES ||
                workLengthMinutes < MIN_PERIOD_MINUTES || workLengthMinutes > MAX_PERIOD_MINUTES) {
            throw new InvalidPeriodLengthException("Length of break or work periods must fall within " + MIN_PERIOD_MINUTES + " and " + MAX_PERIOD_MINUTES + ".");
        }

        if (numSessions < 1 || numSessions > MAX_NUM_SESSIONS) {
            throw new InvalidSessionNumberException("Amount of sessions must fall within 0 and " + MAX_NUM_SESSIONS + ".");
        }

        this.breakLengthMinutes = breakLengthMinutes;
        this.workLengthMinutes = workLengthMinutes;
        this.currTimer = null;
        this.sessionsToComplete = numSessions;
        this.onWorkPeriod = false;
        this.currMinutesLeft = 0;
        this.currSecondsLeft = 0;
    }

    public static int getMaxPeriodMinutes() {
        return MAX_PERIOD_MINUTES;
    }

    public static int getMinPeriodMinutes() {
        return MIN_PERIOD_MINUTES;
    }

    public static int getMaxNumSessions() {
        return MAX_NUM_SESSIONS;
    }

    public boolean isOnWorkPeriod() {
        return this.onWorkPeriod;
    }

    public int getBreakLengthMinutes() {
        return this.breakLengthMinutes;
    }

    public int getWorkLengthMinutes() {
        return this.workLengthMinutes;
    }

    public long getCurrMinutesLeft() {
        return this.currMinutesLeft;
    }

    public long getCurrSecondsLeft() {
        return this.currSecondsLeft;
    }

    /**
     * Initiates a new break period
     * @param breakTimer a new timer for the break period
     */
    public void beginBreak(Timeable breakTimer) {
        this.onWorkPeriod = false;
        this.currTimer = breakTimer;
        this.currTimer.start();
    }

    /**
     * Initiates a new work period, signaling the beginning
     * of a new session
     * @param workTimer a new timer for the break period
     */
    public void beginWork(Timeable workTimer) {
        this.onWorkPeriod = true;
        this.currTimer = workTimer;
        this.sessionsToComplete--;
        this.currTimer.start();
    }

    public boolean completedAllSessions() {
        return (this.sessionsToComplete == 0);
    }

    /**
     * Concludes the iteration of the current timer, and
     * replaces it with a new one
     * @param freshTimer a timer to replace the old running one
     */
    public void resetTimer(Timeable freshTimer) {
        this.currTimer.cancel();
        this.currTimer = freshTimer;
    }

    public void stopTimer() {
        this.currTimer.cancel();
    }

    /**
     * Given that a timer is currently active, begin its counting
     */
    public void resumeTimer() {
        if (this.currTimer == null) {
            throw new InvalidTimerOperationException("Timer cannot be resumed if it has not been started.");
        }
        this.currTimer.start();
    }

    public void updateCurrTimeRemaining(long minutes, long seconds) {
        this.currMinutesLeft = minutes;
        this.currSecondsLeft = seconds;
    }
}
