package org.test.wizardlyapp;

import org.test.wizardlyapp.dto.Films;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiFilmsInterface {

    @GET("/api/movies")
    Call<List<Films>> getFilms();
}
