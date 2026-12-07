package comp3350.kaiwe.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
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
 * Espresso UI integration test for Deck and FlashCard management tab using JUnit 5.
 */
public class ManageCardsEspressoTest {

    private ActivityScenario<MainActivity> scenario;

    @BeforeEach
    public void setUp() {
        scenario = ActivityScenario.launch(MainActivity.class);
        // Navigate to Manage Cards tab
        onView(withId(R.id.nav_manage_cards)).perform(click());
    }

    @AfterEach
    public void tearDown() {
        if (scenario != null) {
            scenario.close();
        }
    }

    @Test
    @DisplayName("UI: Manage cards view displays header controls and cards list")
    public void testManageCardsViewDisplayed() {
        onView(withId(R.id.addCard)).check(matches(isDisplayed()));
        onView(withId(R.id.cardRecyclerView)).check(matches(isDisplayed()));
    }

    @Test
    @DisplayName("UI: Clicking Add Card opens card creation fragment and shows input fields")
    public void testOpenAddCardFragment() {
        onView(withId(R.id.addCard)).perform(click());

        onView(withId(R.id.taskName)).check(matches(isDisplayed()));
        onView(withId(R.id.editPrompt)).check(matches(isDisplayed()));
        onView(withId(R.id.editAnswer)).check(matches(isDisplayed()));
        onView(withId(R.id.addCardButton)).check(matches(isDisplayed()));
    }

    @Test
    @DisplayName("UI: Entering prompt/answer and clicking Add Card returns to cards list")
    public void testCreateNewCardFlow() {
        onView(withId(R.id.addCard)).perform(click());

        onView(withId(R.id.editPrompt)).perform(typeText("Espresso Prompt"), closeSoftKeyboard());
        onView(withId(R.id.editAnswer)).perform(typeText("Espresso Answer"), closeSoftKeyboard());
        onView(withId(R.id.addCardButton)).perform(click());

        // Verify returning to card manager list
        onView(withId(R.id.cardRecyclerView)).check(matches(isDisplayed()));
    }
}
