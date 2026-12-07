package comp3350.kaiwe.logic;

import java.util.ArrayList;

import comp3350.kaiwe.logic.exceptions.DeckNotInUserException;
import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;
import comp3350.kaiwe.logic.exceptions.NullDeckException;
import comp3350.kaiwe.logic.exceptions.PasswordMismatchException;
import comp3350.kaiwe.logic.exceptions.PasswordsConfirmationDifferException;
import comp3350.kaiwe.logic.exceptions.ReusedPasswordException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;

/**
 * UserManager
 * Manages the properties of a user
 */

public class UserManager {

    User user;
    IUserPersistence userPersistence;
    public UserManager(User user, IUserPersistence userPersistence) {
        this.user = user;
        this.userPersistence = userPersistence;
    }

    public void addDeck(Deck deck) throws NullDeckException{
        if (deck == null) {
            throw new NullDeckException();
        }
        user.addDeck(deck);

    }

    public String getUsername() {
        return this.user.getUsername();
    }

    public boolean hasDeck(Deck deck) {
        return user.containsDeck(deck);
    }

    public void removeDeck(Deck deck) {
        user.removeDeck(deck);
    }

    public Deck getCurrSelectedDeck() {
        Deck selected = user.getLastSelectedDeck();
        if (selected == null && !user.getDecks().isEmpty()) {
            selected = user.getDecks().iterator().next();
            user.setLastSelectedDeck(selected);
            if (userPersistence != null) {
                userPersistence.updateSelectedDeck(selected.getID(), user.getUsername());
            }
        }
        return selected;
    }

    public Deck getCurrManagedDeck() {
        return user.getCurrManageDeckSelected();
    }

    public void setCurrManagedDeck(Deck deck) throws DeckNotInUserException {
        if (!user.containsDeck(deck)) {
            throw new DeckNotInUserException();
        }
        user.setCurrManageDeckSelected(deck);
    }

    public void setCurrSelectedDeck(Deck deck) throws DeckNotInUserException {
        if (!user.containsDeck(deck)) {
            throw new DeckNotInUserException();
        }
        user.setLastSelectedDeck(deck);
        userPersistence.updateSelectedDeck(deck.getID(), user.getUsername());
    }

    public ArrayList<Deck> getDecks() {
        return new ArrayList<>(this.user.getDecks());
    }

    /**
     * @param oldPassword verification of the user's authority
     * @param newPassword the new password the user desires
     * @param newPasswordConfirmation a confirmation so the user can be sure they typed the password correctly
     * @throws EmptyFieldsException if the new password doesn't have anything
     * @throws PasswordMismatchException if the old password isn't accurate to the account password
     * @throws ReusedPasswordException if the user inputs the same password that is currently used
     */
    public void updatePassword(String oldPassword, String newPassword, String newPasswordConfirmation)
            throws EmptyFieldsException, PasswordMismatchException, ReusedPasswordException, PasswordsConfirmationDifferException {
        if (!oldPassword.equals(this.user.getPassword())) {
            throw new PasswordMismatchException();
        }
        if (newPassword.trim().isEmpty()) {
            throw new EmptyFieldsException();
        }
        if (!newPassword.equals(newPasswordConfirmation)) {
            throw new PasswordsConfirmationDifferException();
        }
        if (newPassword.equals(oldPassword)) {
            throw new ReusedPasswordException();
        }

        this.userPersistence.updatePassword(this.user.getUsername(), newPassword);
        this.user.setPassword(newPassword);
    }

    // Methods for updating streak information

    public void incrementStreak() {
        user.incrementStreak();
        if (userPersistence != null) {
            userPersistence.updateUserStreak(user);
        }
    }

    public void setStreak(int streak) {
        user.setStreak(streak);
        if (userPersistence != null) {
            userPersistence.updateUserStreak(user);
        }
    }

    public int getStreak() {
        return user.getStreak();
    }

    public String getLastLogin() {
        return user.getLastLogin();
    }

    public void setLastLogin(String date) {
        user.setLastLogin(date);
        if (userPersistence != null) {
            userPersistence.updateUserStreak(user);
        }
    }
}
