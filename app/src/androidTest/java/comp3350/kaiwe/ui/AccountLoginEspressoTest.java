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

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import comp3350.kaiwe.R;
import comp3350.kaiwe.presentation.model.AccountLoginActivity;

/**
 * Espresso UI integration test for AccountLoginActivity flow.
 */
public class AccountLoginEspressoTest {

    @Rule
    public ActivityScenarioRule<AccountLoginActivity> activityRule =
            new ActivityScenarioRule<>(AccountLoginActivity.class);

    @Test
    public void testLoginViewElementsDisplayed() {
        onView(withId(R.id.editTextUsername)).check(matches(isDisplayed()));
        onView(withId(R.id.editTextPassword)).check(matches(isDisplayed()));
        onView(withId(R.id.buttonLogin)).check(matches(isDisplayed()));
        onView(withId(R.id.buttonCreateAccount)).check(matches(isDisplayed()));
    }

    @Test
    public void testSwitchToCreateAccountAndReturn() {
        // switch to create account screen
        onView(withId(R.id.buttonCreateAccount)).perform(click());
        onView(withId(R.id.buttonLogin2)).check(matches(isDisplayed()));

        // return to login screen
        onView(withId(R.id.buttonLogin2)).perform(click());
        onView(withId(R.id.buttonLogin)).check(matches(isDisplayed()));
    }

    @Test
    public void testLoginWithAdminCredentialsNavigatesToMain() {
        onView(withId(R.id.editTextUsername)).perform(typeText("admin"), closeSoftKeyboard());
        onView(withId(R.id.editTextPassword)).perform(typeText("admin"), closeSoftKeyboard());
        onView(withId(R.id.buttonLogin)).perform(click());

        // (main bottom nav bar displayed)
        onView(withId(R.id.main_navigation_bar)).check(matches(isDisplayed()));
    }

    @Test
    public void testLogout() {
        onView(withId(R.id.editTextUsername)).perform(typeText("admin"), closeSoftKeyboard());
        onView(withId(R.id.editTextPassword)).perform(typeText("admin"), closeSoftKeyboard());
        onView(withId(R.id.buttonLogin)).perform(click());

        onView(withId(R.id.nav_account_management)).perform(click());

        onView(withId(R.id.buttonLogout)).perform(click());

        // verify returning to login screen
        onView(withId(R.id.buttonLogin)).check(matches(isDisplayed()));
    }
}
