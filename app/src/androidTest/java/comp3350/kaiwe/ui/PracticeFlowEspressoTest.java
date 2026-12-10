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
    // given user is looking at a card
    // when they click next/previous
    // then the next/previous card is displayed
    public void testNextAndPreviousCardNavigation() {
        onView(withId(R.id.next_button)).perform(click());
        onView(withId(R.id.card_counter)).check(matches(isDisplayed()));

        onView(withId(R.id.previous_button)).perform(click());
        onView(withId(R.id.card_counter)).check(matches(isDisplayed()));
    }

    @Test
    // given user is on the practice screen
    // when they click on the deck name
    // then the deck selector dialog is displayed
    public void testOpenDeckSelector() {
        onView(withId(R.id.deck_name)).perform(click());
        // verify deck selector dialog opens and deck selector list is displayed
        onView(withId(R.id.deckListView)).check(matches(isDisplayed()));
    }
}
