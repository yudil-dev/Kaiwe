package comp3350.kaiwe.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.logic.AccountManager;
import comp3350.kaiwe.logic.LoginManager;
import comp3350.kaiwe.logic.UserManager;
import comp3350.kaiwe.logic.exceptions.InvalidCredentialsException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.UserPersistenceFake;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;

/**
 * Integration tests verifying interaction between UserPersistenceFake,
 * AccountManager, LoginManager, and UserManager.
 */
public class UserAccountIntegrationTest {

    private IUserPersistence userPersistence;
    private IDeckPersistence deckPersistence;
    private IFlashCardPersistence flashCardPersistence;
    private AccountManager accountManager;
    private LoginManager loginManager;

    @BeforeEach
    public void setUp() throws Exception {
        userPersistence = new UserPersistenceFake();
        deckPersistence = mock(IDeckPersistence.class);
        flashCardPersistence = mock(IFlashCardPersistence.class);

        accountManager = new AccountManager(userPersistence, deckPersistence, flashCardPersistence);
        loginManager = new LoginManager(userPersistence);
    }

    @Test
    @DisplayName("Integration: Account creation creates user, default deck, default card, and saves to persistence")
    public void testCreateAccountIntegration() throws Exception {
        User newUser = accountManager.createAccount("test", "password123");

        assertNotNull(newUser);
        assertEquals("test", newUser.getUsername());
        assertEquals("password123", newUser.getPassword());

        User retrievedUser = userPersistence.getOneUser("test");
        assertNotNull(retrievedUser);
        assertEquals(1, retrievedUser.getDecks().size());
        assertEquals("My First Deck!", retrievedUser.getCurrDeck().getName());
    }

    @Test
    @DisplayName("Integration: LoginManager authenticates created user from persistence")
    public void testLoginIntegration() throws Exception {
        accountManager.createAccount("john_test", "securepass");

        loginManager.loginUser("john_test", "securepass");

        User loggedInUser = loginManager.getUser();
        assertNotNull(loggedInUser);
        assertEquals("john_test", loggedInUser.getUsername());
    }

    @Test
    @DisplayName("Integration: Invalid login throws InvalidCredentialsException")
    public void testInvalidLoginThrowsException() {
        assertThrows(InvalidCredentialsException.class, () ->
                loginManager.loginUser("nonexistent", "wrongpass")
        );
    }

    @Test
    @DisplayName("Integration: UserManager manages decks for authenticated user")
    public void testUserManagerDeckIntegration() throws Exception {
        loginManager.loginUser("admin", "admin");
        User admin = loginManager.getUser();

        UserManager userManager = new UserManager(admin);

        Deck newDeck = new Deck(1, "Physics");
        userManager.addDeck(newDeck);

        assertTrue(userManager.hasDeck(newDeck));

        userManager.setCurrDeck(newDeck);
        assertEquals("Physics", userManager.getCurrDeck().getName());
    }
}
