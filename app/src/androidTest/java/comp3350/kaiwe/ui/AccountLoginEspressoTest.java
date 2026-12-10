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
    // given user is not logged in
    // when they enter valid credentials
    // then they are logged in
    public void testLoginWithAdminCredentialsNavigatesToMain() {
        onView(withId(R.id.editTextUsername)).perform(typeText("admin"), closeSoftKeyboard());
        onView(withId(R.id.editTextPassword)).perform(typeText("admin"), closeSoftKeyboard());
        onView(withId(R.id.buttonLogin)).perform(click());

        // (main bottom nav bar displayed)
        onView(withId(R.id.main_navigation_bar)).check(matches(isDisplayed()));
    }

    @Test
    // given user is logged in
    // when they click logout
    // then they are logged out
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
