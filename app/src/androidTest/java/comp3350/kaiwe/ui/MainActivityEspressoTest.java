package comp3350.kaiwe.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.ext.junit.rules.ActivityScenarioRule;

import org.junit.Rule;
import org.junit.Test;

import comp3350.kaiwe.R;
import comp3350.kaiwe.presentation.model.MainActivity;

/**
 * Espresso UI integration test for MainActivity bottom navigation and practice tab controls.
 */
public class MainActivityEspressoTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    // given user is using the app
    // when they open the practice tab
    // then the streak is displayed
    public void testStreakIsDisplayed() {
        onView(withId(R.id.nav_practice)).perform(click());
        onView(withId(R.id.streak_id)).check(matches(isDisplayed()));
    }

    @Test
    // given user is on a tab
    // when they switch to another tab
    // then the correct tab is displayed
    public void testBottomNavigationTabSwitching() {
        onView(withId(R.id.nav_manage_cards)).perform(click());
        onView(withId(R.id.addCard)).check(matches(isDisplayed()));

        onView(withId(R.id.nav_practice)).perform(click());
        onView(withId(R.id.deck_name)).check(matches(isDisplayed()));
    }
}
