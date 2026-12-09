package comp3350.kaiwe.logic;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import comp3350.kaiwe.logic.user.UserManager;

public class StreakTrackerTest {

    private UserManager userManager;
    private StreakTracker streakTracker;

    @BeforeEach
    public void setUp() {
        userManager = mock(UserManager.class);
        streakTracker = new StreakTracker(userManager);
    }

    @Test
    @DisplayName("StreakTracker initializes streak to 1 on first login")
    public void testFirstTimeLogin() {
        when(userManager.getLastLogin()).thenReturn(null);

        streakTracker.checkStreak();

        verify(userManager).setStreak(1);
        verify(userManager).setLastLogin(LocalDate.now().toString());
    }

    @Test
    @DisplayName("StreakTracker maintains streak when logging in twice on the same day")
    public void testSameDayLogin() {
        String today = LocalDate.now().toString();
        when(userManager.getLastLogin()).thenReturn(today);
        when(userManager.getStreak()).thenReturn(3);

        streakTracker.checkStreak();

        verify(userManager, never()).incrementStreak();
    }

    @Test
    @DisplayName("StreakTracker increments streak when logging in on consecutive days")
    public void testConsecutiveDayLogin() {
        String yesterday = LocalDate.now().minusDays(1).toString();
        when(userManager.getLastLogin()).thenReturn(yesterday);

        streakTracker.checkStreak();

        verify(userManager).incrementStreak();
        verify(userManager).setLastLogin(LocalDate.now().toString());
    }

    @Test
    @DisplayName("StreakTracker resets streak to 1 when logging in after missing a day")
    public void testMissedDayLogin() {
        String threeDaysAgo = LocalDate.now().minusDays(3).toString();
        when(userManager.getLastLogin()).thenReturn(threeDaysAgo);

        streakTracker.checkStreak();

        verify(userManager).setStreak(1);
        verify(userManager).setLastLogin(LocalDate.now().toString());
    }
}
