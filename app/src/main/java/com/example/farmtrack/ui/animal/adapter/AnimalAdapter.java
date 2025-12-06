package com.example.farmtrack.ui.animal.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.farmtrack.R;
import com.example.farmtrack.data.model.Animal;

import java.util.List;

public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder> {

    private Context context;
    private List<Animal> animalList;
    private Callback callback;

    public interface Callback {
        void onItemClick(Animal animal);
        void onMoreClick(Animal animal, View anchor);
    }

    public AnimalAdapter(Context context, List<Animal> animalList, Callback callback) {
        this.context = context;
        this.animalList = animalList;
        this.callback = callback;
    }

    @NonNull
    @Override
    public AnimalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.activity_item_animal, parent, false);
        return new AnimalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AnimalViewHolder holder, int position) {
        Animal animal = animalList.get(position);

        holder.tvName.setText(animal.getName());
        holder.tvSpecies.setText(animal.getSpecies());
        holder.tvStatus.setText(animal.getStatus());

        // Ouvre les détails
        holder.itemView.setOnClickListener(v -> callback.onItemClick(animal));

        // Menu "more"
        holder.btnMore.setOnClickListener(v -> callback.onMoreClick(animal, holder.btnMore));
    }

    @Override
    public int getItemCount() {
        return animalList.size();
    }

    static class AnimalViewHolder extends RecyclerView.ViewHolder {

        TextView tvName, tvSpecies, tvStatus;
        ImageButton btnMore;

        public AnimalViewHolder(@NonNull View itemView) {
            super(itemView);

            tvName = itemView.findViewById(R.id.tvName);
            tvSpecies = itemView.findViewById(R.id.tvSpecies);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            btnMore = itemView.findViewById(R.id.btnMore);
        }
    }
}
