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

public class AccountManager {
    IFlashCardPersistence flashcardPersistence;
    IDeckPersistence deckPersistence;
    IUserPersistence userPersistence;

    public AccountManager(IUserPersistence userPersistence, IDeckPersistence deckPersistence, IFlashCardPersistence flashcardPersistence) {
        this.flashcardPersistence = flashcardPersistence;
        this.userPersistence = userPersistence;
        this.deckPersistence = deckPersistence;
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
        userPersistence.updateSelectedDeck(defaultDeck.getID(), createdUser.getUsername());
        createdUser.addDeck(defaultDeck);
        createdUser.setLastSelectedDeck(defaultDeck);

        return createdUser;
    }
}
