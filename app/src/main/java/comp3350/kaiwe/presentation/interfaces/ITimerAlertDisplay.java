package comp3350.kaiwe.presentation.interfaces;

/**
 * ITimerNotificationDisplay
 * An interface for notifying about pomodoro session changes
 */

public interface ITimerAlertDisplay {

    void periodComplete(boolean onWorkPeriod);
    void sessionComplete();
}
