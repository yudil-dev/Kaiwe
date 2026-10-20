package comp3350.kaiwe;

import comp3350.kaiwe.logic.FlashCardManager;
import comp3350.kaiwe.model.FlashCard;
import comp3350.kaiwe.persistence.FlashCardPersistenceStub;
import comp3350.kaiwe.persistence.IFlashCardPersistence;

public class AppManager {

    private static IFlashCardPersistence persistence;
    private static FlashCardManager flashCardManager;

    private AppManager() {}

    public static IFlashCardPersistence getPersistence() {
        return persistence;
    }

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

    public static void setFlashCardManager(FlashCardManager manager) {
        flashCardManager = manager;
    }
}