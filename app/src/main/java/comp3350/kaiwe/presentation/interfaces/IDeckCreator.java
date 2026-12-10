package comp3350.kaiwe.presentation.interfaces;

import android.content.Context;

import comp3350.kaiwe.logic.deck.DeckWriter;

public interface IDeckCreator {

    void showCreateDeckDialog(Context context, IDeckSelector.OnDeckSelectedListener listener, DeckWriter deckWriter);

}
