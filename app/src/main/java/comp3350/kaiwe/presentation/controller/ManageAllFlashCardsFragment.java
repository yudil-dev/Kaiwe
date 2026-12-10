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
import comp3350.kaiwe.logic.deck.DeckWriter;
import comp3350.kaiwe.logic.deck.FlashCardReader;
import comp3350.kaiwe.logic.exceptions.CannotDeleteLastDeckException;
import comp3350.kaiwe.logic.exceptions.EmptyDeckNameException;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.logic.exceptions.UserDeckNotSelectedException;
import comp3350.kaiwe.presentation.ErrorMessageHelper;
import comp3350.kaiwe.presentation.interfaces.IDeckCreator;
import comp3350.kaiwe.presentation.interfaces.IDeckSelector;
import comp3350.kaiwe.presentation.model.DeckCreator;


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
            this.flashCardReader = appManager.getSessionManager().getCurrFlashCardReader();
            this.deckWriter = appManager.getSessionManager().getCurrDeckWriter();
        } catch (UserNotLoggedInException e) {
            ErrorMessageHelper.displayError(requireContext(), "No User Logged In!");
        } catch (UserDeckNotSelectedException e) {
            ErrorMessageHelper.displayError(requireContext(), "No Deck has been selected!");
        }

        deckTitleButton = view.findViewById(R.id.deckTitlePlaceholder);
        if (deckTitleButton != null && flashCardReader != null) {
            String deckName = flashCardReader.getDeckName() + " ▾";
            deckTitleButton.setText(deckName);
            deckTitleButton.setOnClickListener(v -> {
                IDeckCreator deckCreator = new DeckCreator();
                IDeckSelector deckSelector = new DeckSelector(deckWriter, deckCreator);
                deckSelector.showDeckSelectorBottomSheet(requireContext(), appManager, () -> {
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
        adapter = new FlashCardAdapter(flashCardReader.getCards(), position -> {
            FlashCard clickedCard = adapter.getCard(position);
            int originalIndex = flashCardReader.getCardIndex(clickedCard);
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
            this.flashCardReader = appManager.getSessionManager().getCurrFlashCardReader();
        } catch (UserNotLoggedInException | UserDeckNotSelectedException e) {
            ErrorMessageHelper.displayError(requireContext(), "An unexpected error occurred while selecting a new deck.");
        }

        if (deckTitleButton != null && flashCardReader != null) {
            deckTitleButton.setText(flashCardReader.getDeckName() + " ▾");
        }

        if (adapter != null && flashCardReader != null) {
            adapter.setCards(flashCardReader.getCards());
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
            appManager.getSessionManager().renameCurrentDeck(deckNameEdit.getText().toString());
            refreshSelectedDeck();
            setEditingName(false);
            Toast.makeText(requireContext(), "Deck renamed", Toast.LENGTH_SHORT).show();
        } catch (EmptyDeckNameException e) {
            deckNameEdit.setError("Deck name cannot be empty");
        } catch (UserNotLoggedInException e) {
            ErrorMessageHelper.displayError(requireContext(), "No User Logged In!");
        } catch (UserDeckNotSelectedException e) {
            ErrorMessageHelper.displayError(requireContext(), "No Deck has been selected!");
        }
    }

    private void confirmDeleteDeck() {
        if (!appManager.getSessionManager().canDeleteCurrentDeck()) {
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
        try {
            appManager.getSessionManager().deleteCurrentDeck();
        } catch (UserNotLoggedInException e) {
            ErrorMessageHelper.displayError(requireContext(), "No User Logged In!");
            return;
        } catch (UserDeckNotSelectedException e) {
            ErrorMessageHelper.displayError(requireContext(), "No Deck has been selected!");
            return;
        } catch (CannotDeleteLastDeckException e) {
            Toast.makeText(requireContext(), "You must keep at least one deck", Toast.LENGTH_SHORT).show();
            return;
        }
        refreshSelectedDeck();
        Toast.makeText(requireContext(), "Deck deleted", Toast.LENGTH_SHORT).show();
    }
}