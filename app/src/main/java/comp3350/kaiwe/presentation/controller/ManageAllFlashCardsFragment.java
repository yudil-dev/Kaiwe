package comp3350.kaiwe.presentation.controller;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.logic.DeckWriter;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.persistence.exceptions.UserDeckNotSelectedException;
import comp3350.kaiwe.presentation.IDeckSelector;


public class ManageAllFlashCardsFragment extends Fragment {
    private AppManager appManager;
    private Deck deck;
    private DeckWriter deckWriter;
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
        try {
            this.deck = appManager.getCurrFlashCardReader().getDeck();
            this.deckWriter = appManager.getCurrDeckWriter();
        } catch (UserNotLoggedInException e) {
            new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                    .setTitle("Error")
                    .setMessage("No User Logged In!")
                    .setCancelable(false)
                    .setPositiveButton("OK", (dialog, which) -> {
                        throw new RuntimeException("No User Logged In!", e);
                    })
                    .show();
        } catch (UserDeckNotSelectedException e) {
            new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                    .setTitle("Error")
                    .setMessage("No Deck Selected!")
                    .setCancelable(false)
                    .setPositiveButton("OK", (dialog, which) -> {
                        throw new RuntimeException("No Deck has been selected!", e);
                    })
                    .show();
        }

        deckTitleButton = view.findViewById(R.id.textView2);
        if (deckTitleButton != null && deck != null) {
            String deckName = deck.getName() + " ▾";
            deckTitleButton.setText(deckName);
            deckTitleButton.setOnClickListener(v -> {
                IDeckSelector deckSelector = new DeckSelector(deckWriter);
                deckSelector.showDeckSelectorBottomSheet(requireContext(), appManager, selectedDeck -> {
                    this.deck = appManager.getCurrFlashCardReader().getDeck();
                    if (deckTitleButton != null && this.deck != null) {
                        String newDeckName = this.deck.getName() + " ▾";
                        deckTitleButton.setText(newDeckName);
                    }
                    if (adapter != null && this.deck != null) {
                        adapter.setCards(this.deck.getCards());
                    }
                });
            });
        }

        EditText searchEditText = view.findViewById(R.id.searchEditText);
        SearchHelper.setupSearch(searchEditText, query -> {
            if (adapter != null) {
                adapter.filter(query);
            }
        });

        RecyclerView recyclerView = view.findViewById(R.id.cardRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.getContext()));
        adapter = new FlashCardAdapter(deck.getCards(), position -> {
            FlashCard clickedCard = adapter.getCard(position);
            int originalIndex = deck.getCards().indexOf(clickedCard);
            if (originalIndex != -1) {
                ModifyFlashCardFragment fragment = new ModifyFlashCardFragment();
                Bundle args = new Bundle();
                args.putInt(ModifyFlashCardFragment.EXTRA_CARD_INDEX, originalIndex);
                fragment.setArguments(args);

                getParentFragmentManager().beginTransaction()
                        .add(R.id.fragment_container, fragment, "modifyCard")
                        .hide(this)
                        .addToBackStack(null)
                        .commit();
            }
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
            try {
                this.deck = appManager.getCurrFlashCardReader().getDeck();
            } catch (UserNotLoggedInException | UserDeckNotSelectedException e) {
                throw new RuntimeException(e);
            }
            if (deckTitleButton != null && deck != null) {
                String deckName = deck.getName() + " ▾";
                deckTitleButton.setText(deckName);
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
            try {
                this.deck = appManager.getCurrFlashCardReader().getDeck();
            } catch (UserNotLoggedInException | UserDeckNotSelectedException e) {
                throw new RuntimeException(e);
            }
            if (deckTitleButton != null && deck != null) {
                String deckName = deck.getName() + " ▾";
                deckTitleButton.setText(deckName);
            }
            if (adapter != null && deck != null) {
                adapter.setCards(deck.getCards());
            }
        }
    }
}
