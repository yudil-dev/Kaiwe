package comp3350.kaiwe;

import logic.PomodoroTimerManager;
import presentation.PomodoroTimerController;
import presentation.PomodoroTimerCreationController;
import presentation.PomodoroTimerCreationModel;
import presentation.PomodoroTimerModel;

public class AppManager {

    public static PomodoroTimerManager pomodoroTimerManager;

    public static void init() {
        AppManager.pomodoroTimerManager = new PomodoroTimerManager();
    }

    public static PomodoroTimerController setPomodoroTimerActivity(PomodoroTimerModel pomodoroTimerModel) {
        PomodoroTimerController pomodoroTimerController
                = new PomodoroTimerController(pomodoroTimerManager, pomodoroTimerModel);
        pomodoroTimerManager.setPomodoroTimerController(pomodoroTimerController);
        return pomodoroTimerController;
    }

    public static PomodoroTimerCreationController setPomodoroTimerCreationActivity(PomodoroTimerCreationModel pomodoroTimerCreationModel) {
        PomodoroTimerCreationController pomodoroTimerCreationController
                = new PomodoroTimerCreationController(pomodoroTimerManager, pomodoroTimerCreationModel);
        pomodoroTimerManager.setPomodoroTimerCreationController(pomodoroTimerCreationController);
        return pomodoroTimerCreationController;
    }

}
