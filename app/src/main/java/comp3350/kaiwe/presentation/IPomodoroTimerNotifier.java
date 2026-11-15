package comp3350.kaiwe.presentation;

/**
 * IPomodoroTimerNotifier
 * An interface that gets notified when changes to the Pomodoro
 * session occur
 */

public interface IPomodoroTimerNotifier {
    void switchToRunningTimer();
    void switchToCreateTimer();
    void updatePeriod(boolean onWorkPeriod);
    void sessionComplete();
    void updateTimer(long minutes, long seconds);
}
