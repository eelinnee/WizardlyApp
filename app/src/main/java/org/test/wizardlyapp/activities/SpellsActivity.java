package org.test.wizardlyapp.activities;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.test.mysuperapp.R;
import org.test.wizardlyapp.SpellsAdapter;
import org.test.wizardlyapp.dto.Spells;
import org.test.wizardlyapp.retrofit.RetrofitSpells;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SpellsActivity extends AppCompatActivity {

    RecyclerView recyclerView2;
    ProgressBar progressBar;
    LinearLayoutManager layoutManager;
    SpellsAdapter adapter;
    List<Spells> spellsList = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_spells);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_spells), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView2 = findViewById(R.id.recyclerView2);
        progressBar = findViewById(R.id.progressBar);
        layoutManager = new LinearLayoutManager(this);
        recyclerView2.setLayoutManager(layoutManager);
        adapter = new SpellsAdapter(spellsList);
        recyclerView2.setAdapter(adapter);

        fetchSpells();

    }

    // Метод для получения заклинаний с API
    private void fetchSpells() {
        progressBar.setVisibility(View.VISIBLE);
        RetrofitSpells.getRetrofitSpells().getSpells().enqueue(new Callback<List<Spells>>() {
            @SuppressLint("NotifyDataSetChanged")
            @Override
            public void onResponse(@NonNull Call<List<Spells>> call, @NonNull Response<List<Spells>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Log.d("tag", response.body().toString());
                    spellsList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                    progressBar.setVisibility(View.GONE);
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Spells>> call, @NonNull Throwable throwable) {
                progressBar.setVisibility(View.GONE);
                throwable.printStackTrace();
                Toast.makeText(SpellsActivity.this, "Error: " + throwable.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}