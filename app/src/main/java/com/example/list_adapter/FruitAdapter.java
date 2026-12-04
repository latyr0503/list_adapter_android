package com.example.list_adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class FruitAdapter extends RecyclerView.Adapter<FruitAdapter.FruitVH> {

    private final ArrayList<String> list;

    public FruitAdapter() {
        this.list = new ArrayList<>();
    }

    // ViewHolder : met en cache les références aux vues de la ligne
    public static class FruitVH extends RecyclerView.ViewHolder {
        TextView text1;
        TextView text2;

        public FruitVH(@NonNull View itemView) {
            super(itemView);
            text1 = itemView.findViewById(R.id.item_text1);
            text2 = itemView.findViewById(R.id.item_text2);
        }
    }

    @NonNull
    @Override
    public FruitVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                // Mise à jour du nom du layout ici
                .inflate(R.layout.item_fruit, parent, false);
        return new FruitVH(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FruitVH holder, int pos) {
        holder.text1.setText(list.get(pos));
        holder.text2.setText("pos : " + pos);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    // Insérer un fruit en tête de liste avec animation
    public void addItem(String fruit) {
        list.add(0, fruit);
        notifyItemInserted(0);
    }

    // Supprimer un fruit à une position donnée avec animation
    public void removeItem(int pos) {
        if (pos >= 0 && pos < list.size()) {
            list.remove(pos);
            notifyItemRemoved(pos);
        }
    }
}