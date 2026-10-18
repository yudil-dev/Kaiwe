package comp3350.kaiwe.domain;

import comp3350.kaiwe.domain.exceptions.InvalidPeriodLengthException;
import comp3350.kaiwe.domain.exceptions.InvalidSessionNumberException;
import comp3350.kaiwe.domain.exceptions.InvalidTimerOperationException;

public class PomodoroTimer {

    private static int maxPeriodMinutes = 20;
    private static int minPeriodMinutes = 2;
    private static int maxNumSessions = 5;

    private int breakLengthMinutes;
    private int workLengthMinutes;
    private Timeable currTimer;
    private int sessionsToComplete;
    private boolean onWorkPeriod;

    public PomodoroTimer(int breakLengthMinutes, int workLengthMinutes, int numSessions) {

        if (breakLengthMinutes < 1 || workLengthMinutes < 1) {
            throw new InvalidPeriodLengthException("Length of break or work periods must be greater than 0.");
        }

        if (numSessions < 1) {
            throw new InvalidSessionNumberException("Amount of sessions must be greater than 0.");
        }

        this.breakLengthMinutes = breakLengthMinutes;
        this.workLengthMinutes = workLengthMinutes;
        this.currTimer = null;
        this.sessionsToComplete = numSessions;
        this.onWorkPeriod = false;
    }

    public static int getMaxPeriodMinutes() {
        return maxPeriodMinutes;
    }

    public static int getMinPeriodMinutes() {
        return minPeriodMinutes;
    }

    public static int getMaxNumSessions() {
        return maxNumSessions;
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

    public void beginBreak(Timeable breakTimer) {
        this.onWorkPeriod = false;
        this.currTimer = breakTimer;
        this.currTimer.start();
    }

    public void beginWork(Timeable workTimer) {
        this.onWorkPeriod = true;
        this.currTimer = workTimer;
        this.sessionsToComplete--;
        this.currTimer.start();
    }

    public boolean completedAllSessions() {
        return (this.sessionsToComplete == 0);
    }

    public void resetTimer(Timeable freshTimer) {
        this.currTimer.cancel();
        this.currTimer = freshTimer;
    }

    public void resumeTimer() {
        if (this.currTimer == null) {
            throw new InvalidTimerOperationException("Timer cannot be resumed if it has not been started.");
        }

        this.currTimer.start();
    }
}
