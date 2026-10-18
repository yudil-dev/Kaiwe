package comp3350.kaiwe.domain;

import android.os.CountDownTimer;

public class DecrementingTimer implements Timeable {

    private CountDownTimer timer;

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
