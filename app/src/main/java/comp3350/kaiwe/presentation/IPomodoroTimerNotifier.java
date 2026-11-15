package comp3350.kaiwe.presentation;

/**
 * IPomodoroTimerNotifier
 * An interface that gets notified when changes to the Pomodoro
 * session occur
 */

public interface IPomodoroTimerNotifier {
    public void switchToRunningTimer();
    public void switchToCreateTimer();
    public void updatePeriod(boolean onWorkPeriod);
    public void sessionComplete();
    public void updateTimer(long minutes, long seconds);
}
