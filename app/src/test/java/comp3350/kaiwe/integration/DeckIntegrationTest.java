package comp3350.kaiwe.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.logic.DeckReader;
import comp3350.kaiwe.logic.DeckWriter;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.persistence.DeckPersistenceStub;
import comp3350.kaiwe.persistence.IDeckPersistence;

/**
 * Integration tests verifying interaction between Persistence (Test Database),
 * Domain Model (Deck/FlashCard), Logic Layer (DeckReader & DeckWriter),
 * and Observer notification mechanisms.
 */
public class DeckIntegrationTest {

    private Deck deck;
    private DeckReader deckReader;
    private DeckWriter deckWriter;
    private TestObserver testObserver;



    @BeforeEach
    public void setUp() throws Exception {
        IDeckPersistence persistence = new DeckPersistenceStub();
        deck = persistence.load();

        deckReader = new DeckReader(deck);
        deckWriter = new DeckWriter(deck);

        testObserver = new TestObserver();
        deckWriter.registerObserver(testObserver);
    }

    @Test
    @DisplayName("Integration: Persistence stub loads default deck into DeckReader and DeckWriter")
    public void testPersistenceToLogicIntegration() {
        assertNotNull(deck);
        assertNotNull(deckReader.getDeckName());
        assertTrue(deckReader.getTotalCardCount() > 0, "Initial deck should contain cards loaded from persistence");
    }

    @Test
    @DisplayName("Integration: Adding a card via DeckWriter updates DeckReader and notifies Observers")
    public void testAddCardIntegration() throws Exception {
        int initialCount = deckReader.getTotalCardCount();

        deckWriter.addCard("What is 2 + 2?", "4");

        assertEquals(initialCount + 1, deckReader.getTotalCardCount());
        assertEquals(1, testObserver.getUpdateCount(), "Observer should be notified when a card is added");

        FlashCard addedCard = deckReader.getCard(initialCount);
        assertEquals("What is 2 + 2?", addedCard.getPrompt());
        assertEquals("4", addedCard.getAnswer());
    }

    @Test
    @DisplayName("Integration: Updating a card via DeckWriter reflects in DeckReader and notifies Observers")
    public void testUpdateCardIntegration() throws Exception {
        int editIndex = 0;

        deckWriter.updateCard(editIndex, "Updated Prompt", "Updated Answer");

        assertEquals(1, testObserver.getUpdateCount(), "Observer should be notified when a card is updated");
        assertEquals("Updated Prompt", deckReader.getCard(editIndex).getPrompt());
        assertEquals("Updated Answer", deckReader.getCard(editIndex).getAnswer());
    }

    @Test
    @DisplayName("Integration: Deleting the last card auto-adjusts index and notifies Observers without crashing")
    public void testRemoveCardIntegration() throws Exception {
        // Advance reader to the end of the deck
        while (deckReader.getCurrCardIndex() < deckReader.getTotalCardCount() - 1) {
            deckReader.getNextCard();
        }

        int lastIndex = deckReader.getCurrCardIndex();
        int initialCount = deckReader.getTotalCardCount();

        deckWriter.removeCard(lastIndex);

        assertEquals(initialCount - 1, deckReader.getTotalCardCount());
        assertEquals(1, testObserver.getUpdateCount());
        // Verify current card index automatically adjusted and remains valid
        assertTrue(deckReader.getCurrCardIndex() < deckReader.getTotalCardCount());
        assertNotNull(deckReader.getCurrentCard());
    }

    @Test
    @DisplayName("Integration: Resetting deck via DeckWriter resets all card states and observer is notified")
    public void testResetDeckIntegration() {
        deckWriter.markCurrentCardKnown();
        assertTrue(deckReader.getCurrentCard().isKnown());

        int countBeforeReset = testObserver.getUpdateCount();
        deckWriter.resetDeck();

        assertEquals(countBeforeReset + 1, testObserver.getUpdateCount());
        assertEquals(0, deckReader.getCurrCardIndex());
        assertFalse(deckReader.getCurrentCard().isKnown());
    }
}
