package comp3350.kaiwe.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.containsString;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;

import comp3350.kaiwe.R;
import comp3350.kaiwe.presentation.model.MainActivity;

/**
 * Espresso UI integration test for Deck Selector bottom sheet and Deck Renaming flow.
 */
public class ManageDecksEspressoTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void setUp() {
        onView(withId(R.id.nav_manage_cards)).perform(click());
    }

    @Test
    // given user is on manage decks screen
    // when they click on the deck name
    // then the deck selector dialog is displayed
    public void testManageDecksViewDisplayed() {
        onView(withId(R.id.deckTitlePlaceholder)).perform(click());

        onView(withId(R.id.deckListView)).check(matches(isDisplayed()));
        onView(withId(R.id.createDeckButton)).check(matches(isDisplayed()));
    }

    @Test
    // given the user is on the manage decks screen
    // when they click on the edit button and enter a new name
    // then the name is changed for that deck
    public void testEditDeck() {
        // edit button
        onView(withId(R.id.editDeck)).perform(click());

        onView(withId(R.id.deckNameEdit)).perform(replaceText("Test Deck"), closeSoftKeyboard());

        // click confirm
        onView(withId(R.id.editDeck)).perform(click());

        // is the deck there isitisitisitisit
        onView(withId(R.id.deckTitlePlaceholder)).check(matches(isDisplayed()));
        onView(withId(R.id.deckTitlePlaceholder)).check(matches(withText(containsString("Test Deck"))));
    }
}
