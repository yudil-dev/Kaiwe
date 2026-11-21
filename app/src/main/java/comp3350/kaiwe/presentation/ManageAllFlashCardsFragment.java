package comp3350.kaiwe.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.objects.Deck;


public class ManageAllFlashCardsFragment extends Fragment {
    private AppManager appManager;
    private Deck deck;
    private FlashCardAdapter adapter;
    private Button deckTitleButton;

    public ManageAllFlashCardsFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_flashcard_manager, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        this.appManager = (AppManager) requireContext().getApplicationContext();
        this.deck = appManager.getDeckReader().getDeck();

        deckTitleButton = view.findViewById(R.id.textView2);
        if (deckTitleButton != null && deck != null) {
            deckTitleButton.setText(deck.getName() + " ▾");
            deckTitleButton.setOnClickListener(v -> {
                IDeckSelector deckSelector = new DeckSelector();
                deckSelector.showDeckSelectorBottomSheet(requireContext(), appManager, selectedDeck -> {
                    this.deck = appManager.getDeckReader().getDeck();
                    if (deckTitleButton != null && deck != null) {
                        deckTitleButton.setText(deck.getName() + " ▾");
                    }
                    if (adapter != null && deck != null) {
                        adapter.setCards(deck.getCards());
                    }
                });
            });
        }

        RecyclerView recyclerView = view.findViewById(R.id.cardRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.getContext()));
        adapter = new FlashCardAdapter(deck.getCards(), position -> {
            ModifyFlashCardFragment fragment = new ModifyFlashCardFragment();
            Bundle args = new Bundle();
            args.putInt(ModifyFlashCardFragment.EXTRA_CARD_INDEX, position);
            fragment.setArguments(args);

            getParentFragmentManager().beginTransaction()
                    .add(R.id.fragment_container, fragment, "modifyCard")
                    .hide(this)
                    .addToBackStack(null)
                    .commit();
        });
        recyclerView.setAdapter(adapter);

        Button addCard = view.findViewById(R.id.addCard);
        if (addCard != null) {
            addCard.setOnClickListener(v -> {
                ModifyFlashCardFragment fragment = new ModifyFlashCardFragment();
                getParentFragmentManager().beginTransaction()
                        .add(R.id.fragment_container, fragment, "modifyCard")
                        .hide(this)
                        .addToBackStack(null)
                        .commit();
            });
        }
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!hidden && appManager != null) {
            this.deck = appManager.getDeckReader().getDeck();
            if (deckTitleButton != null && deck != null) {
                deckTitleButton.setText(deck.getName() + " ▾");
            }
            if (adapter != null && deck != null) {
                adapter.setCards(deck.getCards());
            }
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (appManager != null) {
            this.deck = appManager.getDeckReader().getDeck();
            if (deckTitleButton != null && deck != null) {
                deckTitleButton.setText(deck.getName() + " ▾");
            }
            if (adapter != null && deck != null) {
                adapter.setCards(deck.getCards());
            }
        }
    }
}
