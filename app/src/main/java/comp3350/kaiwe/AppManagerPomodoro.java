package comp3350.kaiwe;

import android.content.Context;
import android.content.Intent;

import comp3350.kaiwe.logic.PomodoroTimerManager;
import comp3350.kaiwe.presentation.PomodoroTimerController;
import comp3350.kaiwe.presentation.PomodoroTimerCreationController;
import comp3350.kaiwe.presentation.PomodoroTimerCreationModel;
import comp3350.kaiwe.presentation.PomodoroTimerModel;

/**
 * AppManager
 * Controls the flow of the application by coordinating Activities
 * and connecting layers
 */

public class AppManagerPomodoro {

    private static PomodoroTimerManager pomodoroTimerManager;
    private static Context context;

    /**
     * @param c the current context
     */
    public static void init(Context c) {
        setContext(c);
        AppManagerPomodoro.pomodoroTimerManager = new PomodoroTimerManager();
    }

    /**
     * @param c the current context
     */
    public static void setContext(Context c) {
        context = c;
    }

    /**
     * @param pomodoroTimerModel the model responsible for Pomodoro timer display
     * @return the controller connected to the given model
     */
    public static PomodoroTimerController setPomodoroTimerActivity(PomodoroTimerModel pomodoroTimerModel) {
        PomodoroTimerController pomodoroTimerController
                = new PomodoroTimerController(pomodoroTimerManager, pomodoroTimerModel);
        pomodoroTimerManager.setPomodoroTimerController(pomodoroTimerController);
        return pomodoroTimerController;
    }

    /**
     * @param pomodoroTimerCreationModel the model responsible for Pomodoro timer creation display
     * @return the controller connected to the given model
     */
    public static PomodoroTimerCreationController setPomodoroTimerCreationActivity(PomodoroTimerCreationModel pomodoroTimerCreationModel) {
        return new PomodoroTimerCreationController(pomodoroTimerManager, pomodoroTimerCreationModel);
    }

    // Transition current activity to Pomodoro Timer running
    public static void beginPomodoroTimerActivity() {
        Intent intent = new Intent(context, PomodoroTimerModel.class);
        context.startActivity(intent);
    }

    // Transition current activity to Pomodoro Timer creation
    public static void beginPomodoroTimerCreationActivity() {
        Intent intent = new Intent(context, PomodoroTimerCreationModel.class);
        context.startActivity(intent);
    }

}
