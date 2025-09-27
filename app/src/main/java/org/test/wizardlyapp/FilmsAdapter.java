package org.test.wizardlyapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import org.test.mysuperapp.R;
import org.test.wizardlyapp.dto.Films;

import java.util.List;

public class FilmsAdapter extends RecyclerView.Adapter<FilmsAdapter.ViewHolder> {

    private List<Films> filmsList;

    public FilmsAdapter(List<Films> filmsList) {
        this.filmsList = filmsList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.card_item_books, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Films film = filmsList.get(position);

        holder.filmTitle.setText(film.getTitle());
        holder.filmRelease.setText(film.getRelease_date());
        holder.filmSummary.setText(film.getSummary());
        holder.runningTime.setText(film.getRunning_time());

        // Загрузка постера фильма с помощью Glide
        Glide.with(holder.itemView.getContext())
                .load(film.getPoster())
                .into(holder.filmPoster);
    }

    @Override
    public int getItemCount() {
        return filmsList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView filmTitle;
        TextView filmRelease;
        TextView filmSummary;
        TextView runningTime;
        ImageView filmPoster;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            filmTitle = itemView.findViewById(R.id.filmTitle);
            filmRelease = itemView.findViewById(R.id.filmRelease);
            filmSummary = itemView.findViewById(R.id.filmSummary);
            runningTime = itemView.findViewById(R.id.filmTime);
            filmPoster = itemView.findViewById(R.id.filmPoster);
        }
    }
}
