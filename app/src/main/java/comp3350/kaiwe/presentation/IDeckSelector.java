package comp3350.kaiwe.presentation;

import android.content.Context;
import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.objects.Deck;

/**
 * IDeckSelector
 * Interface defining the contract for deck selection and creation functionality.
 */
public interface IDeckSelector {
    interface OnDeckSelectedListener {
        void onDeckSelected(Deck deck);
    }

    void showDeckSelectorBottomSheet(Context context, AppManager appManager, OnDeckSelectedListener listener);
    void showCreateDeckDialog(Context context, AppManager appManager, OnDeckSelectedListener listener);
}
