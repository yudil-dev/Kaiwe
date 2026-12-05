package comp3350.kaiwe.presentation.controller;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

/**
 * SearchHelper provides utility methods to set up search bar text change listeners
 * across deck selection and card management.
 */
public class SearchHelper {

    public interface OnSearchQueryListener {
        void onQueryChanged(String query);
    }

    public static void setupSearch(EditText searchEditText, OnSearchQueryListener listener) {
        if (searchEditText != null && listener != null) {
            searchEditText.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    listener.onQueryChanged(s != null ? s.toString() : "");
                }

                @Override
                public void afterTextChanged(Editable s) {}
            });
        }
    }
}
