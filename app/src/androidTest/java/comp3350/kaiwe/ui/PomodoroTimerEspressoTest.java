package comp3350.kaiwe.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.core.app.ActivityScenario;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.R;
import comp3350.kaiwe.presentation.model.MainActivity;

/**
 * Espresso UI integration test for Pomodoro Timer creation and running views using JUnit 5.
 */
public class PomodoroTimerEspressoTest {

    private ActivityScenario<MainActivity> scenario;

    @BeforeEach
    public void setUp() {
        scenario = ActivityScenario.launch(MainActivity.class);
        // Switch to Pomodoro Timer tab
        onView(withId(R.id.nav_pomodoro_timer)).perform(click());
    }

    @AfterEach
    public void tearDown() {
        if (scenario != null) {
            scenario.close();
        }
    }

    @Test
    @DisplayName("UI: Pomodoro timer creation screen elements are displayed")
    public void testTimerCreationScreenDisplayed() {
        onView(withId(R.id.textViewCreateTimerHeader)).check(matches(isDisplayed()));
        onView(withId(R.id.textViewTimerWorkSession)).check(matches(isDisplayed()));
        onView(withId(R.id.textViewTimerBreakSession)).check(matches(isDisplayed()));
        onView(withId(R.id.textViewTimerNumberSessions)).check(matches(isDisplayed()));
        onView(withId(R.id.imageButtonCreateTimer)).check(matches(isDisplayed()));
    }

    @Test
    @DisplayName("UI: Starting and stopping pomodoro timer toggles between creation and running screens")
    public void testStartAndStopPomodoroTimer() {
        // Start the timer
        onView(withId(R.id.imageButtonCreateTimer)).perform(click());

        // Verify running screen is displayed
        onView(withId(R.id.textViewPomodoroCountDown)).check(matches(isDisplayed()));
        onView(withId(R.id.imageButtonPomodoroStop)).check(matches(isDisplayed()));

        // Stop the timer
        onView(withId(R.id.imageButtonPomodoroStop)).perform(click());

        // Verify creation screen is displayed again
        onView(withId(R.id.textViewCreateTimerHeader)).check(matches(isDisplayed()));
    }
}
