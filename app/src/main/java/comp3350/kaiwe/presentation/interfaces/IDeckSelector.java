package comp3350.kaiwe.presentation.interfaces;

import android.content.Context;
import comp3350.kaiwe.AppManager;

/**
 * IDeckSelector
 * Interface defining the contract for deck selection and creation functionality.
 */
public interface IDeckSelector {
    interface OnDeckSelectedListener {
        void onDeckSelected();
    }

    void showDeckSelectorBottomSheet(Context context, AppManager appManager, OnDeckSelectedListener listener);
    void showCreateDeckDialog(Context context, OnDeckSelectedListener listener);
}
