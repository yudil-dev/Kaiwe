package comp3350.kaiwe.presentation;

/**
 * ITimerNotificationDisplay
 * An interface for notifying about pomodoro session changes
 */

public interface ITimerNotificationDisplay {

    void periodComplete(boolean onWorkPeriod);
    void sessionComplete();
}
