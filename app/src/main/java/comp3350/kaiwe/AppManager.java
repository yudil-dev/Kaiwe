package comp3350.kaiwe;

import android.content.Context;
import android.content.Intent;

import logic.PomodoroTimerManager;
import presentation.PomodoroTimerController;
import presentation.PomodoroTimerCreationController;
import presentation.PomodoroTimerCreationModel;
import presentation.PomodoroTimerModel;

public class AppManager {

    private static PomodoroTimerManager pomodoroTimerManager;
    private static Context context;

    public static void init(Context c) {
        setContext(c);
        AppManager.pomodoroTimerManager = new PomodoroTimerManager();
    }

    public static void setContext(Context c) {
        context = c;
    }

    public static PomodoroTimerController setPomodoroTimerActivity(PomodoroTimerModel pomodoroTimerModel) {
        PomodoroTimerController pomodoroTimerController
                = new PomodoroTimerController(pomodoroTimerManager, pomodoroTimerModel);
        pomodoroTimerManager.setPomodoroTimerController(pomodoroTimerController);
        return pomodoroTimerController;
    }

    public static PomodoroTimerCreationController setPomodoroTimerCreationActivity(PomodoroTimerCreationModel pomodoroTimerCreationModel) {
        return new PomodoroTimerCreationController(pomodoroTimerManager, pomodoroTimerCreationModel);
    }

    public static void beginPomodoroTimerActivity() {
        Intent intent = new Intent(context, PomodoroTimerModel.class);
        context.startActivity(intent);
    }

    public static void beginPomodoroTimerCreationActivity() {
        Intent intent = new Intent(context, PomodoroTimerCreationModel.class);
        context.startActivity(intent);
    }

}
