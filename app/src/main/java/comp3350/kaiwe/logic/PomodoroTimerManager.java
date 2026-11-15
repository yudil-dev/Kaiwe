package comp3350.kaiwe.logic;

import android.os.CountDownTimer;

import java.util.concurrent.TimeUnit;

import comp3350.kaiwe.objects.DecrementingTimer;
import comp3350.kaiwe.objects.PomodoroTimer;
import comp3350.kaiwe.objects.Timeable;
import comp3350.kaiwe.logic.exceptions.InvalidTimerFormatException;
import comp3350.kaiwe.presentation.IPomodoroTimerNotifier;
import comp3350.kaiwe.presentation.PomodoroTimerRunningController;
import comp3350.kaiwe.presentation.PomodoroTimerCreationController;

/**
 * PomodoroTimerManager
 * Responsible for coordinating the logic related to the actions
 * of the Pomodoro Timer feature
 */

public class PomodoroTimerManager {

//    private PomodoroTimerRunningController pomodoroTimerRunningController;
//    private PomodoroTimerCreationController pomodoroTimerCreationController;
    private PomodoroTimer currSession;

    private IPomodoroTimerNotifier pomodoroTimerNotifier;

    public PomodoroTimerManager(IPomodoroTimerNotifier pomodoroTimerNotifier) {
        this.pomodoroTimerNotifier = pomodoroTimerNotifier;
    }

//    /**
//     * @param pomodoroTimerRunningController a Controller for the timer display
//     */
//    public void setPomodoroTimerController(PomodoroTimerRunningController pomodoroTimerRunningController) {
//        this.pomodoroTimerRunningController = pomodoroTimerRunningController;
//    }

//    public void setPomodoroTimerCreationController(PomodoroTimerCreationController pomodoroTimerCreationController) {
//        this.pomodoroTimerCreationController = pomodoroTimerCreationController;
//    }

    public int getMaxPeriodMinutes() {
        return PomodoroTimer.getMaxPeriodMinutes();
    }

    public int getMinPeriodMinutes() {
        return PomodoroTimer.getMinPeriodMinutes();
    }

    public int getMaxNumSessions() {
        return PomodoroTimer.getMaxNumSessions();
    }

    public boolean isCurrentlyActive() {
        return (this.currSession != null);
    }

    public void initiateSession(int workSessionMinutes, int breakSessionMinutes, int numSessions) {
        createNewSession(new PomodoroTimer(workSessionMinutes, breakSessionMinutes, numSessions));
    }

    /**
     * Commences a new Pomodoro cycle
     * @param newTimer a timer for a brand new session
     */
    public void createNewSession(PomodoroTimer newTimer) {
        beginRunningTimer();
        this.currSession = newTimer;
    }

    /**
     * Transitions the focus to pomodoro running
     */
    public void beginRunningTimer() {
//        if (this.pomodoroTimerCreationController != null) {
//            this.pomodoroTimerCreationController.switchToRunningTimer();
//        }
        this.pomodoroTimerNotifier.switchToRunningTimer();
    }

    /**
     * Creates a new Timeable object of a given length
     * @param periodLengthMillis the length of the timer to create
     * @return an object that is Timeable
     */
    public Timeable initTimer(long periodLengthMillis) {

        final int MILLISECONDS_IN_SECOND = 1000;

        return new DecrementingTimer( new CountDownTimer(periodLengthMillis, MILLISECONDS_IN_SECOND) {
            @Override
            public void onFinish() { initiateNewPeriod();}
            @Override
            public void onTick(long millisUntilFinished) {
                timerUpdated(millisUntilFinished);}});
    }

    /**
     * Alerts controller of changed remaining period time
     * @param millisRemaining the updated period time
     */
    public void timerUpdated(long millisRemaining) {
        long minutes = TimeUnit.MILLISECONDS.toMinutes(millisRemaining);

//        if (this.pomodoroTimerRunningController != null) {
//            this.pomodoroTimerRunningController.updateTimer(minutes,
//                    TimeUnit.MILLISECONDS.toSeconds(millisRemaining)
//                            - TimeUnit.MINUTES.toSeconds(minutes));
//        }
        this.pomodoroTimerNotifier.updateTimer(minutes,
                TimeUnit.MILLISECONDS.toSeconds(millisRemaining)
                - TimeUnit.MINUTES.toSeconds(minutes));
    }

    public void beginSession() {
        this.currSession.beginWork(initTimer(
                TimeUnit.MINUTES.toMillis(this.currSession.getWorkLengthMinutes())));
    }

    /**
     * Prompts the beginning of a new period based on the state of
     * the session
     */
    public void initiateNewPeriod() {
        if (this.currSession != null) {
            if (this.currSession.isOnWorkPeriod()) {
                this.currSession.beginBreak(initTimer(TimeUnit.MINUTES.toMillis(
                        this.currSession.getBreakLengthMinutes())));
                //this.pomodoroTimerRunningController.updatePeriod(false);
                this.pomodoroTimerNotifier.updatePeriod(false);
            }
            // If a break period has just ended and another session is left, start a new timer
            else if (!this.currSession.completedAllSessions()) {
                this.currSession.beginWork(initTimer(TimeUnit.MINUTES.toMillis(
                        this.currSession.getWorkLengthMinutes())));
                //this.pomodoroTimerRunningController.updatePeriod(true);
                this.pomodoroTimerNotifier.updatePeriod(true);
            }
            else {
                this.pomodoroTimerNotifier.sessionComplete();
                //this.pomodoroTimerRunningController.sessionComplete();
                stopTimer();
            }
        }
    }

    /**
     * Parses the time remaining and creates a fresh timer with the remaining time
     * @param timeRemaining a String of format mm:ss or m:ss with the remaining period time
     */
    public void pauseTimer(String timeRemaining) {

        if (!timeRemaining.matches("\\d{1,2}:\\d{2}")) {
            throw new InvalidTimerFormatException("Pomodoro timer must be in the format mm:ss or m:ss");
        }

        String[] timeUnits = timeRemaining.split(":");
        int minutes = Integer.parseInt(timeUnits[0]);
        int seconds = Integer.parseInt(timeUnits[1]);

        this.currSession.resetTimer(initTimer(TimeUnit.MINUTES.toMillis(minutes)
                                            + TimeUnit.SECONDS.toMillis(seconds)));
    }

    public void resumeTimer() {
        this.currSession.resumeTimer();
    }

    // Transition out of the currently running timer
    public void stopTimer() {
        //if (this.pomodoroTimerRunningController != null) {
            //this.pomodoroTimerRunningController.switchToTimerCreation();
            this.pomodoroTimerNotifier.switchToCreateTimer();
            this.currSession.stopTimer();
            this.currSession = null;
        //}
    }

//    public void pomodoroTimerControllerInactive() {
//        this.pomodoroTimerRunningController = null;
//    }
//    public void pomodoroTimerCreationControllerInactive() {
//        this.pomodoroTimerCreationController = null;
//    }
}
