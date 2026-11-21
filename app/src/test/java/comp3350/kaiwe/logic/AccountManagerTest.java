package comp3350.kaiwe.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;
import comp3350.kaiwe.logic.exceptions.UsernameInUseException;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.IUserPersistence;

public class AccountManagerTest {

    @Test
    @DisplayName("Valid Account Creation")
    public void validAccountCreationTest() {

        IUserPersistence persistence = mock(IUserPersistence.class);
        AccountManager manager = new AccountManager(persistence);
        String username = "default";
        String password = "default";

        try {
            User createdUser = manager.createAccount(username, password);

            assertNotNull(createdUser);
            assertEquals(username, createdUser.getUsername());
            assertEquals(password, createdUser.getPassword());
            verify(persistence).saveUser(createdUser);
        } catch (EmptyFieldsException | UsernameInUseException e) {
            fail();
        }


    }

}
