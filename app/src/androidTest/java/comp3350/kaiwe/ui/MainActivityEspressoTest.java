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
 * Espresso UI integration test for MainActivity bottom navigation and practice tab controls using JUnit 5.
 */
public class MainActivityEspressoTest {

    private ActivityScenario<MainActivity> scenario;

    @BeforeEach
    public void setUp() {
        scenario = ActivityScenario.launch(MainActivity.class);
    }

    @AfterEach
    public void tearDown() {
        if (scenario != null) {
            scenario.close();
        }
    }

    @Test
    @DisplayName("UI: Practice tab elements are displayed")
    public void testPracticeTabElementsDisplayed() {
        onView(withId(R.id.deck_name)).check(matches(isDisplayed()));
        onView(withId(R.id.card_counter)).check(matches(isDisplayed()));
        onView(withId(R.id.streak_id)).check(matches(isDisplayed()));
        onView(withId(R.id.next_button)).check(matches(isDisplayed()));
        onView(withId(R.id.previous_button)).check(matches(isDisplayed()));
    }

    @Test
    @DisplayName("UI: Switching bottom navigation tabs")
    public void testBottomNavigationTabSwitching() {
        // Switch to Manage Cards tab
        onView(withId(R.id.nav_manage_cards)).perform(click());
        onView(withId(R.id.addCard)).check(matches(isDisplayed()));

        // Switch back to Practice tab
        onView(withId(R.id.nav_practice)).perform(click());
        onView(withId(R.id.deck_name)).check(matches(isDisplayed()));
    }
}
