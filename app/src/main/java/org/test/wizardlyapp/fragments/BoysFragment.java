package org.test.wizardlyapp.fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.AdapterView;
import android.widget.Toast;

import org.test.wizardlyapp.ListAdapter;
import org.test.mysuperapp.R;
import org.test.wizardlyapp.User;
import org.test.wizardlyapp.ApiCharacterInterface;
import org.test.wizardlyapp.Character; // Ensure this corresponds to your model
import org.test.wizardlyapp.activities.UserActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

public class BoysFragment extends Fragment {

    private static final String BASE_URL = "https://potterhead-api.vercel.app/";
    private ListView listView;
    private ListAdapter listAdapter;
    private ArrayList<User> userArrayList = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_boys, container, false);
    }

    @Override
    public void onViewCreated(@androidx.annotation.NonNull View view, @androidx.annotation.Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        listView = view.findViewById(R.id.listview);
        fetchCharacters();

        // Установка обработчика кликов для элементов списка
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                User user = userArrayList.get(position);
                Intent intent = new Intent(getActivity(), UserActivity.class);
                // Передача деталей пользователя в Intent
                intent.putExtra("nameProfile", user.getName());
                intent.putExtra("actorProfile", user.getActor());
                intent.putExtra("profileImage", user.getImage());
                startActivity(intent);
            }

        });
    }

    private void fetchCharacters() {
        // Создание Retrofit экземпляра для работы с API
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(JacksonConverterFactory.create())
                .build();

        ApiCharacterInterface apiService = retrofit.create(ApiCharacterInterface.class);
        Call<List<Character>> call = apiService.getCharacters();

        call.enqueue(new Callback<List<Character>>() {
            @Override
            public void onResponse(Call<List<Character>> call, Response<List<Character>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    for (Character character : response.body()) {
                        if ("male".equals(character.getGender()) && character.isStudent()) {
                            int facultyImgId = R.drawable.m_gryff;
                            if (character.getHouse() == null || character.getHouse().isEmpty()) {
                                facultyImgId = R.drawable.bg_view;
                            }
                            if (Objects.equals(character.getHouse(), "Gryffindor"))
                                facultyImgId = R.drawable.m_gryff;
                            else if (Objects.equals(character.getHouse(), "Slytherin"))
                                facultyImgId = R.drawable.m_slyth;
                            else if (Objects.equals(character.getHouse(), "Hufflepuff"))
                                facultyImgId = R.drawable.m_huffl;
                            else if (Objects.equals(character.getHouse(), "Ravenclaw"))
                                facultyImgId = R.drawable.m_raven;

                            User user = new User(
                                    character.getName(),
                                    character.getInfo(), // Construct info accordingly
                                    facultyImgId,
                                    character.getActor(),
                                    character.getImage() // Use the image URL from the API
                            );
                            userArrayList.add(user);
                        }
                    }
                    updateList();
                } else {
                    Toast.makeText(requireContext(), "No data available", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Character>> call, Throwable t) {
                Toast.makeText(requireContext(), "API call failed: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateList() {
        listAdapter = new ListAdapter(requireContext(), userArrayList);
        listView.setAdapter(listAdapter);
    }
}
