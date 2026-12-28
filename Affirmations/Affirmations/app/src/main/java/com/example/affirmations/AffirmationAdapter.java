package com.example.affirmations;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.CardHolder> {

    private final List<Affirmation> items;

    public AffirmationAdapter(List<Affirmation> items) {
        this.items = items;
    }

    static class CardHolder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView text;

        CardHolder(View view) {
            super(view);
            image = view.findViewById(R.id.imageCard);
            text = view.findViewById(R.id.textCard);
        }
    }

    @NonNull
    @Override
    public CardHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_affirmation, parent, false);
        return new CardHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CardHolder holder, int position) {
        Affirmation item = items.get(position);
        holder.image.setImageResource(item.imageResId);
        holder.text.setText(item.text);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
