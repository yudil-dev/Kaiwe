package comp3350.kaiwe.logic;

import comp3350.kaiwe.logic.exceptions.EmptyFieldsException;
import comp3350.kaiwe.logic.exceptions.UsernameInUseException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.interfaces.IDeckPersistence;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;
import comp3350.kaiwe.presentation.controller.CreateAccountController;

public class AccountManager {
    IFlashCardPersistence flashcardPersistence;
    IDeckPersistence deckPersistence;
    IUserPersistence userPersistence;
    CreateAccountController createAccountController;

    public AccountManager(IUserPersistence userPersistence, IDeckPersistence deckPersistence, IFlashCardPersistence flashcardPersistence) {
        this.flashcardPersistence = flashcardPersistence;
        this.userPersistence = userPersistence;
        this.deckPersistence = deckPersistence;
    }

    /**
     * @param createAccountController a Controller for the Create Account  display
     */
    public void setCreateAccountController(CreateAccountController createAccountController) {
        this.createAccountController = createAccountController;
    }

    public User createAccount(String username, String password)
            throws EmptyFieldsException, UsernameInUseException, EmptyPromptException, EmptyAnswerException {

        if (
                username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty()
        )
        {
            throw new EmptyFieldsException();
        }

        username = username.toLowerCase();

        User existingUser = userPersistence.getOneUser(username);
        if (existingUser != null) {
            throw new UsernameInUseException();
        }

        User createdUser = new User(username, password);
        Deck defaultDeck = new Deck(-1, "My First Deck!");
        createdUser.addDeck(defaultDeck);

        FlashCard defaultFC;
        try {
            defaultFC = new FlashCard("Welcome to Kaiwe!", "Tap Reveal Answer or add your own cards.", 0);
            defaultDeck.addCard(defaultFC);
        } catch (EmptyPromptException | EmptyAnswerException e) {
            throw new RuntimeException(e);
        }


        userPersistence.saveUser(createdUser);
        deckPersistence.saveDeck(createdUser, defaultDeck);
        flashcardPersistence.saveFlashCard(defaultDeck, defaultFC);


        return createdUser;
    }
}
