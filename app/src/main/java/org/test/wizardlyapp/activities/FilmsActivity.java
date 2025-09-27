package org.test.wizardlyapp.activities;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.test.mysuperapp.R;
import org.test.wizardlyapp.dto.Films;
import org.test.wizardlyapp.retrofit.RetrofitFilms;
import org.test.wizardlyapp.FilmsAdapter;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FilmsActivity extends AppCompatActivity {

    RecyclerView recyclerView3;
    ProgressBar progressBar1;
    LinearLayoutManager layoutManager;
    FilmsAdapter adapter;
    List<Films> filmsList = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_film);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_book), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView3 = findViewById(R.id.recyclerView3);
        progressBar1 = findViewById(R.id.progressBar1);
        layoutManager = new LinearLayoutManager(this);
        recyclerView3.setLayoutManager(layoutManager);
        adapter = new FilmsAdapter(filmsList);
        recyclerView3.setAdapter(adapter);

        fetchFilms();

    }

    // Метод для получения данных о фильмах с API
    private void fetchFilms() {
        progressBar1.setVisibility(View.VISIBLE);
        RetrofitFilms.getRetrofitFilms().getFilms().enqueue(new Callback<List<Films>>() {
            @SuppressLint("NotifyDataSetChanged")
            @Override
            public void onResponse(Call<List<Films>> call, Response<List<Films>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Log.d("tag", response.body().toString());
                    filmsList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                    progressBar1.setVisibility(View.GONE);
                }
            }

            @Override
            public void onFailure(Call<List<Films>> call, Throwable throwable) {
                progressBar1.setVisibility(View.GONE);
                throwable.printStackTrace();
                Toast.makeText(FilmsActivity.this, "Error: " + throwable.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}