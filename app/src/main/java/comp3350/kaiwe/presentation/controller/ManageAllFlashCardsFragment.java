package comp3350.kaiwe.presentation.controller;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.logic.DeckWriter;
import comp3350.kaiwe.logic.FlashCardReader;
import comp3350.kaiwe.logic.exceptions.DeckNotInUserException;
import comp3350.kaiwe.logic.exceptions.EmptyDeckNameException;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.persistence.exceptions.UserDeckNotSelectedException;
import comp3350.kaiwe.presentation.IDeckSelector;


public class ManageAllFlashCardsFragment extends Fragment {
    private AppManager appManager;
    private FlashCardReader flashCardReader;
    private DeckWriter deckWriter;
    private FlashCardAdapter adapter;
    private Button deckTitleButton;
    private EditText deckNameEdit;
    private ImageButton editDeckButton;
    private ImageButton deleteDeckButton;
    private boolean isEditingName = false;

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
            this.flashCardReader = appManager.getCurrFlashCardReader();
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
        if (deckTitleButton != null && flashCardReader != null) {
            deckTitleButton.setText(flashCardReader.getDeckName() + " ▾");
            deckTitleButton.setOnClickListener(v -> {
                IDeckSelector deckSelector = new DeckSelector(deckWriter);
                deckSelector.showDeckSelectorBottomSheet(requireContext(), appManager, selectedDeck -> {
                    refreshSelectedDeck();
                });
            });
        }

        // Keep the top row below the status bar / camera cutout so its buttons can be tapped
        ViewCompat.setOnApplyWindowInsetsListener(view, (v, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            v.setPadding(0, bars.top, 0, 0);
            return insets;
        });
        ViewCompat.requestApplyInsets(view);

        deckNameEdit = view.findViewById(R.id.deckNameEdit);
        editDeckButton = view.findViewById(R.id.editDeck);
        deleteDeckButton = view.findViewById(R.id.deleteDeck);
        editDeckButton.setOnClickListener(v -> {
            if (isEditingName) {
                saveDeckName();
            } else {
                setEditingName(true);
            }
        });
        deleteDeckButton.setOnClickListener(v -> confirmDeleteDeck());

        RecyclerView recyclerView = view.findViewById(R.id.cardRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.getContext()));
        adapter = new FlashCardAdapter(flashCardReader.getDeck().getCards(), position -> {
            FlashCard clickedCard = adapter.getCard(position);
            int originalIndex = flashCardReader.getDeck().getCards().indexOf(clickedCard);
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

        EditText searchEditText = view.findViewById(R.id.searchEditText);
        SearchHelper.setupSearch(searchEditText, query -> {
            if (adapter != null) {
                adapter.filter(query);
            }
        });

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
            refreshSelectedDeck();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (appManager != null) {
            refreshSelectedDeck();
        }
    }

    private void refreshSelectedDeck() {
        try {
            this.flashCardReader = appManager.getCurrFlashCardReader();
        } catch (UserNotLoggedInException | UserDeckNotSelectedException e) {
            throw new RuntimeException(e);
        }

        if (deckTitleButton != null && flashCardReader != null) {
            deckTitleButton.setText(flashCardReader.getDeckName() + " ▾");
        }

        if (adapter != null && flashCardReader != null) {
            adapter.setCards(flashCardReader.getDeck().getCards());
        }
    }

    /** Swaps between the deck title button and the name text field. */
    private void setEditingName(boolean editing) {
        isEditingName = editing;
        deckTitleButton.setVisibility(editing ? View.INVISIBLE : View.VISIBLE);
        deckNameEdit.setVisibility(editing ? View.VISIBLE : View.GONE);
        deleteDeckButton.setVisibility(editing ? View.GONE : View.VISIBLE);
        editDeckButton.setImageResource(editing ? R.drawable.check_icon : android.R.drawable.ic_menu_edit);
        editDeckButton.setContentDescription(getString(editing ? R.string.confirm_deck_name : R.string.edit_deck));
        if (editing) {
            deckNameEdit.setText(flashCardReader.getDeckName());
            deckNameEdit.setError(null);
            deckNameEdit.requestFocus();
            deckNameEdit.setSelection(deckNameEdit.getText().length());
        }
    }

    private void saveDeckName() {
        try {
            deckWriter.renameDeck(flashCardReader.getDeck(), deckNameEdit.getText().toString());
            refreshSelectedDeck();
            setEditingName(false);
            Toast.makeText(requireContext(), "Deck renamed", Toast.LENGTH_SHORT).show();
        } catch (EmptyDeckNameException e) {
            deckNameEdit.setError("Deck name cannot be empty");
        }
    }

    private void confirmDeleteDeck() {
        if (appManager.getDecks().size() <= 1) {
            Toast.makeText(requireContext(), "You must keep at least one deck", Toast.LENGTH_SHORT).show();
            return;
        }
        new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setTitle("Delete Deck")
                .setMessage("Delete \"" + flashCardReader.getDeckName() + "\" and all of its cards?")
                .setPositiveButton("Delete", (dialog, which) -> deleteCurrentDeck())
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void deleteCurrentDeck() {
        Deck deleted = flashCardReader.getDeck();
        deckWriter.deleteDeck(deleted);
        try {
            // Switch to a remaining deck so the manager never points at a deleted one
            appManager.selectDeck(appManager.getDecks().iterator().next());
        } catch (DeckNotInUserException e) {
            throw new RuntimeException(e);
        }
        refreshSelectedDeck();
        Toast.makeText(requireContext(), "Deck deleted", Toast.LENGTH_SHORT).show();
    }
}
