package comp3350.kaiwe.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.logic.FlashCardReader;
import comp3350.kaiwe.logic.FlashCardWriter;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.User;
import comp3350.kaiwe.persistence.UserPersistenceFake;
import comp3350.kaiwe.persistence.interfaces.IFlashCardPersistence;
import comp3350.kaiwe.persistence.interfaces.IUserPersistence;

/**
 * Integration tests verifying interaction between User/Deck domain models,
 * Persistence layer, and FlashCardReader/FlashCardWriter logic layer.
 */
public class DeckIntegrationTest {

    private User user;
    private Deck deck;
    private FlashCardReader flashCardReader;
    private FlashCardWriter flashCardWriter;
    private IFlashCardPersistence flashCardPersistence;

    @BeforeEach
    public void setUp() throws Exception {
        IUserPersistence userPersistence = new UserPersistenceFake();
        user = userPersistence.getOneUser("admin");
        deck = user.getCurrDeck();

        flashCardPersistence = mock(IFlashCardPersistence.class);
        flashCardReader = new FlashCardReader(deck);
        flashCardWriter = new FlashCardWriter(deck, flashCardPersistence);
    }

    @Test
    @DisplayName("Integration: Default user deck is loaded into FlashCardReader and FlashCardWriter")
    public void testFlashCardReaderReadsInitialDeckFromUser() {
        assertNotNull(user);
        assertNotNull(deck);
        assertNotNull(flashCardReader.getDeckName());
        assertTrue(flashCardReader.getTotalCardCount() > 0, "Initial deck should contain cards");
    }

    @Test
    @DisplayName("Integration: Adding a card via FlashCardWriter updates Deck/Reader and calls persistence")
    public void testAddCardIntegration() throws Exception {
        int initialCount = flashCardReader.getTotalCardCount();

        flashCardWriter.addCard("What is 2 + 2?", "4", 999);

        assertEquals(initialCount + 1, flashCardReader.getTotalCardCount());

        FlashCard addedCard = flashCardReader.getCard(initialCount);
        assertEquals("What is 2 + 2?", addedCard.getPrompt());
        assertEquals("4", addedCard.getAnswer());
        assertEquals(999, addedCard.getID());

        verify(flashCardPersistence).saveFlashCard(deck, addedCard);
    }

    @Test
    @DisplayName("Integration: Updating a card via FlashCardWriter reflects in FlashCardReader and persistence")
    public void testUpdateCardIntegration() throws Exception {
        int editIndex = 0;

        flashCardWriter.updateCard(editIndex, "Updated Prompt", "Updated Answer");

        assertEquals("Updated Prompt", flashCardReader.getCard(editIndex).getPrompt());
        assertEquals("Updated Answer", flashCardReader.getCard(editIndex).getAnswer());

        verify(flashCardPersistence).updateFlashCard(flashCardReader.getCard(editIndex));
    }

    @Test
    @DisplayName("Integration: Deleting a card auto-adjusts reader index and calls persistence delete")
    public void testRemoveCardIntegration() throws Exception {
        while (flashCardReader.getCurrCardIndex() < flashCardReader.getTotalCardCount() - 1) {
            flashCardReader.getNextCard();
        }

        int lastIndex = flashCardReader.getCurrCardIndex();
        int initialCount = flashCardReader.getTotalCardCount();
        FlashCard cardToRemove = flashCardReader.getCard(lastIndex);

        flashCardWriter.removeCard(lastIndex);

        assertEquals(initialCount - 1, flashCardReader.getTotalCardCount());
        assertTrue(flashCardReader.getCurrCardIndex() < flashCardReader.getTotalCardCount());
        assertNotNull(flashCardReader.getCurrentCard());

        verify(flashCardPersistence).deleteFlashCard(cardToRemove);
    }

    @Test
    @DisplayName("Integration: Resetting deck via FlashCardWriter resets all cards to unlearned")
    public void testResetDeckIntegration() {
        flashCardWriter.markCurrentCardKnown();
        assertTrue(flashCardReader.getCurrentCard().isKnown());

        flashCardWriter.resetDeck();

        assertEquals(0, flashCardReader.getCurrCardIndex());
        assertFalse(flashCardReader.getCurrentCard().isKnown());
    }
}
