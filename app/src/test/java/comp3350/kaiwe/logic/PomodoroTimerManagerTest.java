package comp3350.kaiwe.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.Before;
import org.junit.Test;

import java.util.concurrent.TimeUnit;

import comp3350.kaiwe.objects.PomodoroTimer;
import comp3350.kaiwe.objects.Timeable;
import comp3350.kaiwe.logic.exceptions.InvalidTimerFormatException;
import comp3350.kaiwe.presentation.PomodoroTimerController;

public class PomodoroTimerManagerTest {

    private PomodoroTimerManager pomodoroTimerManager;
    private Boolean timerRunning;
    private Boolean timerConcluded;

    @Before
    public void setUp() {
        this.timerRunning = false;
        this.timerConcluded = false;
        this.pomodoroTimerManager = new PomodoroTimerManager() {
            @Override
            public void initiateTimerTransition() {
            }

            @Override
            public Timeable initTimer(long periodLengthMillis) {
                return new Timeable() {
                    @Override
                    public void start() {
                        timerRunning = true;
                    }
                    @Override
                    public void cancel() {
                        timerRunning = false;
                    }
                };
            }

            @Override
            public void stopTimer() {
                timerConcluded = true;
            }
        };

        PomodoroTimerController dummyController = new PomodoroTimerController(null, null) {
            @Override
            public void setUpListeners() {
            }

            @Override
            public void updatePeriod(boolean workPeriod) {
            }

            @Override
            public void updateTimer(long minutesLeft, long secondsLeft) {

            }
        };

        this.pomodoroTimerManager.setPomodoroTimerController(dummyController);
    }

    @Test
    public void periodMinutesDefaultsValid() {

        int maxPeriodMinutes = this.pomodoroTimerManager.getMaxPeriodMinutes();
        int minPeriodMinutes = this.pomodoroTimerManager.getMinPeriodMinutes();

        assertTrue(maxPeriodMinutes > minPeriodMinutes);
    }

    @Test
    public void maxNumSessionsValid() {

        int maxNumSessions = this.pomodoroTimerManager.getMaxNumSessions();

        assertTrue(maxNumSessions > 0);
    }

    @Test
    public void initiatingPeriodStartsTimer() {
        int workMinutes = 5;
        int breakMinutes = 10;
        int numSessions = 5;

        PomodoroTimer timer = new PomodoroTimer(workMinutes, breakMinutes, numSessions);

        this.pomodoroTimerManager.createNewSession(timer);
        this.pomodoroTimerManager.initiateNewPeriod();

        assertTrue(this.timerRunning);
        assertTrue(timer.isOnWorkPeriod());
        assertFalse(timer.completedAllSessions());
    }

    @Test
    public void pauseTimerAcceptsValidInput() {
        int workMinutes = 5;
        int breakMinutes = 10;
        int numSessions = 5;

        PomodoroTimer timer = new PomodoroTimer(workMinutes, breakMinutes, numSessions);

        this.pomodoroTimerManager.createNewSession(timer);
        this.pomodoroTimerManager.initiateNewPeriod();

        try {
            this.pomodoroTimerManager.pauseTimer("5:23");
            assertFalse(this.timerRunning);
        }
        catch (Exception e) {
            fail("Pausing the timer should not throw an exception with a valid input");
        }
    }

    @Test
    public void pauseTimerRejectsInvalidInput() {
        int workMinutes = 5;
        int breakMinutes = 10;
        int numSessions = 5;

        PomodoroTimer timer = new PomodoroTimer(workMinutes, breakMinutes, numSessions);

        this.pomodoroTimerManager.createNewSession(timer);
        this.pomodoroTimerManager.initiateNewPeriod();

        assertThrows(InvalidTimerFormatException.class, ()
                                -> this.pomodoroTimerManager.pauseTimer("5:2s"));
    }

    @Test
    public void resumedSessionContinuesTimer() {

        int workMinutes = 5;
        int breakMinutes = 10;
        int numSessions = 5;

        PomodoroTimer timer = new PomodoroTimer(workMinutes, breakMinutes, numSessions);

        this.pomodoroTimerManager.createNewSession(timer);
        this.pomodoroTimerManager.initiateNewPeriod();

        try {
            this.pomodoroTimerManager.pauseTimer("5:23");
            this.pomodoroTimerManager.resumeTimer();
            assertTrue(this.timerRunning);
        }
        catch (Exception e) {
            fail("Pausing the timer should not throw an exception with a valid input");
        }
    }

    @Test
    public void breakTimerToggles() {

        int workMinutes = 5;
        int breakMinutes = 10;
        int numSessions = 5;

        PomodoroTimer timer = new PomodoroTimer(workMinutes, breakMinutes, numSessions);

        this.pomodoroTimerManager.createNewSession(timer);
        this.pomodoroTimerManager.initiateNewPeriod();
        this.pomodoroTimerManager.initiateNewPeriod();

        assertFalse(timer.isOnWorkPeriod());
        this.pomodoroTimerManager.initiateNewPeriod();
        assertTrue(timer.isOnWorkPeriod());
    }

    @Test
    public void sessionsTriggerCompletion() {
        int workMinutes = 5;
        int breakMinutes = 10;
        int numSessions = 1;

        PomodoroTimer timer = new PomodoroTimer(workMinutes, breakMinutes, numSessions);

        this.pomodoroTimerManager.createNewSession(timer);

        assertFalse(this.timerConcluded);

        this.pomodoroTimerManager.initiateNewPeriod();
        this.pomodoroTimerManager.initiateNewPeriod();
        this.pomodoroTimerManager.initiateNewPeriod();

        assertTrue(this.timerConcluded);
    }

    @Test
    public void clockUpdatingCalculations() {

        final long[] timeLeft = {0, 0};
        long millisInput = 90000;

        this.pomodoroTimerManager.setPomodoroTimerController(
                    new PomodoroTimerController(null, null) {
                        @Override
                        public void setUpListeners() {
                        }
                        @Override
                        public void updateTimer(long minutesLeft, long secondsLeft) {
                            timeLeft[0] = minutesLeft;
                            timeLeft[1] = secondsLeft;
                        }
                    });

        this.pomodoroTimerManager.timerUpdated(millisInput);

        assertEquals(millisInput, TimeUnit.MINUTES.toMillis(timeLeft[0])
                        + TimeUnit.SECONDS.toMillis(timeLeft[1]));
    }
}