package comp3350.kaiwe.integration;
import comp3350.kaiwe.utility.observer.Observer;

/**
 * Test Observer implementation to record notification counts.
 */
public class TestObserver implements Observer {
    private int updateCount = 0;

    @Override
    public void update() {
        updateCount++;
    }

    public int getUpdateCount() {
        return updateCount;
    }
}
