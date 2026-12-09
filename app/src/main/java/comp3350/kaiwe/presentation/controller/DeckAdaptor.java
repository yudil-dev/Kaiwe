package comp3350.kaiwe.presentation.controller;

import android.content.Context;
import android.widget.ArrayAdapter;
import android.widget.Filter;

import java.util.ArrayList;
import java.util.List;

/**
 * DeckAdaptor
 * A wrapper class for customizing the adapter to match Deck logic
 * and needed filtering results
 */

public class DeckAdaptor extends ArrayAdapter<String> {

    private final List<String> originalDeckNames;

    public DeckAdaptor(Context context, int resource, List<String> items) {
        super(context, resource, new ArrayList<>(items));

        originalDeckNames = new ArrayList<>(items);
    }

    @Override
    public Filter getFilter() {
        return new Filter() {

            // Filters based on if a substring is present
            @Override
            protected FilterResults performFiltering(CharSequence constraint) {
                FilterResults results = new FilterResults();
                List<String> matches = new ArrayList<>();

                if (constraint == null || constraint.length() == 0) {
                    matches.addAll(originalDeckNames);
                } else {
                    String query = constraint.toString().toLowerCase().trim();

                    for (String item : originalDeckNames) {
                        if (item.toLowerCase().contains(query)) {
                            matches.add(item);
                        }
                    }
                }

                results.values = matches;
                results.count = matches.size();

                return results;
            }

            // Update with the results
            @Override
            protected void publishResults(CharSequence constraint, FilterResults results) {
                clear();

                List<String> matches = (List<String>) results.values;
                addAll(matches);
                notifyDataSetChanged();
            }
        };
    }
}
