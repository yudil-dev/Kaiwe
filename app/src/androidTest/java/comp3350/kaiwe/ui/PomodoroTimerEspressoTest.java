package comp3350.kaiwe.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.ext.junit.rules.ActivityScenarioRule;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;

import comp3350.kaiwe.R;
import comp3350.kaiwe.presentation.model.MainActivity;
import comp3350.kaiwe.presentation.model.PomodoroTimerFragment;

/**
 * Espresso UI integration test for Pomodoro Timer creation and running views.
 */
public class PomodoroTimerEspressoTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void setUp() {
        // switch to pomodoro tab
        onView(withId(R.id.nav_pomodoro_timer)).perform(click());
    }

    @Test
    public void testTimerCreationScreenDisplayed() {
        onView(withId(R.id.textViewCreateTimerHeader)).check(matches(isDisplayed()));
        onView(withId(R.id.textViewTimerWorkSession)).check(matches(isDisplayed()));
        onView(withId(R.id.textViewTimerBreakSession)).check(matches(isDisplayed()));
        onView(withId(R.id.textViewTimerNumberSessions)).check(matches(isDisplayed()));
        onView(withId(R.id.imageButtonCreateTimer)).check(matches(isDisplayed()));
    }

    @Test
    public void testStartAndStopPomodoroTimer() {
        // start the timer
        onView(withId(R.id.imageButtonCreateTimer)).perform(click());

        // verify running screen is displayed
        onView(withId(R.id.textViewPomodoroCountDown)).check(matches(isDisplayed()));
        onView(withId(R.id.imageButtonPomodoroStop)).check(matches(isDisplayed()));

        // stop the timer
        onView(withId(R.id.imageButtonPomodoroStop)).perform(click());

        // verify creation screen is displayed again
        onView(withId(R.id.textViewCreateTimerHeader)).check(matches(isDisplayed()));
    }

    @Test
    // given period changes
    // when time runs out
    // then alert is displayed
    public void testPeriodChangeAlerts() {
        // start the timer
        onView(withId(R.id.imageButtonCreateTimer)).perform(click());

        // verify running screen is displayed
        onView(withId(R.id.textViewPomodoroCountDown)).check(matches(isDisplayed()));

        // trigger period change on the active fragment
        activityRule.getScenario().onActivity(activity -> {
            PomodoroTimerFragment pomodoroTimerFragment =
                    (PomodoroTimerFragment) activity.getSupportFragmentManager()
                            .findFragmentByTag("pomodoroTimer");
            if (pomodoroTimerFragment != null) {
                pomodoroTimerFragment.periodUpdated(false);
            }
        });

        // verify break period alert dialog is displayed
        onView(withText(R.string.BreakNotificationHeader)).check(matches(isDisplayed()));
        onView(withText(R.string.BreakNotificationMessage)).check(matches(isDisplayed()));

        // click ok
        onView(withText(R.string.PomodoroNotificationBtnMsg)).perform(click());
    }
}
