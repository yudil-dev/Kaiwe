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

    private static int maxPeriodMinutes = 20;
    private static int minPeriodMinutes = 2;
    private static int maxNumSessions = 5;

    private int breakLengthMinutes;
    private int workLengthMinutes;
    private Timeable currTimer;
    private int sessionsToComplete;
    private boolean onWorkPeriod;
    //private boolean inProgress;
//    private boolean isPaused;
//    private long millisRemainingInSession;

    public PomodoroTimer(int workLengthMinutes, int breakLengthMinutes, int numSessions) {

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
        //this.inProgress = false;
//        this.isPaused = false;
//        this.millisRemainingInSession = 0;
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

//    //public long getMillisRemaining()  {
//        return this.millisRemainingInSession;
//    }

//    //public boolean isInProgress() {
//        return this.inProgress;
//    }

//    public boolean isPaused() {
//        return this.isPaused;
//    }

    /**
     * Initiates a new break period
     * @param breakTimer a new timer for the break period
     */
    public void beginBreak(Timeable breakTimer) {
        this.onWorkPeriod = false;
        this.currTimer = breakTimer;
        this.currTimer.start();
        //this.inProgress = true;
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
        //this.inProgress = true;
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
        //this.isPaused = true;
    }

    public void stopTimer() {
        this.currTimer.cancel();
        //this.inProgress = false;
    }

    /**
     * Given that a timer is currently active, begin its counting
     */
    public void resumeTimer() {
        if (this.currTimer == null) {
            throw new InvalidTimerOperationException("Timer cannot be resumed if it has not been started.");
        }
        this.currTimer.start();
        //this.isPaused = false;
    }

//    public void updateTimeLeftInSession(long millisRemaining) {
//        this.millisRemainingInSession = millisRemaining;
//    }
}
