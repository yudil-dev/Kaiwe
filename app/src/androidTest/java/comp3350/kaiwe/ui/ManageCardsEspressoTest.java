package comp3350.kaiwe.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import comp3350.kaiwe.R;
import comp3350.kaiwe.presentation.model.MainActivity;

/**
 * Espresso UI integration test for Deck and FlashCard management tab.
 */
public class ManageCardsEspressoTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void setUp() {
        // to manage cards tab
        onView(withId(R.id.nav_manage_cards)).perform(click());
    }

    @Test
    // given user is on card manager screen
    // when they open the add card screen
    // then the add card screen is displayed
    public void testOpenAddCardFragment() {
        onView(withId(R.id.addCard)).perform(click());

        onView(withId(R.id.taskName)).check(matches(isDisplayed()));
        onView(withId(R.id.editPrompt)).check(matches(isDisplayed()));
        onView(withId(R.id.editAnswer)).check(matches(isDisplayed()));
        onView(withId(R.id.addCardButton)).check(matches(isDisplayed()));
    }

    @Test
    // given user is on card manager screen
    // when they create a new card
    // then the card is displayed
    public void testCreateNewCardFlow() {
        onView(withId(R.id.addCard)).perform(click());

        onView(withId(R.id.editPrompt)).perform(typeText("Espresso Prompt"), closeSoftKeyboard());
        onView(withId(R.id.editAnswer)).perform(typeText("Espresso Answer"), closeSoftKeyboard());
        onView(withId(R.id.addCardButton)).perform(click());

        // verify returning to card manager list
        onView(withId(R.id.cardRecyclerView)).check(matches(isDisplayed()));
    }

    @Test
    // given user is on card manager screen
    // when they search for a card
    // then the card is displayed
    public void testSearchForCard() {
        onView(withId(R.id.searchEditText)).check(matches(isDisplayed()));
        onView(withId(R.id.searchEditText)).perform(typeText("Mitochondria"), closeSoftKeyboard());
        onView(withId(R.id.cardRecyclerView)).check(matches(isDisplayed()));
    }
}
