package comp3350.kaiwe.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.ext.junit.rules.ActivityScenarioRule;

import org.junit.Rule;
import org.junit.Test;

import comp3350.kaiwe.R;
import comp3350.kaiwe.presentation.model.MainActivity;

/**
 * Espresso UI integration test for Practice Tab general flow and navigation controls.
 */
public class PracticeFlowEspressoTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testPracticeScreenElementsDisplayed() {
        onView(withId(R.id.deck_name)).check(matches(isDisplayed()));
        onView(withId(R.id.card_counter)).check(matches(isDisplayed()));
        onView(withId(R.id.streak_id)).check(matches(isDisplayed()));
        onView(withId(R.id.buttonReset)).check(matches(isDisplayed()));
    }

    @Test
    public void testNextAndPreviousCardNavigation() {
        onView(withId(R.id.next_button)).perform(click());
        onView(withId(R.id.card_counter)).check(matches(isDisplayed()));

        onView(withId(R.id.previous_button)).perform(click());
        onView(withId(R.id.card_counter)).check(matches(isDisplayed()));
    }

    @Test
    public void testResetDeckSession() {
        onView(withId(R.id.buttonReset)).perform(click());
        onView(withId(R.id.card_counter)).check(matches(isDisplayed()));
    }

    @Test
    public void testOpenDeckSelector() {
        onView(withId(R.id.deck_name)).perform(click());
        // verify deck selector dialog opens and deck selector list is displayed
        onView(withId(R.id.deckListView)).check(matches(isDisplayed()));
    }
}
