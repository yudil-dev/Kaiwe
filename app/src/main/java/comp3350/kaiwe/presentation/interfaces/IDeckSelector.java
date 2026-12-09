package comp3350.kaiwe.presentation.interfaces;

import android.content.Context;
import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.logic.exceptions.UserDeckNotSelectedException;

/**
 * IDeckSelector
 * Interface defining the contract for deck selection and creation functionality.
 */
public interface IDeckSelector {
    interface OnDeckSelectedListener {
        void onDeckSelected(Deck deck) throws UserDeckNotSelectedException, UserNotLoggedInException;
    }

    void showDeckSelectorBottomSheet(Context context, AppManager appManager, OnDeckSelectedListener listener);
    void showCreateDeckDialog(Context context, AppManager appManager, OnDeckSelectedListener listener);
}
