package comp3350.kaiwe.persistence;

import java.util.List;
import comp3350.kaiwe.objects.Deck;

public interface IDeckPersistence {
    Deck load();
    List<Deck> loadDecks();
}
