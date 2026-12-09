package comp3350.kaiwe.logic.pomodoro;

/**
 * IPomodoroTimerNotifier
 * An interface that gets notified when changes to the Pomodoro
 * session occur
 */

public interface IPomodoroTimerNotifier {
    void runningTimerStarted();
    void createTimerStarted();
    void periodUpdated(boolean onWorkPeriod);
    void sessionCompleted();
    void timerUpdated(long minutes, long seconds);
}
