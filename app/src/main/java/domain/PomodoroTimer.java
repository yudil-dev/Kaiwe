package domain;

import android.os.CountDownTimer;

public class PomodoroTimer {

    public static int maxPeriodMinutes = 20;
    public static int minPeriodMinutes = 2;
    public static int maxNumSessions = 5;

    private int breakLengthMinutes;
    private int workLengthMinutes;
    private CountDownTimer currTimer;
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

    public boolean isOnWorkPeriod() {
        return this.onWorkPeriod;
    }

    public int getBreakLengthMinutes() {
        return this.breakLengthMinutes;
    }

    public int getWorkLengthMinutes() {
        return this.workLengthMinutes;
    }

    public void beginBreak(CountDownTimer breakTimer) {
        this.onWorkPeriod = false;
        this.currTimer = breakTimer;
        this.currTimer.start();
    }

    public void beginWork(CountDownTimer workTimer) {
        this.onWorkPeriod = true;
        this.currTimer = workTimer;
        this.sessionsToComplete--;
        this.currTimer.start();
    }

    public boolean completedAllSessions() {
        return (this.sessionsToComplete == 0);
    }

    public void resetTimer(CountDownTimer freshTimer) {
        this.currTimer.cancel();
        this.currTimer = freshTimer;
    }

    public void resumeTimer() {
        if (this.currTimer == null) {
            throw new UnsupportedOperationException("Timer cannot be resumed if it has not been started.");
        }

        this.currTimer.start();
    }
}
