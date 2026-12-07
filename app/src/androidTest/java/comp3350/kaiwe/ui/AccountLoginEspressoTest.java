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
import comp3350.kaiwe.presentation.model.AccountLoginActivity;

/**
 * Espresso UI integration test for AccountLoginActivity flow using JUnit 5.
 */
public class AccountLoginEspressoTest {

    private ActivityScenario<AccountLoginActivity> scenario;

    @BeforeEach
    public void setUp() {
        scenario = ActivityScenario.launch(AccountLoginActivity.class);
    }

    @AfterEach
    public void tearDown() {
        if (scenario != null) {
            scenario.close();
        }
    }

    @Test
    @DisplayName("UI: Login view elements are displayed")
    public void testLoginViewElementsDisplayed() {
        onView(withId(R.id.editTextUsername)).check(matches(isDisplayed()));
        onView(withId(R.id.editTextPassword)).check(matches(isDisplayed()));
        onView(withId(R.id.buttonLogin)).check(matches(isDisplayed()));
        onView(withId(R.id.buttonCreateAccount)).check(matches(isDisplayed()));
    }

    @Test
    @DisplayName("UI: Switching between login and create account fragments")
    public void testSwitchToCreateAccountAndReturn() {
        // Switch to Create Account screen
        onView(withId(R.id.buttonCreateAccount)).perform(click());
        onView(withId(R.id.buttonLogin2)).check(matches(isDisplayed()));

        // Return back to login screen
        onView(withId(R.id.buttonLogin2)).perform(click());
        onView(withId(R.id.buttonLogin)).check(matches(isDisplayed()));
    }

    @Test
    @DisplayName("UI: Successful login navigates to MainActivity")
    public void testLoginWithAdminCredentialsNavigatesToMain() {
        onView(withId(R.id.editTextUsername)).perform(typeText("admin"), closeSoftKeyboard());
        onView(withId(R.id.editTextPassword)).perform(typeText("admin"), closeSoftKeyboard());
        onView(withId(R.id.buttonLogin)).perform(click());

        // Verify navigation to MainActivity (main bottom nav bar displayed)
        onView(withId(R.id.main_navigation_bar)).check(matches(isDisplayed()));
    }
}
