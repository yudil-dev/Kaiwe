package comp3350.kaiwe.persistence;

import comp3350.kaiwe.objects.Deck;

public interface IDeckPersistence {
    Deck load();
    void save();
}
