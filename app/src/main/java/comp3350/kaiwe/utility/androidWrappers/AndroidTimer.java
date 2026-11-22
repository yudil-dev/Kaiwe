package comp3350.kaiwe.utility.androidWrappers;

import android.os.CountDownTimer;

import comp3350.kaiwe.objects.Timeable;

/**
 * An implementation of the CountDownTimer object
 * containing timeable characteristics
 */

public class AndroidTimer implements Timeable {

    private final CountDownTimer timer;

    public AndroidTimer(CountDownTimer timer) {
        this.timer = timer;
    }

    public void start() {
        this.timer.start();
    }

    public void cancel() {
        this.timer.cancel();
    }
}
