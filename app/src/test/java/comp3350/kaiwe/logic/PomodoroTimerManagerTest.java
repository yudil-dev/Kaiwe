package comp3350.kaiwe.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.concurrent.TimeUnit;

import comp3350.kaiwe.objects.PomodoroTimer;
import comp3350.kaiwe.objects.Timeable;
import comp3350.kaiwe.logic.exceptions.InvalidTimerFormatException;
import comp3350.kaiwe.presentation.ITimerNotificationDisplay;
import comp3350.kaiwe.presentation.PomodoroTimerRunningController;
import comp3350.kaiwe.presentation.PomodoroTimerCreationController;

public class PomodoroTimerManagerTest {

    private PomodoroTimerManager pomodoroTimerManager;
    private Boolean timerRunning;

    @BeforeEach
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
        ITimerNotificationDisplay timerNotificationDisplayDummy = new ITimerNotificationDisplay() {
            @Override
            public void periodComplete(boolean onWorkPeriod) {}
            @Override
            public void sessionComplete() {}};
        PomodoroTimerRunningController dummyController = new PomodoroTimerRunningController(null, null, timerNotificationDisplayDummy) {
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
    @DisplayName("The maximum period of time is correctly larger than the minimum period of time")
    public void periodMinutesDefaultsValid() {

        int maxPeriodMinutes = this.pomodoroTimerManager.getMaxPeriodMinutes();
        int minPeriodMinutes = this.pomodoroTimerManager.getMinPeriodMinutes();

        assertTrue(maxPeriodMinutes > minPeriodMinutes);
    }

    @Test
    @DisplayName("The maximum amount of sessions is a valid positive number")
    public void maxNumSessionsValid() {

        int maxNumSessions = this.pomodoroTimerManager.getMaxNumSessions();

        assertTrue(maxNumSessions > 0);
    }

    @Test
    @DisplayName("Initiating a timer correctly starts the timer.")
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
    @DisplayName("Pausing a timer with a correct time format works")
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
    @DisplayName("Pausing a timer an incorrect amount of time correctly fails")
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
    @DisplayName("Resuming a timer correctly starts running the timer again")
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
    @DisplayName("Toggling a timer between work and break states correctly updates the state of the timer object.")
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
    @DisplayName("Finishing the last break period in a session correctly deactivates the timer")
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
    @DisplayName("Amount of milliseconds left in the logic matches the minutes and seconds displayed to the user")
    public void clockUpdatingCalculations() {

        final long[] timeLeft = {0, 0};
        long millisInput = 90000;

        this.pomodoroTimerManager.pomodoroTimerControllerInactive();
        ITimerNotificationDisplay timerNotificationDisplayDummy = new ITimerNotificationDisplay() {
            @Override
            public void periodComplete(boolean onWorkPeriod) {}
            @Override
            public void sessionComplete() {}};

        this.pomodoroTimerManager.setPomodoroTimerController(
                    new PomodoroTimerRunningController(null, null, timerNotificationDisplayDummy) {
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
    @DisplayName("Initializing a Timer triggers it as active")
    public void currentlyActiveValidity() {

        assertFalse(this.pomodoroTimerManager.isCurrentlyActive());

        this.pomodoroTimerManager.createNewSession(new PomodoroTimer(1,1,1));
        assertTrue(this.pomodoroTimerManager.isCurrentlyActive());
    }

    @Test
    @DisplayName("testBeginSession ensures that the correct method initiates the timer for the first time")
    public void testBeginSession() {

        this.pomodoroTimerManager.initiateSession(2,2,2);
        assertFalse(this.timerRunning);
        this.pomodoroTimerManager.beginSession();
        assertTrue(this.timerRunning);
    }
}