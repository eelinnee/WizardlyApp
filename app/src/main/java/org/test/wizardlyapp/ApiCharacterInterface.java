package org.test.wizardlyapp;

import org.test.wizardlyapp.Character;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiCharacterInterface {

    @GET("api/characters")
    Call<List<Character>> getCharacters();

}
