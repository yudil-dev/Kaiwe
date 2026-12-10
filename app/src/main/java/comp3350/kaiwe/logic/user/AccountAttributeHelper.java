package comp3350.kaiwe.logic.user;

import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;

/**
 * AccountAttributeHelper
 * Helps ensure account fields are in a valid state and reduces duplicated logic
 */

public class AccountAttributeHelper {
    public static void verifyAccountAttributeValidity(String attribute) throws EmptyFieldsException {
        if (attribute == null || attribute.trim().isEmpty()) {
            throw new EmptyFieldsException();
        }
    }
}
