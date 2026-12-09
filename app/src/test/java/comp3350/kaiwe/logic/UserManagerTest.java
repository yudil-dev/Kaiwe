package comp3350.kaiwe.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.logic.exceptions.DeckNotInUserException;
import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;
import comp3350.kaiwe.logic.exceptions.NullDeckException;
import comp3350.kaiwe.logic.exceptions.PasswordMismatchException;
import comp3350.kaiwe.logic.exceptions.PasswordsConfirmationDifferException;
import comp3350.kaiwe.logic.exceptions.ReusedPasswordException;
import comp3350.kaiwe.logic.user.UserManager;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;

public class UserManagerTest {
    User user;
    UserManager manager;

    @BeforeEach
    public void setup() {
        user = new User("default", "default");
        manager = new UserManager(user, mock(IUserPersistence.class));
    }

    @Test
    @DisplayName("Add Valid Deck to User")
    public void testValidDeckAddition() throws NullDeckException{

        //Arrange
        Deck d = new Deck(1, "Default Deck");

        //Act
        manager.addDeck(d);

        //Assert
        assertTrue(manager.hasDeck(d));
    }

    @Test
    @DisplayName("Adding empty deck to user throws Exception")
    public void testAddingNullDeckThrowsException(){
        assertThrows(NullDeckException.class, () -> manager.addDeck(null));
    }

    @Test
    @DisplayName("Remove Deck From user")
    public void testRemovingDeckFromUser() throws NullDeckException{
        //Arrange
        Deck d = new Deck(1, "Default Deck");
        manager.addDeck(d);

        //Act
        manager.removeDeck(d);

        //Assert
        assertFalse(manager.hasDeck(d));
    }

    @Test
    @DisplayName("Remove Deck From user")
    public void testCurrManagedDeck() throws DeckNotInUserException {


        Deck d = new Deck(1, "Default Deck");

        assertThrows(DeckNotInUserException.class, () -> {manager.setCurrManagedDeck(d);});

        user.addDeck(d);

        manager.setCurrManagedDeck(d);

        assertEquals(d, manager.getCurrManagedDeck());
    }

    @Test
    @DisplayName("Ensure all invalid password change requests fail appropriately")
    public void testInvalidUserChangePassword() {

        assertThrows(PasswordMismatchException.class,
                () -> manager.updatePassword("defau", "123", "123"));

        assertThrows(EmptyFieldsException.class,
                () -> manager.updatePassword("default", "   ", "   "));

        assertThrows(ReusedPasswordException.class,
                () -> manager.updatePassword("default", "default", "default"));

        assertThrows(PasswordsConfirmationDifferException.class,
                () -> manager.updatePassword("default", "123", "1234"));
    }

    @Test
    @DisplayName("Ensure changing the password updates correctly")
    public void testUserChangePassword() throws EmptyFieldsException {

        manager.updatePassword("default", "123", "123");
        assertEquals("123", user.getPassword());
    }

    @Test
    @DisplayName("Ensure incrementing the streak reflects in the object")
    public void testIncrementStreak() {

        user.setStreak(2);
        manager.incrementStreak();

        assertEquals(3, user.getStreak());
    }

    @Test
    @DisplayName("Ensure that if no deck has been selected, the first one is selected")
    public void testUnsetSelectedDeck() {

        Deck deck = new Deck(3, "MyName");
        Deck deck2 = new Deck(4, "MyName2");
        this.user.addDeck(deck);
        this.user.addDeck(deck2);
        assertEquals(deck, this.manager.getCurrSelectedDeck());
    }
}
