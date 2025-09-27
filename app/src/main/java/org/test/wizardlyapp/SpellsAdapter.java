package org.test.wizardlyapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.test.mysuperapp.R;
import org.test.wizardlyapp.dto.Spells;

import java.util.List;

public class SpellsAdapter extends RecyclerView.Adapter<SpellsAdapter.ViewHolder> {

    private List<Spells> spellsList;

    public SpellsAdapter(List<Spells> spellsList) {
        this.spellsList = spellsList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.card_item_spells, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.spellName.setText(spellsList.get(position).getName());
        holder.spellBody.setText(spellsList.get(position).getDescription());
    }

    @Override
    public int getItemCount() {
        return spellsList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView spellName;
        TextView spellBody;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            spellName = itemView.findViewById(R.id.spellName);
            spellBody = itemView.findViewById(R.id.spellBody);

        }
    }
}
