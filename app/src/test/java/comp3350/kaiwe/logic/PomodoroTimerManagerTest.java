package comp3350.kaiwe.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.logic.pomodoro.IPomodoroTimerNotifier;
import comp3350.kaiwe.logic.pomodoro.ITimerBuilder;
import comp3350.kaiwe.logic.pomodoro.PomodoroTimerManager;
import comp3350.kaiwe.objects.PomodoroTimer;
import comp3350.kaiwe.objects.Timeable;
import comp3350.kaiwe.objects.exceptions.InvalidPeriodLengthException;
import comp3350.kaiwe.objects.exceptions.InvalidSessionNumberException;

public class PomodoroTimerManagerTest {

    private PomodoroTimerManager pomodoroTimerManager;
    private ITimerBuilder timerBuilder;
    private Boolean timerRunning;

    @BeforeEach
    public void setUp() {
        this.timerRunning = false;
        IPomodoroTimerNotifier notifier = mock(IPomodoroTimerNotifier.class);
        this.timerBuilder = mock(ITimerBuilder.class);
        Timeable timeableMock = mock(Timeable.class);
        doAnswer(i -> this.timerRunning = true).when(timeableMock).start();
        doAnswer(i -> this.timerRunning = false).when(timeableMock).cancel();

        // Return a mock of the timer class when the builder is called
        when(this.timerBuilder.createTimer(anyLong(), any())).thenReturn(timeableMock);

        this.pomodoroTimerManager = new PomodoroTimerManager(notifier, timerBuilder);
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
        this.pomodoroTimerManager.periodComplete();

        assertTrue(this.timerRunning);
        assertTrue(timer.isOnWorkPeriod());
        assertFalse(timer.completedAllSessions());
    }

    @Test
    @DisplayName("Resuming a timer correctly starts running the timer again")
    public void resumedSessionContinuesTimer() {

        int workMinutes = 5;
        int breakMinutes = 10;
        int numSessions = 5;

        PomodoroTimer timer = new PomodoroTimer(workMinutes, breakMinutes, numSessions);

        this.pomodoroTimerManager.createNewSession(timer);
        this.pomodoroTimerManager.periodComplete();
        this.pomodoroTimerManager.pauseTimer();
        this.pomodoroTimerManager.resumeTimer();
        assertTrue(this.timerRunning);
    }

    @Test
    @DisplayName("Toggling a timer between work and break states correctly updates the state of the timer object.")
    public void breakTimerToggles() {

        int workMinutes = 5;
        int breakMinutes = 10;
        int numSessions = 5;

        PomodoroTimer timer = new PomodoroTimer(workMinutes, breakMinutes, numSessions);

        this.pomodoroTimerManager.createNewSession(timer);
        this.pomodoroTimerManager.periodComplete();
        this.pomodoroTimerManager.periodComplete();

        assertFalse(timer.isOnWorkPeriod());
        this.pomodoroTimerManager.periodComplete();
        assertTrue(timer.isOnWorkPeriod());
    }

    @Test
    @DisplayName("testBeginSession ensures that the correct method initiates the timer for the first time")
    public void testBeginSession() {

        this.pomodoroTimerManager.initSession(2,2,2);
        assertFalse(this.timerRunning);
        this.pomodoroTimerManager.beginSession();
        assertTrue(this.timerRunning);
    }

    @Test
    @DisplayName("testCreateInvalidTimer ensures that a timer cannot be initialized with invalid parameters")
    public void testCreateInvalidTimer() {

        int invalidWorkTime = this.pomodoroTimerManager.getMinPeriodMinutes() - 5;
        int invalidBreakTime = this.pomodoroTimerManager.getMaxNumSessions() + 1;
        int invalidNumSessions = this.pomodoroTimerManager.getMaxNumSessions() + 3;

        assertThrows(InvalidPeriodLengthException.class,
                () -> this.pomodoroTimerManager.initSession(invalidWorkTime, invalidBreakTime, 2));

        assertThrows(InvalidSessionNumberException.class, () ->
                this.pomodoroTimerManager.initSession(this.pomodoroTimerManager.getMaxPeriodMinutes(),
                        this.pomodoroTimerManager.getMaxPeriodMinutes(), invalidNumSessions));
    }

    @Test
    @DisplayName("testStopSession ensures that the timer halts when it is prompted")
    public void testStopSession() {

        // Ensure timer stops when manual
        this.pomodoroTimerManager.initSession(5,5,5);
        this.pomodoroTimerManager.beginSession();
        this.pomodoroTimerManager.stopTimer();

        assertFalse(this.timerRunning);

        // Ensure timer stops when automatic
        this.pomodoroTimerManager.initSession(5,5,1);
        this.pomodoroTimerManager.beginSession();
        this.pomodoroTimerManager.periodComplete();
        this.pomodoroTimerManager.periodComplete();

        assertFalse(this.timerRunning);
    }

    @Test
    @DisplayName("testTimerUpdated ensures that the timer halts when it is prompted")
    public void testTimerUpdated() {

        PomodoroTimer timer = new PomodoroTimer(5,5,5);
        this.pomodoroTimerManager.createNewSession(timer);

        this.pomodoroTimerManager.timerUpdated(210000);

        assertEquals(3, timer.getCurrMinutesLeft());
        assertEquals(30, timer.getCurrSecondsLeft());

    }
}