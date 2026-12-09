package comp3350.kaiwe.integration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import android.content.Context;

import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.time.LocalDate;

import comp3350.kaiwe.logic.user.AccountManager;
import comp3350.kaiwe.logic.user.LoginManager;
import comp3350.kaiwe.logic.user.UserManager;
import comp3350.kaiwe.logic.exceptions.DeckNotInUserException;
import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;
import comp3350.kaiwe.logic.exceptions.InvalidCredentialsException;
import comp3350.kaiwe.logic.exceptions.NullDeckException;
import comp3350.kaiwe.logic.exceptions.UsernameInUseException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;
import comp3350.kaiwe.persistence.sqlite.DeckPersistenceSQLite;
import comp3350.kaiwe.persistence.sqlite.FlashCardPersistenceSQLite;
import comp3350.kaiwe.persistence.sqlite.PersistenceSQLite;
import comp3350.kaiwe.persistence.sqlite.UserPersistenceSQLite;

/**
 * Integration tests verifying interaction between
 * AccountManager, LoginManager, UserManager and UserPersistenceSQLite, DeckPersistenceSQLite.
 */
@RunWith(AndroidJUnit4.class)
public class UserAccountIntegrationTest {

    private IUserPersistence userPersistence;
    private AccountManager accountManager;
    private LoginManager loginManager;
    private SupportSQLiteOpenHelper helper;

    @Before
    public void setUp() {
        Context context = ApplicationProvider.getApplicationContext();

        helper = PersistenceSQLite.createHelper(context, true);

        userPersistence = new UserPersistenceSQLite(helper);
        IDeckPersistence deckPersistence = new DeckPersistenceSQLite(helper);
        IFlashCardPersistence flashCardPersistence = new FlashCardPersistenceSQLite(helper);

        accountManager = new AccountManager(userPersistence, deckPersistence, flashCardPersistence);
        loginManager = new LoginManager(userPersistence);
    }

    @After
    public void tearDown() {
        helper.close();
    }

    @Test
    public void testCreateAccountIntegration() throws EmptyPromptException, UsernameInUseException, EmptyFieldsException, EmptyAnswerException {
        String username = "sqlite_user_" + System.currentTimeMillis();
        User newUser = accountManager.createAccount(username, "password123");

        assertNotNull(newUser);
        assertEquals(username, newUser.getUsername());

        // Verify retrieval directly from SQLite persistence
        User retrievedUser = userPersistence.getOneUser(username);
        assertNotNull("User should be persisted in SQLite", retrievedUser);
        assertEquals(username, retrievedUser.getUsername());
        assertEquals("password123", retrievedUser.getPassword());
        assertNotNull("Default deck should be saved in SQLite for user", retrievedUser.getLastSelectedDeck());
    }

    @Test
    public void testLoginIntegration() throws EmptyPromptException, UsernameInUseException, EmptyFieldsException, EmptyAnswerException, InvalidCredentialsException {
        String username = "login_user_" + System.currentTimeMillis();
        accountManager.createAccount(username, "securepass");

        loginManager.loginUser(username, "securepass");

        User loggedInUser = loginManager.getUser();
        assertNotNull(loggedInUser);
        assertEquals(username, loggedInUser.getUsername());
    }

    @Test(expected = InvalidCredentialsException.class)
    public void testInvalidLoginThrowsException() throws InvalidCredentialsException, EmptyPromptException, EmptyFieldsException, EmptyAnswerException {
        loginManager.loginUser("nonexistent_user", "wrongpass");
    }

    @Test
    public void testUserManagerDeckIntegration() throws InvalidCredentialsException, EmptyPromptException, EmptyFieldsException, EmptyAnswerException, NullDeckException, DeckNotInUserException {
        loginManager.loginUser("admin", "admin");
        User admin = loginManager.getUser();

        UserManager userManager = new UserManager(admin, userPersistence);

        Deck newDeck = new Deck(100, "Physics");
        Deck secondDeck = new Deck(101, "Physics2");
        userManager.addDeck(newDeck);
        userManager.addDeck(secondDeck);

        assertTrue(userManager.hasDeck(newDeck));

        userManager.setCurrSelectedDeck(secondDeck);
        assertEquals("Physics2", userManager.getCurrSelectedDeck().getName());

        int retrievedIndex = userPersistence.getLastSelectedDeckId(admin.getUsername());
        assertEquals(101, retrievedIndex);
    }

    @Test
    public void testUserStreaks() throws EmptyPromptException, EmptyAnswerException {
        User u = this.userPersistence.getOneUser("admin");
        UserManager um = new UserManager(u, this.userPersistence);

        assertEquals(0, u.getStreak());

        um.incrementStreak();
        LocalDate today = LocalDate.now();
        um.setLastLogin(today.toString());

        User u2 = this.userPersistence.getOneUser("admin");
        assertEquals(1, u2.getStreak());
        assertEquals(today.toString(), u2.getLastLogin());
    }
}
