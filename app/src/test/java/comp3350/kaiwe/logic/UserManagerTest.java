package comp3350.kaiwe.logic;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import java.util.HashSet;
import java.util.Set;

import comp3350.kaiwe.logic.exceptions.NullDeckException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;

public class UserManagerTest {
    User mockUser;
    UserManager manager;

    @BeforeEach
    public void setup() {
        mockUser = mock(User.class);

        manager = new UserManager(mockUser);
    }

    @Test
    @DisplayName("Add Valid Deck to User")
    public void validDeckAdditionTest() throws NullDeckException{

        //Arrange
        Set<Deck> decks = new HashSet<>();
        when(mockUser.getDecks()).thenReturn(decks);
        Deck d = new Deck("Default Deck");

        //Act
        manager.addDeck(d);

        //Assert
        assertTrue(manager.hasDeck(d));
    }

    @Test
    @DisplayName("Adding empty deck to user throws Exception")
    public void nullDeckAdditionTest(){
        Set<Deck> decks = new HashSet<>();
        when(mockUser.getDecks()).thenReturn(decks);
        assertThrows(NullDeckException.class, () -> manager.addDeck(null));
    }

    @Test
    @DisplayName("Remove Deck From user")
    public void removeDeckTest() throws NullDeckException{
        //Arrange
        Set<Deck> decks = new HashSet<>();
        when(mockUser.getDecks()).thenReturn(decks);
        Deck d = new Deck("Default Deck");
        manager.addDeck(d);

        //Act
        manager.removeDeck(d);

        //Assert
        assertFalse(manager.hasDeck(d));
    }

    @Test
    @DisplayName("valid username change")
    public void validChangeUsernameTest() throws NullDeckException{
        //finish this later
    }


}
