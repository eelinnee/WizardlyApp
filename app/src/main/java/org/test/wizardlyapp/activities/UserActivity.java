package org.test.wizardlyapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

import org.test.mysuperapp.databinding.ActivityUserBinding;

public class UserActivity extends AppCompatActivity {

    ActivityUserBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityUserBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());

        Intent intent = this.getIntent();
        if (intent != null) {
            String name = intent.getStringExtra("nameProfile");
            String actorName = intent.getStringExtra("actorProfile");
            String imageUrl = intent.getStringExtra("profileImage");

            binding.nameProfile.setText(name);
            binding.actorProfile.setText(actorName);

            // Load the image with Glide
            Glide.with(this)
                    .load(imageUrl)
                    .into(binding.profileImage);
        }

        binding.backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
