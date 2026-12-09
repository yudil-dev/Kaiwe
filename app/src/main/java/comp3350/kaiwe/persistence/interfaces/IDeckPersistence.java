package comp3350.kaiwe.persistence.interfaces;

import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

public interface IDeckPersistence {

   /**
     * Retrieves all decks that belong to one user in a database.
     *
     * @param username name of the user to retrieve cards from
     * @return list of all decks that belong to the specified user
     * @throws EmptyPromptException if a returned deck has any cards with an empty prompt.
     * @throws EmptyAnswerException if a returned deck has any cards with an empty answer.
     */
    List<Deck> getDecksForUser(String username) throws EmptyPromptException, EmptyAnswerException;

    /**
     * Adds one deck into a database.
     *
     * @param currUser The user that the deck belongs to.
     * @param deck the deck to add into the table.
     * @return ID of the deck.
     */
    int saveDeck(User currUser, Deck deck);

    /**
     * Updates an existing deck's stored roperties.
     *
     * @param deck deck containing updated state to persist, matched by its identifier
     */
    void updateDeck(Deck deck);

    /**
     * Removes an existing deck and its associated persistence records from the data store.
     *
     * @param deck deck to delete, matched by its identifier
     */
    void deleteDeck(Deck deck);
}