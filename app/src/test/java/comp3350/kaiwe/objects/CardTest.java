package comp3350.kaiwe.objects;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CardTest {
    @Test
    public void retrieveID() {
        Card card = new Card(42, 0, "", "");
        assertEquals(42, card.getID());
    }

    @Test
    public void retrieveDeckID() {
        Card card = new Card(0, 42, "", "");
        assertEquals(42, card.getDeckID());
    }

    @Test
    public void retrievePrompt() {
        Card card = new Card(0, 0, "What is the Answer to the Ultimate Question of Life, the Universe, and Everything?", "");
        assertEquals("What is the Answer to the Ultimate Question of Life, the Universe, and Everything?", card.getPrompt());
    }

    @Test public void retrieveAnswer() {
        Card card = new Card(0, 0, "", "Forty-Two");
        assertEquals("Forty-Two", card.getAnswer());
    }
}
