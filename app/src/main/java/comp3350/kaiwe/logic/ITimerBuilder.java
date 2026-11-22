package comp3350.kaiwe.logic;

import comp3350.kaiwe.objects.Timeable;

/**
 * An interface responsible for creating a Timeable object
 */

public interface ITimerBuilder {
    Timeable createTimer(long milliseconds, PomodoroTimerManager manager);
}
