package comp3350.kaiwe.presentation;

import android.content.Context;

import comp3350.kaiwe.AppManager;

/**
 * Interface for deck selection processes
 * The V2 version is currently used for only the practice tab
 */

public interface IDeckSelectorV2 {
    void showDeckSelectorBottomSheet(Context context, AppManager appManager);
}
