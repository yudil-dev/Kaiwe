package comp3350.kaiwe.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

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
    public void testPracticeTabElementsDisplayed() {
        onView(withId(R.id.deck_name)).check(matches(isDisplayed()));
        onView(withId(R.id.card_counter)).check(matches(isDisplayed()));
        onView(withId(R.id.streak_id)).check(matches(isDisplayed()));
        onView(withId(R.id.next_button)).check(matches(isDisplayed()));
        onView(withId(R.id.previous_button)).check(matches(isDisplayed()));
    }

    @Test
    public void testBottomNavigationTabSwitching() {
        onView(withId(R.id.nav_manage_cards)).perform(click());
        onView(withId(R.id.addCard)).check(matches(isDisplayed()));

        onView(withId(R.id.nav_practice)).perform(click());
        onView(withId(R.id.deck_name)).check(matches(isDisplayed()));
    }

    @Test
    public void testStreakIsThereWhenYouOpenTheAppIsItThereLetsFindOut() {
        onView(withId(R.id.streak_id)).check(matches(isDisplayed()));
    }
}
