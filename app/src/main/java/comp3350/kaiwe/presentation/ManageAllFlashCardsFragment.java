package comp3350.kaiwe.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import comp3350.kaiwe.AppManager;
import comp3350.kaiwe.R;
import comp3350.kaiwe.exceptions.UserNotLoggedInException;
import comp3350.kaiwe.logic.FlashCardAdapter;
import comp3350.kaiwe.objects.Deck;
import comp3350.kaiwe.objects.FlashCard;
import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;
import comp3350.kaiwe.persistence.exceptions.UserDeckNotSelectedException;


public class ManageAllFlashCardsFragment extends Fragment {
    private AppManager appManager;
    private Deck deck;
    private FlashCardAdapter adapter;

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
            this.deck = appManager.getCurrDeckReader().getDeck();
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

        TextView deckTitle = view.findViewById(R.id.textView2);
        if (deckTitle != null && deck != null) {
            deckTitle.setText(deck.getName());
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
        if (!hidden && adapter != null && deck != null) {
            adapter.setCards(deck.getCards());
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (adapter != null && deck != null) {
            adapter.setCards(deck.getCards());
        }
    }
}
