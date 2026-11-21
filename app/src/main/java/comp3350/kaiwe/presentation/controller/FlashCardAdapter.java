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

    private final List<FlashCard> cards;
    private final OnCardClickListener listener;

    public FlashCardAdapter(List<FlashCard> cards, OnCardClickListener listener) {
        this.cards = new ArrayList<>(cards); // mutable copy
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
                listener.onCardClick(holder.getAdapterPosition()));
    }

    @Override
    public int getItemCount() {
        return cards.size();
    }

    public void setCards(List<FlashCard> newCards) {
        cards.clear();
        cards.addAll(newCards);
        notifyDataSetChanged();
    }
}
