package comp3350.kaiwe.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.verify;

import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;
import comp3350.kaiwe.logic.exceptions.UsernameInUseException;
import comp3350.kaiwe.logic.user.AccountManager;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;

public class AccountManagerTest {

    @Test
    @DisplayName("Valid Account Creation")
    public void validAccountCreationTest() {

        IUserPersistence userPersistence = mock(IUserPersistence.class);
        IDeckPersistence deckPersistence = mock(IDeckPersistence.class);
        IFlashCardPersistence flashCardPersistence = mock(IFlashCardPersistence.class);
        AccountManager manager = new AccountManager(userPersistence, deckPersistence, flashCardPersistence);
        String username = "default";
        String password = "default";

        try {
            User createdUser = manager.createAccount(username, password);

            assertNotNull(createdUser);
            assertEquals(username, createdUser.getUsername());
            assertEquals(password, createdUser.getPassword());
            verify(userPersistence).saveUser(createdUser);
        } catch (EmptyFieldsException | UsernameInUseException | EmptyPromptException | EmptyAnswerException e) {
            fail();
        }
    }
}
