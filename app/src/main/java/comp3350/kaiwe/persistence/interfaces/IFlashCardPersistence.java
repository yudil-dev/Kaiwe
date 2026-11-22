package comp3350.kaiwe.persistence.interfaces;

import java.util.List;

import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

public interface IFlashCardPersistence {
    /**
     * Retrieves all cards that belong to one deck
     *
     * @param deckID identifier of the deck to retrieve cards from
     * @return list of all cards inside the specified deck
     * @throws EmptyPromptException if a returned card has an empty prompt.
     * @throws EmptyAnswerException if a returned card has an empty answer.
     */
    List<FlashCard> getCardsFromDeck(int deckID) throws EmptyPromptException, EmptyAnswerException;

    /**
     * Deletes one flash card from the database.
     *
     * @param fc the flash card to delete from the table.
     */
    void deleteFlashCard(FlashCard fc);

    /**
     * Modifies one flash card inside the database.
     *
     * @param fc the flash card to modify inside the table
     */
    void updateFlashCard(FlashCard fc) throws EmptyPromptException, EmptyAnswerException;

    /** Adds one flash card into the database.
     *
     * @param currDeck The deck that the flash card belongs to.
     * @param fc the flash card to add into the table
     */
    void saveFlashCard(Deck currDeck, FlashCard fc);
}