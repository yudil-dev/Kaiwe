
package comp3350.kaiwe.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withEffectiveVisibility;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.espresso.matcher.ViewMatchers.Visibility;
import androidx.test.ext.junit.rules.ActivityScenarioRule;

import org.junit.Rule;
import org.junit.Test;

import comp3350.kaiwe.R;
import comp3350.kaiwe.presentation.model.MainActivity;

/**
 * Espresso UI integration test for MainActivity bottom navigation
 * and practice tab controls.
 */
public class MainActivityEspressoTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testPracticeTabElementsDisplayed() {
        onView(withId(R.id.deck_name))
                .check(matches(isDisplayed()));

        onView(withId(R.id.card_counter))
                .check(matches(isDisplayed()));

        onView(withId(R.id.streak_id))
                .check(matches(isDisplayed()));

        // Navigation buttons should be hidden when the deck is empty.
        onView(withId(R.id.next_button))
                .check(matches(withEffectiveVisibility(Visibility.GONE)));

        onView(withId(R.id.previous_button))
                .check(matches(withEffectiveVisibility(Visibility.GONE)));
    }

    @Test
    public void testBottomNavigationTabSwitching() {
        // Switch to Manage Cards tab.
        onView(withId(R.id.nav_manage_cards))
                .perform(click());

        onView(withId(R.id.addCard))
                .check(matches(isDisplayed()));

        // Switch back to Practice tab.
        onView(withId(R.id.nav_practice))
                .perform(click());

        onView(withId(R.id.deck_name))
                .check(matches(isDisplayed()));
    }
}
