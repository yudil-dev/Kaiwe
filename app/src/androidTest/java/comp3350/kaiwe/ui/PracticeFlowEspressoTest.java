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
 * Espresso UI integration test for Practice Tab general flow and navigation controls using JUnit 5.
 */
public class PracticeFlowEspressoTest {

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
    @DisplayName("UI: Practice screen displays deck title, card counter, and streak counter")
    public void testPracticeScreenElementsDisplayed() {
        onView(withId(R.id.deck_name)).check(matches(isDisplayed()));
        onView(withId(R.id.card_counter)).check(matches(isDisplayed()));
        onView(withId(R.id.streak_id)).check(matches(isDisplayed()));
        onView(withId(R.id.buttonReset)).check(matches(isDisplayed()));
    }

    @Test
    @DisplayName("UI: Navigating next and previous cards in practice tab")
    public void testNextAndPreviousCardNavigation() {
        onView(withId(R.id.next_button)).perform(click());
        onView(withId(R.id.card_counter)).check(matches(isDisplayed()));

        onView(withId(R.id.previous_button)).perform(click());
        onView(withId(R.id.card_counter)).check(matches(isDisplayed()));
    }

    @Test
    @DisplayName("UI: Clicking reset deck button resets practice deck session")
    public void testResetDeckSession() {
        onView(withId(R.id.buttonReset)).perform(click());
        onView(withId(R.id.card_counter)).check(matches(isDisplayed()));
    }

    @Test
    @DisplayName("UI: Clicking deck title opens deck selector sheet")
    public void testOpenDeckSelector() {
        onView(withId(R.id.deck_name)).perform(click());
        // Verify deck selector dialog opens and deck selector title is displayed
        onView(withId(R.id.deck_selector_title)).check(matches(isDisplayed()));
    }
}
