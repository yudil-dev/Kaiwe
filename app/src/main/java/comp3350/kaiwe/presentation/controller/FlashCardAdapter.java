package comp3350.kaiwe.presentation.controller;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import comp3350.kaiwe.R;
import comp3350.kaiwe.objects.FlashCard;

public class FlashCardAdapter extends RecyclerView.Adapter<FlashCardAdapter.CardViewHolder> {

    public interface OnCardClickListener {
        void onCardClick(int position);
    }

    private final List<FlashCard> originalCards;
    private final List<FlashCard> cards;
    private final OnCardClickListener listener;
    private String currentQuery = "";

    public FlashCardAdapter(List<FlashCard> cards, OnCardClickListener listener) {
        this.originalCards = new ArrayList<>(cards);
        this.cards = new ArrayList<>(cards);
        this.listener = listener;
    }

    static class CardViewHolder extends RecyclerView.ViewHolder {
        final TextView prompt;
        final TextView answer;

        CardViewHolder(View itemView) {
            super(itemView);
            prompt = itemView.findViewById(R.id.textPrompt);
            answer = itemView.findViewById(R.id.textAnswer);
        }
    }

    @NonNull
    @Override
    public CardViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.flash_card_preview, parent, false);
        return new CardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CardViewHolder holder, int position) {
        FlashCard card = cards.get(position);
        holder.prompt.setText(card.getPrompt());
        holder.answer.setText(card.getAnswer());
        holder.itemView.setOnClickListener(v ->
                listener.onCardClick(position));
    }

    @Override
    public int getItemCount() {
        return cards.size();
    }

    public FlashCard getCard(int position) {
        return cards.get(position);
    }

    public void filter(String query) {
        this.currentQuery = query != null ? query : "";
        cards.clear();
        if (currentQuery.trim().isEmpty()) {
            cards.addAll(originalCards);
        } else {
            String lowerQuery = currentQuery.toLowerCase().trim();
            for (FlashCard card : originalCards) {
                if ((card.getPrompt() != null && card.getPrompt().toLowerCase().contains(lowerQuery)) ||
                    (card.getAnswer() != null && card.getAnswer().toLowerCase().contains(lowerQuery))) {
                    cards.add(card);
                }
            }
        }
        notifyDataSetChanged();
    }

    public void setCards(List<FlashCard> newCards) {
        originalCards.clear();
        originalCards.addAll(newCards);
        filter(currentQuery);
    }
}
