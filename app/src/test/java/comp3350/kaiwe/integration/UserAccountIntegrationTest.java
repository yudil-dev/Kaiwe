package comp3350.kaiwe.integration;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import comp3350.kaiwe.logic.DeckReader;
import comp3350.kaiwe.logic.DeckWriter;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.persistence.DeckPersistenceStub;
import comp3350.kaiwe.persistence.IDeckPersistence;

/**
 * Integration tests verifying interaction between Persistence (Stub),
 * Domain Model (Deck/FlashCard), Logic Layer (DeckReader & DeckWriter),
 * and Observer notification mechanisms.
 */
public class UserAccountIntegrationTest {

    private Deck deck;
    private TestObserver testObserver;

    @BeforeEach
    public void setUp() throws Exception {
        IDeckPersistence persistence = new DeckPersistenceStub();
        deck = persistence.load();

        // setup user?

        testObserver = new TestObserver();
        // reguster obserbver?
    }

    // tests.....

}
