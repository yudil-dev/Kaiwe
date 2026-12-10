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
 * Espresso UI integration test for Deck Selector bottom sheet dialog flow.
 */
public class ManageDecksEspressoTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void setUp() {
        onView(withId(R.id.nav_manage_cards)).perform(click());
        onView(withId(R.id.deckTitlePlaceholder)).perform(click());
    }

    @Test
    public void testManageDecksViewDisplayed() {
        // verify deck list view and create deck button are displayed in bottom sheet
        onView(withId(R.id.deckListView)).check(matches(isDisplayed()));
        onView(withId(R.id.createDeckButton)).check(matches(isDisplayed()));
    }

    @Test
    public void testAddDeck() {
        // click create deck button in bottom sheet
        onView(withId(R.id.createDeckButton)).perform(click());

        // enter deck namne
        onView(withId(R.id.deckNameEdit)).perform(typeText("Test Deck"), closeSoftKeyboard());
        onView(withId(R.id.)).perform(click());

        // deck is now there
        onView(withId(R.id.deckTitlePlaceholder)).check(matches(isDisplayed()));
    }
}
