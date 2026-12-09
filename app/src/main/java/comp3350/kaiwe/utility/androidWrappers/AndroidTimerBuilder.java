package comp3350.kaiwe.utility.androidWrappers;

import android.os.CountDownTimer;

import comp3350.kaiwe.logic.pomodoro.ITimerBuilder;
import comp3350.kaiwe.logic.pomodoro.PomodoroTimerManager;
import comp3350.kaiwe.objects.Timeable;

/**
 * A class responsible for building Android timer API objects,
 * implementing the ITimerBuilder interface
 */

public class AndroidTimerBuilder implements ITimerBuilder {

    final int MILLISECONDS_IN_SECOND = 1000;

    @Override
    public Timeable createTimer(long milliseconds, PomodoroTimerManager manager) {
        CountDownTimer timer = new CountDownTimer(milliseconds, MILLISECONDS_IN_SECOND) {
            @Override
            public void onFinish() {
                manager.periodComplete();
            }

            @Override
            public void onTick(long millisUntilFinished) {
                manager.timerUpdated(millisUntilFinished);
            }
        };

        return new AndroidTimer(timer);
    }
}
