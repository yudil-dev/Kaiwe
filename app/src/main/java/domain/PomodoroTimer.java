package domain;

import android.os.CountDownTimer;

public class PomodoroTimer {

    public static int maxSessionMinutes = 20;
    public static int maxNumSessions = 5;
    public static int minSessionMinutes = 2;
    private int breakLengthMinutes;
    private int workLengthMinutes;
    private CountDownTimer currTimer;
    private int numSessions;
    private int sessionsCompleted;
    private boolean onWorkSession;

    public PomodoroTimer(int breakLengthMinutes, int workLengthMinutes, CountDownTimer currTimer, int numSessions) {

        if (breakLengthMinutes < 1 || workLengthMinutes < 1) {
            throw new InvalidSessionLengthException();
        }

        if (numSessions < 1) {
            throw new InvalidSessionNumberException();
        }

        this.breakLengthMinutes = breakLengthMinutes;
        this.workLengthMinutes = workLengthMinutes;
        this.currTimer = currTimer;
        this.numSessions = numSessions;
        this.sessionsCompleted = 0;
        this.onWorkSession = true;
    }
}
