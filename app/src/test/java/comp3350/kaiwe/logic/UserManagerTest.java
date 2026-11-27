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
import comp3350.kaiwe.logic.exceptions.NullDeckException;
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
}
