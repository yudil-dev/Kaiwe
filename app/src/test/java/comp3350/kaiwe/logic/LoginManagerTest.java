package comp3350.kaiwe.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;
import comp3350.kaiwe.logic.exceptions.InvalidCredentialsException;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;

public class LoginManagerTest {

    LoginManager manager;
    IUserPersistence mockPersistence;

    @BeforeEach
    public void setup() {
        mockPersistence = mock(IUserPersistence.class);
        manager = new LoginManager(mockPersistence);
    }

    @Test
    @DisplayName("Login a Valid User")
    public void validUserLoginTest() throws EmptyPromptException, EmptyAnswerException {

        //Arrange
        User expectedUser = new User("default", "default");
        when(mockPersistence.getOneUser("default")).thenReturn(expectedUser);

        //Act
        try {
            manager.loginUser("default", "default");
        }
        catch (InvalidCredentialsException | EmptyFieldsException ignored) {}


        //Assert
        assertEquals(expectedUser, manager.getUser());
    }

    @Test
    @DisplayName("Non-Existent User Login Test ")
    public void nonExistentUserLoginTest() throws EmptyPromptException, EmptyAnswerException {
        //Arrange
        String nonExistentUsername = "aaaa";
        String nonExistentUserPassword = "aaaa";

        when(mockPersistence.getOneUser(nonExistentUsername)).thenReturn(null);

        //Assert
        assertThrows(
                InvalidCredentialsException.class,
                ()-> manager.loginUser(nonExistentUsername, nonExistentUserPassword)
        );
    }

    @Test
    @DisplayName("Invalid Credentials Login Test")
    public void invalidCredentialsLoginTest() throws EmptyPromptException, EmptyAnswerException {
        //Arrange
        User expectedUser = new User("default", "default");
        when(mockPersistence.getOneUser("default")).thenReturn(expectedUser);

        //Assert
        assertThrows(
                InvalidCredentialsException.class,
                ()-> manager.loginUser("default", "wrongPassword")
        );

        //null username and password
        assertThrows(
                EmptyFieldsException.class,
                ()-> manager.loginUser(null, null)
        );

        //empty username and password
        assertThrows(
                EmptyFieldsException.class,
                ()-> manager.loginUser("   ", "    ")
        );
    }

    @Test
    @DisplayName("Ensures no user is returned after it's account has been logged out")
    public void testLogout() throws InvalidCredentialsException, EmptyPromptException, EmptyFieldsException, EmptyAnswerException {

        User expectedUser = new User("default", "default");
        when(mockPersistence.getOneUser("default")).thenReturn(expectedUser);

        manager.loginUser("default", "default");
        assertEquals(expectedUser, manager.getUser());

        manager.logout();
        assertNull(manager.getUser());
    }
}
