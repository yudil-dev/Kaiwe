package comp3350.kaiwe.objects;

import android.os.CountDownTimer;

/**
 * An implementation of the CountDownTimer object
 * containing timeable characteristics
 */

public class DecrementingTimer implements Timeable {

    private final CountDownTimer timer;

    public DecrementingTimer(CountDownTimer timer) {
        this.timer = timer;
    }

    @Override
    public void start() {
        this.timer.start();
    }

    @Override
    public void cancel() {
        this.timer.cancel();
    }
}
