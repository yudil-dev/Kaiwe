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
import comp3350.kaiwe.presentation.PomodoroTimerCreationController;

public class PomodoroTimerManagerTest {

    private PomodoroTimerManager pomodoroTimerManager;
    private Boolean timerRunning;

    @Before
    public void setUp() {
        this.timerRunning = false;
        this.pomodoroTimerManager = new PomodoroTimerManager() {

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
        };

        this.pomodoroTimerManager.pomodoroTimerControllerInactive();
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
            @Override
            public void switchToTimerCreation() {
            }
        };

        this.pomodoroTimerManager.pomodoroTimerCreationControllerInactive();
        PomodoroTimerCreationController dummyCreationController = new PomodoroTimerCreationController(null, null) {
            @Override
            public void setUpListeners() {
            }

            @Override
            public void switchToRunningTimer() {
            }
        };

        this.pomodoroTimerManager.setPomodoroTimerController(dummyController);
        this.pomodoroTimerManager.setPomodoroTimerCreationController(dummyCreationController);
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

        this.pomodoroTimerManager.initiateNewPeriod();
        assertTrue(this.pomodoroTimerManager.isCurrentlyActive());

        this.pomodoroTimerManager.initiateNewPeriod();
        this.pomodoroTimerManager.initiateNewPeriod();

        assertFalse(this.pomodoroTimerManager.isCurrentlyActive());
    }

    @Test
    public void clockUpdatingCalculations() {

        final long[] timeLeft = {0, 0};
        long millisInput = 90000;

        this.pomodoroTimerManager.pomodoroTimerControllerInactive();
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
                        @Override
                        public void switchToTimerCreation() {
                        }
                    });

        this.pomodoroTimerManager.createNewSession(new PomodoroTimer(1,1,1));
        this.pomodoroTimerManager.timerUpdated(millisInput);

        assertEquals(millisInput, TimeUnit.MINUTES.toMillis(timeLeft[0])
                        + TimeUnit.SECONDS.toMillis(timeLeft[1]));
    }

    @Test
    public void currentlyActiveValidity() {

        assertFalse(this.pomodoroTimerManager.isCurrentlyActive());

        this.pomodoroTimerManager.createNewSession(new PomodoroTimer(1,1,1));
        assertTrue(this.pomodoroTimerManager.isCurrentlyActive());
    }

    @Test
    public void renewingSessionStateValidity() {
        final long[] timeLeft = {0, 0};
        final long MILLISECONDS_TEST = 90000;
        final long MINUTES = TimeUnit.MILLISECONDS.toMinutes(MILLISECONDS_TEST);
        final long SECONDS = TimeUnit.MILLISECONDS.toSeconds(MILLISECONDS_TEST)
                                - TimeUnit.MINUTES.toSeconds(MINUTES);
        PomodoroTimer timer = new PomodoroTimer(1,1,1);

        this.pomodoroTimerManager.pomodoroTimerControllerInactive();
        this.pomodoroTimerManager.setPomodoroTimerController(
                new PomodoroTimerController(null, null) {
                    @Override
                    public void setUpListeners() {
                    }
                    @Override
                    public void updateTimer(long minutesLeft, long secondsLeft) {
                    }
                    @Override
                    public void switchToTimerCreation() {
                    }
                    @Override
                    public void updatePeriod(boolean workPeriod) {
                    }

                    @Override
                    public void setPausedState(long minutesLeft, long secondsLeft) {
                        timeLeft[0] = minutesLeft;
                        timeLeft[1] = secondsLeft;
                    }

                });

        // Ensure timer begins properly when it isn't in progress
        this.pomodoroTimerManager.createNewSession(timer);
        this.pomodoroTimerManager.renewSession();

        assertTrue(timer.isOnWorkPeriod());
        assertTrue(timer.isInProgress());

        this.pomodoroTimerManager.timerUpdated(MILLISECONDS_TEST);
        // Pause timer to trigger other branch of renew timer
        timer.resetTimer(new Timeable() {
            @Override
            public void start() {

            }

            @Override
            public void cancel() {

            }
        });
        this.pomodoroTimerManager.renewSession();

        assertEquals(MINUTES,timeLeft[0]);
        assertEquals(SECONDS, timeLeft[1]);
    }
}