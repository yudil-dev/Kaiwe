package comp3350.kaiwe;

import comp3350.kaiwe.logic.FlashCardManager;
import comp3350.kaiwe.logic.PomodoroTimerManager;
import comp3350.kaiwe.model.FlashCard;
import comp3350.kaiwe.persistence.FlashCardPersistenceStub;
import comp3350.kaiwe.persistence.IFlashCardPersistence;
import comp3350.kaiwe.presentation.PomodoroTimerController;
import comp3350.kaiwe.presentation.PomodoroTimerCreationController;
import comp3350.kaiwe.presentation.PomodoroTimerCreationModel;
import comp3350.kaiwe.presentation.PomodoroTimerModel;

/**
 * AppManager
 * Controls the flow of the application through coordinating
 * and connecting layers
 */

public class AppManager {

    private static IFlashCardPersistence persistence;
    private static FlashCardManager flashCardManager;
    private static PomodoroTimerManager pomodoroTimerManager;

    private AppManager() {}

    public static void init() {
        setPersistence(new FlashCardPersistenceStub());
        loadCard();
        setPomodoroTimerManager();
    }

    public static IFlashCardPersistence getPersistence() {
        return persistence;
    }
    public static PomodoroTimerManager getPomodoroTimerManager() {return pomodoroTimerManager;}

    public static void setPersistence(IFlashCardPersistence setTo) {
        persistence = setTo;
    }

    public static boolean loadCard() {
        FlashCard card = getPersistence().getCard();
        if (card != null) {
            flashCardManager = new FlashCardManager(card);
            return true;
        }
        return false;
    }

    public static FlashCardManager getFlashCardManager() {
        return flashCardManager;
    }

    // Initialize Pomodoro Manager instance
    public static void setPomodoroTimerManager() {
        if (pomodoroTimerManager == null) {
            pomodoroTimerManager = new PomodoroTimerManager();
        }
    }

    public static void setFlashCardManager(FlashCardManager manager) {
        flashCardManager = manager;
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
        PomodoroTimerCreationController pomodoroTimerCreationController =
                new PomodoroTimerCreationController(pomodoroTimerManager, pomodoroTimerCreationModel);
        pomodoroTimerManager.setPomodoroTimerCreationController(pomodoroTimerCreationController);
        return pomodoroTimerCreationController;
    }
}