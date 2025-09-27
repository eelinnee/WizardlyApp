package org.test.wizardlyapp;

import org.test.wizardlyapp.dto.Spells;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiInterface {

    @GET("/api/spells")
    Call<List<Spells>> getSpells();
}
