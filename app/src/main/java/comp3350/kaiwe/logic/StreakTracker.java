package comp3350.kaiwe.logic;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import comp3350.kaiwe.logic.user.UserManager;

public class StreakTracker {

    private final UserManager userManager;

    public StreakTracker(UserManager userManager) {
        this.userManager = userManager;
    }

    /**
     * checks and updates the user's login streak based on the current date
     * versus the user's last recorded login date.
     */
    public void checkStreak() {
        if (userManager == null) {
            return;
        }

        LocalDate today = LocalDate.now();
        String lastLoginStr = userManager.getLastLogin();

        // first login
        if (lastLoginStr == null || lastLoginStr.trim().isEmpty()) {
            userManager.setStreak(1);
            userManager.setLastLogin(today.toString());
            return;
        }

        try {
            LocalDate lastLoginDate = LocalDate.parse(lastLoginStr.trim());

            if (lastLoginDate.equals(today)) {
                // already logged in today -> maintain current streak
                if (userManager.getStreak() <= 0) {
                    userManager.setStreak(1);
                }
            } else if (lastLoginDate.equals(today.minusDays(1))) {
                // logged in yesterday -> consecutive day, increment streak
                userManager.incrementStreak();
                userManager.setLastLogin(today.toString());
            } else {
                // logged in two or more days ago -> reset to 1
                userManager.setStreak(1);
                userManager.setLastLogin(today.toString());
            }
        } catch (DateTimeParseException e) {
            // reset to one if the date is invalid
            userManager.setStreak(1);
            userManager.setLastLogin(today.toString());
        }
    }
}
