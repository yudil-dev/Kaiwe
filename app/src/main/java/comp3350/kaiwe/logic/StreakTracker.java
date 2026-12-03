package comp3350.kaiwe.logic;

import java.time.LocalDate;


public class StreakTracker {
    UserManager userManager;
    LocalDate currInteraction;
    LocalDate lastInteraction;

    public StreakTracker(UserManager userManager) {
        this.userManager = userManager;
        lastInteraction = LocalDate.now();
        interact();
    }

    private void interact() {
        currInteraction = LocalDate.now();
    }

    /**
     * This method is called to see if we've interacted with the app today.
     * @return haveInteracted
     */
    public boolean interactedToday() {
        return currInteraction.isEqual(lastInteraction);
    }

    /**
     * This method is called when we're interacting with the app for the first time today.
     */
    public void checkStreak() {
        interact(); // we are interacting with the app

        // current interaction is before one day ago and after two days ago
        boolean lastInteractionYesterday = currInteraction.isBefore(lastInteraction.plusDays(1)) && currInteraction.isAfter(lastInteraction.minusDays(2));
        if (lastInteractionYesterday) {
            userManager.incrementStreak();
        }

        // last interaction is before two days ago
        boolean lastInteractionTooOld = currInteraction.isBefore(lastInteraction.minusDays(2));
        if(lastInteractionTooOld) {
            userManager.resetStreak();
        }
    }
}
